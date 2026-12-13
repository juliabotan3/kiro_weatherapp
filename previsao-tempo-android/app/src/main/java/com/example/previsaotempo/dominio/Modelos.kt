package com.example.previsaotempo.dominio

import java.time.LocalDate
import java.time.LocalDateTime

/** Lugar consultado. Coordenadas são as únicas informações enviadas à Open-Meteo. */
data class Lugar(
    val nome: String,
    val latitude: Double,
    val longitude: Double,
    /** Região e país para diferenciar cidades homônimas, ex.: "São Paulo, Brasil". */
    val detalhe: String = "",
)

/** Origem do dado mostrado: rede ou cache salvo no aparelho. */
enum class OrigemPrevisao { REDE, CACHE }

data class PrevisaoAtual(
    val temperatura: Double,
    val condicao: String,
    val chanceChuva: Int,
    val chuvaMm: Double,
)

data class HoraPrevisao(
    val hora: LocalDateTime,
    val temperatura: Double,
    val condicao: String,
    val chanceChuva: Int,
)

data class DiaPrevisao(
    val data: LocalDate,
    val maxima: Double,
    val minima: Double,
    val condicao: String,
    val chanceChuva: Int,
    val chuvaMm: Double,
)

/** Previsão completa de um lugar, com o instante em que os dados foram obtidos. */
data class Previsao(
    val lugar: Lugar,
    val atualizadaEm: LocalDateTime,
    val origem: OrigemPrevisao,
    val atual: PrevisaoAtual,
    val horas: List<HoraPrevisao>,
    val dias: List<DiaPrevisao>,
)
