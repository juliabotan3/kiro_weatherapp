package com.example.previsaotempo.dados

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GeocodificacaoOpenMeteoTest {

    private val corpo = """
        {
          "results": [
            {"name": "Campinas", "latitude": -22.90556, "longitude": -47.06083,
             "country": "Brasil", "admin1": "São Paulo"},
            {"name": "Campina Grande", "latitude": -7.23, "longitude": -35.88,
             "country": "Brasil"}
          ],
          "generationtime_ms": 0.5
        }
    """.trimIndent()

    @Test
    fun `converte resultados em lugares com regiao e pais`() {
        val lugares = RespostaGeocodificacao.converter(corpo)

        assertEquals(2, lugares.size)
        assertEquals("Campinas", lugares[0].nome)
        assertEquals(-22.90556, lugares[0].latitude, 0.0)
        assertEquals("São Paulo, Brasil", lugares[0].detalhe)
    }

    @Test
    fun `sem campo results a lista fica vazia`() {
        assertEquals(emptyList<Any>(), RespostaGeocodificacao.converter("""{"error": true, "reason": "x"}"""))
    }

    @Test
    fun `resultado sem admin1 usa so o pais`() {
        val lugares = RespostaGeocodificacao.converter(corpo)

        assertEquals("Brasil", lugares[1].detalhe)
    }

    @Test
    fun `url codifica o termo e pede idioma pt e no maximo 10 resultados`() {
        val url = GeocodificacaoOpenMeteo().montarUrl("  São Paulo ")

        assertTrue(url.startsWith("https://geocoding-api.open-meteo.com/v1/search?name="))
        assertTrue(url.contains("name=S%C3%A3o+Paulo"))
        assertTrue(url.contains("count=10"))
        assertTrue(url.contains("language=pt"))
    }
}
