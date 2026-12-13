package com.example.previsaotempo.dominio

sealed interface ResultadoBuscaLugar {
    data class Sucesso(val lugares: List<Lugar>) : ResultadoBuscaLugar
    data object SemConexao : ResultadoBuscaLugar
    data object Falha : ResultadoBuscaLugar
}

/** Busca de cidades por nome (geocodificação). */
interface BuscaLugar {
    suspend fun buscar(termo: String): ResultadoBuscaLugar
}
