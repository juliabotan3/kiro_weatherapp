package com.example.previsaotempo.dados

import com.example.previsaotempo.dominio.DiaPrevisao
import com.example.previsaotempo.dominio.HoraPrevisao
import com.example.previsaotempo.dominio.Lugar
import com.example.previsaotempo.dominio.OrigemPrevisao
import com.example.previsaotempo.dominio.Previsao
import com.example.previsaotempo.dominio.PrevisaoAtual
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.double
import kotlinx.serialization.json.int
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.temporal.ChronoUnit

/**
 * Converte a resposta da Open-Meteo no modelo do app.
 * Só lê os campos do contrato (contract-summary.md, C-2).
 *
 * A Open-Meteo só publica `precipitation_probability` nas séries horárias.
 * Por isso a chance de chuva atual é a da hora corrente na série horária.
 */
object RespostaOpenMeteo {
    private val json = Json { ignoreUnknownKeys = true }

    /** Lança [IllegalArgumentException] ou [kotlinx.serialization.SerializationException] se o corpo for inválido. */
    fun converter(corpo: String, lugar: Lugar, origem: OrigemPrevisao = OrigemPrevisao.REDE): Previsao {
        val raiz = json.parseToJsonElement(corpo).jsonObject
        val atual = raiz.getValue("current").jsonObject
        val horas = raiz.getValue("hourly").jsonObject
        val dias = raiz.getValue("daily").jsonObject

        val atualizadaEm = LocalDateTime.parse(atual.getValue("time").jsonPrimitive.content)
        val horaAtual = atualizadaEm.truncatedTo(ChronoUnit.HOURS)
        val horasLidas = lerHoras(horas)
        val chanceAtual = horasLidas.firstOrNull { it.hora == horaAtual }?.chanceChuva
            ?: throw IllegalArgumentException("Hora atual ausente na série horária")

        return Previsao(
            lugar = lugar,
            atualizadaEm = atualizadaEm,
            origem = origem,
            atual = PrevisaoAtual(
                temperatura = atual.getValue("temperature_2m").jsonPrimitive.double,
                condicao = descricaoCondicao(atual.getValue("weather_code").jsonPrimitive.int),
                chanceChuva = chanceAtual,
                chuvaMm = atual.getValue("precipitation").jsonPrimitive.double,
            ),
            horas = horasLidas.filter { it.hora >= horaAtual && it.hora.toLocalDate() == horaAtual.toLocalDate() },
            dias = lerDias(dias),
        )
    }

    private fun lerHoras(horas: JsonObject): List<HoraPrevisao> {
        val tempos = horas.getValue("time").jsonArray
        val temperaturas = horas.getValue("temperature_2m").jsonArray
        val codigos = horas.getValue("weather_code").jsonArray
        val chuvas = horas.getValue("precipitation_probability").jsonArray

        return tempos.indices.map { i ->
            HoraPrevisao(
                hora = LocalDateTime.parse(tempos[i].jsonPrimitive.content),
                temperatura = temperaturas[i].jsonPrimitive.double,
                condicao = descricaoCondicao(codigos[i].jsonPrimitive.int),
                chanceChuva = chuvas[i].jsonPrimitive.int,
            )
        }
    }

    /** 16 dias, começando hoje (Q2 de Funcional Design). */
    private fun lerDias(dias: JsonObject): List<DiaPrevisao> {
        val datas = dias.getValue("time").jsonArray
        val maximas = dias.getValue("temperature_2m_max").jsonArray
        val minimas = dias.getValue("temperature_2m_min").jsonArray
        val codigos = dias.getValue("weather_code").jsonArray
        val chuvas = dias.getValue("precipitation_probability_max").jsonArray
        val milimetros = dias.getValue("precipitation_sum").jsonArray

        return datas.indices.map { i ->
            DiaPrevisao(
                data = LocalDate.parse(datas[i].jsonPrimitive.content),
                maxima = maximas[i].jsonPrimitive.double,
                minima = minimas[i].jsonPrimitive.double,
                condicao = descricaoCondicao(codigos[i].jsonPrimitive.int),
                chanceChuva = chuvas[i].jsonPrimitive.int,
                chuvaMm = milimetros[i].jsonPrimitive.double,
            )
        }
    }

    /** Tabela simplificada dos códigos WMO usados pela Open-Meteo. */
    fun descricaoCondicao(codigo: Int): String = when (codigo) {
        0 -> "Céu limpo"
        1, 2 -> "Parcialmente nublado"
        3 -> "Nublado"
        45, 48 -> "Neblina"
        51, 53, 55, 56, 57 -> "Garoa"
        61, 63, 65, 66, 67, 80, 81, 82 -> "Chuva"
        71, 73, 75, 77, 85, 86 -> "Neve"
        95, 96, 99 -> "Tempestade"
        else -> "Condição desconhecida"
    }
}
