package com.example.previsaotempo.dominio

/** Erros de consulta devolvidos ao chamador (contract-summary.md, C-1). */
enum class ErroPrevisao {
    /** Sem conexão e sem cache válido (FR4.5). */
    SEM_CONEXAO_SEM_CACHE,

    /** Resposta inválida ou erro do servidor (FR5.2). */
    CONSULTA_FALHOU,

    /** Passou de 3 segundos sem cache válido (FR5.1). */
    TEMPO_ESGOTADO,
}

sealed interface ResultadoPrevisao {
    /**
     * Previsão disponível.
     * [semConexao] = true quando veio do cache porque não há rede: a tela esconde as horas (Q1 offline).
     */
    data class Sucesso(
        val previsao: Previsao,
        val semConexao: Boolean,
    ) : ResultadoPrevisao

    data class Falha(val erro: ErroPrevisao) : ResultadoPrevisao
}

/** Interface pública da unidade previsao-cache (C-1). */
interface RepositorioPrevisao {
    suspend fun obterPrevisao(lugar: Lugar): ResultadoPrevisao
}
