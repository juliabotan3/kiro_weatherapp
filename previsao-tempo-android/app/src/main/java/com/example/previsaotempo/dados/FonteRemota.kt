package com.example.previsaotempo.dados

import com.example.previsaotempo.dominio.Lugar
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.util.Locale

/** Resposta HTTP diferente de 200 da Open-Meteo. */
class ErroServidor(val codigoHttp: Int) : Exception("Open-Meteo respondeu HTTP $codigoHttp")

/** Origem do corpo JSON da previsão. Falhas de rede saem como [IOException]. */
interface FonteRemota {
    suspend fun buscar(lugar: Lugar): String
}

/** Cliente HTTP somente leitura para a Open-Meteo (C-2). */
class ClienteOpenMeteo(
    private val urlBase: String = "https://api.open-meteo.com/v1/forecast",
) : FonteRemota {

    override suspend fun buscar(lugar: Lugar): String = withContext(Dispatchers.IO) {
        val conexao = URL(montarUrl(lugar)).openConnection() as HttpURLConnection
        try {
            conexao.requestMethod = "GET"
            // O tempo total é controlado pelo repositório (3 s). Estes limites só evitam conexões penduradas.
            conexao.connectTimeout = 5_000
            conexao.readTimeout = 5_000
            val codigo = conexao.responseCode
            if (codigo != HttpURLConnection.HTTP_OK) throw ErroServidor(codigo)
            conexao.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        } finally {
            conexao.disconnect()
        }
    }

    internal fun montarUrl(lugar: Lugar): String {
        val latitude = String.format(Locale.ROOT, "%.4f", lugar.latitude)
        val longitude = String.format(Locale.ROOT, "%.4f", lugar.longitude)
        val parametros = listOf(
            "latitude=$latitude",
            "longitude=$longitude",
            "timezone=auto",
            "forecast_days=16",
            "current=temperature_2m,weather_code,precipitation",
            "hourly=temperature_2m,weather_code,precipitation_probability",
            "daily=weather_code,temperature_2m_max,temperature_2m_min,precipitation_probability_max,precipitation_sum",
        )
        return "$urlBase?${parametros.joinToString("&")}"
    }
}
