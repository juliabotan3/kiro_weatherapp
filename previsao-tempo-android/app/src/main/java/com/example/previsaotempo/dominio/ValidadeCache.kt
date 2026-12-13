package com.example.previsaotempo.dominio

import java.time.Duration
import java.time.LocalDateTime

/**
 * Regra do cache (FR4.6): a previsão vale por 24 horas a partir da atualização.
 * Passado esse prazo, o dado é tratado como ausente.
 */
object ValidadeCache {
    val PRAZO: Duration = Duration.ofHours(24)

    fun estaValido(atualizadaEm: LocalDateTime, agora: LocalDateTime): Boolean {
        if (agora.isBefore(atualizadaEm)) return false
        return Duration.between(atualizadaEm, agora) <= PRAZO
    }
}
