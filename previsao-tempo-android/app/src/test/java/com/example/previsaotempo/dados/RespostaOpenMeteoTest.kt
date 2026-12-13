package com.example.previsaotempo.dados

import com.example.previsaotempo.dominio.Lugar
import com.example.previsaotempo.dominio.OrigemPrevisao
import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.time.LocalDate
import java.time.LocalDateTime

class RespostaOpenMeteoTest {

    private val lugar = Lugar("Teste", -23.55, -46.63)

    /** Corpo de exemplo no formato da Open-Meteo, com os campos do contrato C-2. */
    private val corpo = """
        {
          "latitude": -23.55,
          "longitude": -46.63,
          "current": {"time": "2024-06-10T14:15", "temperature_2m": 21.5, "weather_code": 3, "precipitation": 0.0},
          "hourly": {
            "time": ["2024-06-10T13:00", "2024-06-10T14:00", "2024-06-10T15:00"],
            "temperature_2m": [20.0, 21.5, 22.0],
            "weather_code": [1, 3, 61],
            "precipitation_probability": [10, 20, 70]
          },
          "daily": {
            "time": ["2024-06-10", "2024-06-11"],
            "temperature_2m_max": [24.0, 26.0],
            "temperature_2m_min": [15.0, 16.0],
            "weather_code": [3, 61],
            "precipitation_probability_max": [20, 80],
            "precipitation_sum": [0.0, 4.2]
          }
        }
    """.trimIndent()

    @Test
    fun `atual usa a chance de chuva da hora corrente da serie horaria`() {
        val previsao = RespostaOpenMeteo.converter(corpo, lugar)

        assertEquals(21.5, previsao.atual.temperatura, 0.0)
        assertEquals("Nublado", previsao.atual.condicao)
        assertEquals(20, previsao.atual.chanceChuva)
        assertEquals(0.0, previsao.atual.chuvaMm, 0.0)
        assertEquals(LocalDateTime.parse("2024-06-10T14:15"), previsao.atualizadaEm)
    }

    @Test
    fun `horas incluem so a partir da hora atual ate o fim do dia`() {
        val horas = RespostaOpenMeteo.converter(corpo, lugar).horas

        assertEquals(listOf(LocalDateTime.parse("2024-06-10T14:00"), LocalDateTime.parse("2024-06-10T15:00")), horas.map { it.hora })
        assertEquals("Chuva", horas[1].condicao)
        assertEquals(70, horas[1].chanceChuva)
    }

    @Test
    fun `dias comecam em hoje e trazem a condicao em texto`() {
        val dias = RespostaOpenMeteo.converter(corpo, lugar).dias

        assertEquals(2, dias.size)
        assertEquals(LocalDate.parse("2024-06-10"), dias[0].data)
        assertEquals("Chuva", dias[1].condicao)
        assertEquals(80, dias[1].chanceChuva)
        assertEquals(4.2, dias[1].chuvaMm, 0.0)
    }

    @Test
    fun `origem cache e repassada ao modelo`() {
        val previsao = RespostaOpenMeteo.converter(corpo, lugar, OrigemPrevisao.CACHE)

        assertEquals(OrigemPrevisao.CACHE, previsao.origem)
    }

    @Test
    fun `codigo WMO desconhecido vira texto generico`() {
        assertEquals("Condição desconhecida", RespostaOpenMeteo.descricaoCondicao(1234))
    }

    @Test
    fun `corpo sem campo obrigatorio gera erro`() {
        assertThrows(Exception::class.java) {
            RespostaOpenMeteo.converter("""{"current": {}}""", lugar)
        }
    }
}
