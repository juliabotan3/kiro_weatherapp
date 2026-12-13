package com.example.previsaotempo.dados

import com.example.previsaotempo.dominio.Lugar
import org.junit.Assert.assertTrue
import org.junit.Test

class ClienteOpenMeteoTest {

    @Test
    fun `url pede 16 dias, fuso automatico e so os campos do contrato`() {
        val url = ClienteOpenMeteo().montarUrl(Lugar("Teste", -23.5505, -46.6333))

        assertTrue(url.startsWith("https://api.open-meteo.com/v1/forecast?"))
        assertTrue(url.contains("latitude=-23.5505"))
        assertTrue(url.contains("longitude=-46.6333"))
        assertTrue(url.contains("timezone=auto"))
        assertTrue(url.contains("forecast_days=16"))
        assertTrue(url.contains("current=temperature_2m,weather_code,precipitation&"))
        assertTrue(url.contains("precipitation_probability_max"))
    }

    @Test
    fun `coordenadas usam ponto decimal mesmo em locale com virgula`() {
        val anterior = java.util.Locale.getDefault()
        try {
            java.util.Locale.setDefault(java.util.Locale.forLanguageTag("pt-BR"))
            val url = ClienteOpenMeteo().montarUrl(Lugar("Teste", -23.5, 0.25))

            assertTrue(url.contains("latitude=-23.5000"))
            assertTrue(url.contains("longitude=0.2500"))
        } finally {
            java.util.Locale.setDefault(anterior)
        }
    }
}
