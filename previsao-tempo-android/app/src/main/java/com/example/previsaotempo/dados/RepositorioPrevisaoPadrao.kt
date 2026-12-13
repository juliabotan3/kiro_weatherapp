package com.example.previsaotempo.dados

import com.example.previsaotempo.dominio.ErroPrevisao
import com.example.previsaotempo.dominio.Lugar
import com.example.previsaotempo.dominio.OrigemPrevisao
import com.example.previsaotempo.dominio.RepositorioPrevisao
import com.example.previsaotempo.dominio.ResultadoPrevisao
import com.example.previsaotempo.dominio.ValidadeCache
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.withTimeout
import java.io.IOException
import java.time.LocalDateTime

/**
 * Regras de consulta (FR4, FR5, contract-summary.md C-1):
 * - resposta da rede dentro de [prazoMs] vira previsão e substitui o cache;
 * - tempo esgotado ou sem rede usa o cache válido (24 h); sem cache, devolve erro;
 * - sem rede com cache, a previsão vem com [ResultadoPrevisao.Sucesso.semConexao] = true.
 */
class RepositorioPrevisaoPadrao(
    private val remoto: FonteRemota,
    private val armazenamento: ArmazenamentoPrevisao,
    private val agora: () -> LocalDateTime = { LocalDateTime.now() },
    private val prazoMs: Long = 3_000,
    private val limiteBytes: Int = 5 * 1024 * 1024,
) : RepositorioPrevisao {

    override suspend fun obterPrevisao(lugar: Lugar): ResultadoPrevisao {
        val cache = armazenamento.ler(lugar)?.takeIf { ValidadeCache.estaValido(it.salvoEm, agora()) }

        val corpo = try {
            withTimeout(prazoMs) { remoto.buscar(lugar) }
        } catch (e: TimeoutCancellationException) {
            return usarCacheOu(cache, lugar, semConexao = false, erro = ErroPrevisao.TEMPO_ESGOTADO)
        } catch (e: IOException) {
            return usarCacheOu(cache, lugar, semConexao = true, erro = ErroPrevisao.SEM_CONEXAO_SEM_CACHE)
        } catch (e: ErroServidor) {
            return ResultadoPrevisao.Falha(ErroPrevisao.CONSULTA_FALHOU)
        }

        val previsao = try {
            RespostaOpenMeteo.converter(corpo, lugar)
        } catch (e: Exception) {
            return ResultadoPrevisao.Falha(ErroPrevisao.CONSULTA_FALHOU)
        }

        if (corpo.toByteArray(Charsets.UTF_8).size <= limiteBytes) {
            armazenamento.salvar(lugar, RegistroCache(corpo, agora()))
        }
        return ResultadoPrevisao.Sucesso(previsao, semConexao = false)
    }

    private fun usarCacheOu(
        cache: RegistroCache?,
        lugar: Lugar,
        semConexao: Boolean,
        erro: ErroPrevisao,
    ): ResultadoPrevisao {
        if (cache == null) return ResultadoPrevisao.Falha(erro)
        return try {
            val previsao = RespostaOpenMeteo.converter(cache.corpo, lugar, OrigemPrevisao.CACHE)
            ResultadoPrevisao.Sucesso(previsao, semConexao = semConexao)
        } catch (e: Exception) {
            ResultadoPrevisao.Falha(erro)
        }
    }
}
