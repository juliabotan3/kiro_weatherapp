package com.example.previsaotempo.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.previsaotempo.dominio.BuscaLugar
import com.example.previsaotempo.dominio.ErroPrevisao
import com.example.previsaotempo.dominio.Lugar
import com.example.previsaotempo.dominio.Previsao
import com.example.previsaotempo.dominio.RepositorioPrevisao
import com.example.previsaotempo.dominio.ResultadoBuscaLugar
import com.example.previsaotempo.dominio.ResultadoPrevisao
import com.example.previsaotempo.localizacao.ProvedorLocalizacao
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeoutOrNull

sealed interface EstadoPrevisao {
    data object Carregando : EstadoPrevisao

    /** [mostrarHoras] é false quando a tela está sem conexão (Q1 offline). */
    data class Pronto(
        val previsao: Previsao,
        val mostrarHoras: Boolean,
    ) : EstadoPrevisao

    data class Erro(val erro: ErroPrevisao) : EstadoPrevisao
}

/** Estado da caixa de busca de cidades. [resultados] ocupa a área da previsão enquanto houver itens. */
data class EstadoBusca(
    val texto: String = "",
    val buscando: Boolean = false,
    val resultados: List<Lugar> = emptyList(),
    val mensagem: String? = null,
)

class PrevisaoViewModel(
    private val repositorio: RepositorioPrevisao,
    private val localizacao: ProvedorLocalizacao,
    private val buscaLugar: BuscaLugar,
) : ViewModel() {

    private val _estado = MutableStateFlow<EstadoPrevisao>(EstadoPrevisao.Carregando)
    val estado: StateFlow<EstadoPrevisao> = _estado.asStateFlow()

    private val _busca = MutableStateFlow(EstadoBusca())
    val busca: StateFlow<EstadoBusca> = _busca.asStateFlow()

    /** Cidade escolhida pelo usuário. Null significa usar a localização atual. */
    private var lugarEscolhido: Lugar? = null
    private var consulta: Job? = null

    fun carregar() {
        val escolhido = lugarEscolhido
        if (escolhido != null) {
            consultar(escolhido)
            return
        }
        consulta?.cancel()
        _estado.value = EstadoPrevisao.Carregando
        consulta = viewModelScope.launch {
            val lugar = withTimeoutOrNull(TEMPO_LOCALIZACAO_MS) { localizacao.localizacaoAtual() } ?: LUGAR_PADRAO
            _estado.value = obter(lugar)
        }
    }

    fun alterarTexto(texto: String) {
        _busca.update { it.copy(texto = texto, mensagem = null) }
    }

    fun pesquisar() {
        val termo = _busca.value.texto.trim()
        if (termo.length < 2) {
            _busca.update { it.copy(resultados = emptyList(), mensagem = "Digite pelo menos 2 letras.") }
            return
        }
        _busca.update { it.copy(buscando = true, resultados = emptyList(), mensagem = null) }
        viewModelScope.launch {
            val novo = when (val resultado = buscaLugar.buscar(termo)) {
                is ResultadoBuscaLugar.Sucesso -> if (resultado.lugares.isEmpty()) {
                    EstadoBusca(texto = termo, mensagem = "Nenhuma cidade encontrada para \"$termo\".")
                } else {
                    EstadoBusca(texto = termo, resultados = resultado.lugares)
                }
                ResultadoBuscaLugar.SemConexao ->
                    EstadoBusca(texto = termo, mensagem = "Sem conexão para buscar cidades.")
                ResultadoBuscaLugar.Falha ->
                    EstadoBusca(texto = termo, mensagem = "Não foi possível buscar cidades agora.")
            }
            _busca.value = novo
        }
    }

    fun escolherLugar(lugar: Lugar) {
        lugarEscolhido = lugar
        _busca.value = EstadoBusca(texto = lugar.nome)
        consultar(lugar)
    }

    fun usarLocalizacaoAtual() {
        lugarEscolhido = null
        _busca.value = EstadoBusca()
        carregar()
    }

    private fun consultar(lugar: Lugar) {
        consulta?.cancel()
        _estado.value = EstadoPrevisao.Carregando
        consulta = viewModelScope.launch {
            _estado.value = obter(lugar)
        }
    }

    private suspend fun obter(lugar: Lugar): EstadoPrevisao =
        when (val resultado = repositorio.obterPrevisao(lugar)) {
            is ResultadoPrevisao.Sucesso -> EstadoPrevisao.Pronto(
                previsao = resultado.previsao,
                mostrarHoras = !resultado.semConexao,
            )
            is ResultadoPrevisao.Falha -> EstadoPrevisao.Erro(resultado.erro)
        }

    companion object {
        const val TEMPO_LOCALIZACAO_MS = 30_000L

        /** Usado quando o GPS, a rede ou a permissão de localização não fornecem uma posição. */
        val LUGAR_PADRAO = Lugar(
            nome = "São Paulo",
            latitude = -23.5505,
            longitude = -46.6333,
            detalhe = "SP, Brasil",
        )
    }
}
