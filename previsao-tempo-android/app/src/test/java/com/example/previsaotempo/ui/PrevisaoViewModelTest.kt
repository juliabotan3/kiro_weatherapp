package com.example.previsaotempo.ui

import com.example.previsaotempo.dominio.BuscaLugar
import com.example.previsaotempo.dominio.ErroPrevisao
import com.example.previsaotempo.dominio.Lugar
import com.example.previsaotempo.dominio.Previsao
import com.example.previsaotempo.dominio.OrigemPrevisao
import com.example.previsaotempo.dominio.PrevisaoAtual
import com.example.previsaotempo.dominio.RepositorioPrevisao
import com.example.previsaotempo.dominio.ResultadoBuscaLugar
import com.example.previsaotempo.dominio.ResultadoPrevisao
import com.example.previsaotempo.localizacao.ProvedorLocalizacao
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import java.time.LocalDateTime

@OptIn(ExperimentalCoroutinesApi::class)
class PrevisaoViewModelTest {

    private val despacho = StandardTestDispatcher()
    private val campinas = Lugar("Campinas", -22.9, -47.06, detalhe = "São Paulo, Brasil")

    @Before
    fun preparar() {
        kotlinx.coroutines.Dispatchers.setMain(despacho)
    }

    @After
    fun limpar() {
        Dispatchers.resetMain()
    }

    private class BuscaFalsa(private val resposta: ResultadoBuscaLugar) : BuscaLugar {
        var termosRecebidos = mutableListOf<String>()
        override suspend fun buscar(termo: String): ResultadoBuscaLugar {
            termosRecebidos += termo
            return resposta
        }
    }

    private class RepositorioFalso : RepositorioPrevisao {
        val lugaresConsultados = mutableListOf<Lugar>()
        override suspend fun obterPrevisao(lugar: Lugar): ResultadoPrevisao {
            lugaresConsultados += lugar
            val previsao = Previsao(
                lugar = lugar,
                atualizadaEm = LocalDateTime.parse("2024-06-10T14:00"),
                origem = OrigemPrevisao.REDE,
                atual = PrevisaoAtual(20.0, "Céu limpo", 0, 0.0),
                horas = emptyList(),
                dias = emptyList(),
            )
            return ResultadoPrevisao.Sucesso(previsao, semConexao = false)
        }
    }

    private val localizacaoNula = object : ProvedorLocalizacao {
        override suspend fun localizacaoAtual(): Lugar? = null
    }

    @Test
    fun `termo com menos de 2 letras nao chama a busca`() = runTest(despacho.scheduler) {
        val busca = BuscaFalsa(ResultadoBuscaLugar.Falha)
        val vm = PrevisaoViewModel(RepositorioFalso(), localizacaoNula, busca)

        vm.alterarTexto("a")
        vm.pesquisar()
        advanceUntilIdle()

        assertEquals(emptyList<String>(), busca.termosRecebidos)
        assertEquals("Digite pelo menos 2 letras.", vm.busca.value.mensagem)
    }

    @Test
    fun `sem localizacao atual usa Sao Paulo como lugar padrao`() = runTest(despacho.scheduler) {
        val repositorio = RepositorioFalso()
        val vm = PrevisaoViewModel(repositorio, localizacaoNula, BuscaFalsa(ResultadoBuscaLugar.Falha))

        vm.carregar()
        advanceUntilIdle()

        assertEquals(listOf(PrevisaoViewModel.LUGAR_PADRAO), repositorio.lugaresConsultados)
        val estado = vm.estado.value as EstadoPrevisao.Pronto
        assertEquals("São Paulo", estado.previsao.lugar.nome)
        assertEquals("SP, Brasil", estado.previsao.lugar.detalhe)
    }

    @Test
    fun `busca sem resultados mostra mensagem com o termo`() = runTest(despacho.scheduler) {
        val vm = PrevisaoViewModel(RepositorioFalso(), localizacaoNula, BuscaFalsa(ResultadoBuscaLugar.Sucesso(emptyList())))

        vm.alterarTexto("Xyzzy")
        vm.pesquisar()
        advanceUntilIdle()

        assertEquals("Nenhuma cidade encontrada para \"Xyzzy\".", vm.busca.value.mensagem)
        assertTrue(vm.busca.value.resultados.isEmpty())
    }

    @Test
    fun `busca com resultados lista as cidades`() = runTest(despacho.scheduler) {
        val vm = PrevisaoViewModel(RepositorioFalso(), localizacaoNula, BuscaFalsa(ResultadoBuscaLugar.Sucesso(listOf(campinas))))

        vm.alterarTexto("Campinas")
        vm.pesquisar()
        advanceUntilIdle()

        assertEquals(listOf(campinas), vm.busca.value.resultados)
        assertNull(vm.busca.value.mensagem)
    }

    @Test
    fun `escolher cidade consulta a previsao dela e nao a localizacao atual`() = runTest(despacho.scheduler) {
        val repositorio = RepositorioFalso()
        val vm = PrevisaoViewModel(repositorio, localizacaoNula, BuscaFalsa(ResultadoBuscaLugar.Falha))

        vm.escolherLugar(campinas)
        advanceUntilIdle()

        assertEquals(listOf(campinas), repositorio.lugaresConsultados)
        val estado = vm.estado.value as EstadoPrevisao.Pronto
        assertEquals("Campinas", estado.previsao.lugar.nome)
        assertTrue(vm.busca.value.resultados.isEmpty())
    }

    @Test
    fun `falha na busca mostra mensagem de falha`() = runTest(despacho.scheduler) {
        val vm = PrevisaoViewModel(RepositorioFalso(), localizacaoNula, BuscaFalsa(ResultadoBuscaLugar.SemConexao))

        vm.alterarTexto("Campinas")
        vm.pesquisar()
        advanceUntilIdle()

        assertEquals("Sem conexão para buscar cidades.", vm.busca.value.mensagem)
    }
}
