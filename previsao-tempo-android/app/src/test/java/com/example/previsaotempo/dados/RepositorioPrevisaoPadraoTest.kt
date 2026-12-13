package com.example.previsaotempo.dados

import com.example.previsaotempo.dominio.ErroPrevisao
import com.example.previsaotempo.dominio.Lugar
import com.example.previsaotempo.dominio.OrigemPrevisao
import com.example.previsaotempo.dominio.ResultadoPrevisao
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.io.IOException
import java.time.LocalDateTime

class RepositorioPrevisaoPadraoTest {

    private val lugar = Lugar("Teste", -23.55, -46.63)
    private val agora = LocalDateTime.parse("2024-06-10T15:00")
    private val salvoRecente = RegistroCache(CORPO_VALIDO, LocalDateTime.parse("2024-06-10T10:00"))
    private val salvoAntigo = RegistroCache(CORPO_VALIDO, LocalDateTime.parse("2024-06-08T10:00"))

    private class ArmazenamentoEmMemoria(inicial: RegistroCache? = null) : ArmazenamentoPrevisao {
        var registro: RegistroCache? = inicial

        override suspend fun ler(lugar: Lugar): RegistroCache? = registro

        override suspend fun salvar(lugar: Lugar, registro: RegistroCache) {
            this.registro = registro
        }
    }

    private class RemotoFalso(
        private val resposta: suspend () -> String,
    ) : FonteRemota {
        override suspend fun buscar(lugar: Lugar): String = resposta()
    }

    private fun repositorio(
        remoto: FonteRemota,
        armazenamento: ArmazenamentoPrevisao,
        prazoMs: Long = 3_000,
    ) = RepositorioPrevisaoPadrao(remoto, armazenamento, { agora }, prazoMs)

    @Test
    fun `resposta da rede dentro do prazo vira previsao e grava o cache`() = runBlocking {
        val armazenamento = ArmazenamentoEmMemoria()
        val repo = repositorio(RemotoFalso { CORPO_VALIDO }, armazenamento)

        val resultado = repo.obterPrevisao(lugar)

        assertTrue(resultado is ResultadoPrevisao.Sucesso)
        resultado as ResultadoPrevisao.Sucesso
        assertEquals(OrigemPrevisao.REDE, resultado.previsao.origem)
        assertEquals(false, resultado.semConexao)
        assertEquals(CORPO_VALIDO, armazenamento.registro?.corpo)
        assertEquals(agora, armazenamento.registro?.salvoEm)
    }

    @Test
    fun `tempo esgotado com cache valido mostra o cache com horas`() = runBlocking {
        val repo = repositorio(RemotoFalso { delay(10_000); CORPO_VALIDO }, ArmazenamentoEmMemoria(salvoRecente), prazoMs = 50)

        val resultado = repo.obterPrevisao(lugar) as ResultadoPrevisao.Sucesso

        assertEquals(OrigemPrevisao.CACHE, resultado.previsao.origem)
        assertEquals(false, resultado.semConexao)
    }

    @Test
    fun `tempo esgotado sem cache devolve TEMPO_ESGOTADO`() = runBlocking {
        val repo = repositorio(RemotoFalso { delay(10_000); CORPO_VALIDO }, ArmazenamentoEmMemoria(), prazoMs = 50)

        val resultado = repo.obterPrevisao(lugar)

        assertEquals(ResultadoPrevisao.Falha(ErroPrevisao.TEMPO_ESGOTADO), resultado)
    }

    @Test
    fun `sem conexao com cache valido mostra o cache sem horas`() = runBlocking {
        val repo = repositorio(RemotoFalso { throw IOException("sem rede") }, ArmazenamentoEmMemoria(salvoRecente))

        val resultado = repo.obterPrevisao(lugar) as ResultadoPrevisao.Sucesso

        assertEquals(OrigemPrevisao.CACHE, resultado.previsao.origem)
        assertTrue(resultado.semConexao)
    }

    @Test
    fun `sem conexao sem cache devolve SEM_CONEXAO_SEM_CACHE`() = runBlocking {
        val repo = repositorio(RemotoFalso { throw IOException("sem rede") }, ArmazenamentoEmMemoria())

        assertEquals(
            ResultadoPrevisao.Falha(ErroPrevisao.SEM_CONEXAO_SEM_CACHE),
            repo.obterPrevisao(lugar),
        )
    }

    @Test
    fun `cache com mais de 24 horas e tratado como ausente`() = runBlocking {
        val repo = repositorio(RemotoFalso { throw IOException("sem rede") }, ArmazenamentoEmMemoria(salvoAntigo))

        assertEquals(
            ResultadoPrevisao.Falha(ErroPrevisao.SEM_CONEXAO_SEM_CACHE),
            repo.obterPrevisao(lugar),
        )
    }

    @Test
    fun `erro HTTP do servidor devolve CONSULTA_FALHOU mesmo com cache`() = runBlocking {
        val repo = repositorio(RemotoFalso { throw ErroServidor(500) }, ArmazenamentoEmMemoria(salvoRecente))

        assertEquals(ResultadoPrevisao.Falha(ErroPrevisao.CONSULTA_FALHOU), repo.obterPrevisao(lugar))
    }

    @Test
    fun `corpo invalido devolve CONSULTA_FALHOU e nao substitui o cache`() = runBlocking {
        val armazenamento = ArmazenamentoEmMemoria(salvoRecente)
        val repo = repositorio(RemotoFalso { "{ isto nao e json" }, armazenamento)

        assertEquals(ResultadoPrevisao.Falha(ErroPrevisao.CONSULTA_FALHOU), repo.obterPrevisao(lugar))
        assertEquals(salvoRecente, armazenamento.registro)
    }

    @Test
    fun `corpo maior que o limite de 5 MB nao e gravado`() = runBlocking {
        val armazenamento = ArmazenamentoEmMemoria()
        val repo = RepositorioPrevisaoPadrao(
            remoto = RemotoFalso { CORPO_VALIDO },
            armazenamento = armazenamento,
            agora = { agora },
            limiteBytes = 10,
        )

        repo.obterPrevisao(lugar)

        assertNull(armazenamento.registro)
    }

    companion object {
        private val CORPO_VALIDO = """
            {
              "current": {"time": "2024-06-10T14:15", "temperature_2m": 21.5, "weather_code": 3, "precipitation": 0.0},
              "hourly": {
                "time": ["2024-06-10T14:00", "2024-06-10T15:00"],
                "temperature_2m": [21.5, 22.0],
                "weather_code": [3, 61],
                "precipitation_probability": [20, 70]
              },
              "daily": {
                "time": ["2024-06-10"],
                "temperature_2m_max": [24.0],
                "temperature_2m_min": [15.0],
                "weather_code": [3],
                "precipitation_probability_max": [20],
                "precipitation_sum": [0.0]
              }
            }
        """.trimIndent()
    }
}
