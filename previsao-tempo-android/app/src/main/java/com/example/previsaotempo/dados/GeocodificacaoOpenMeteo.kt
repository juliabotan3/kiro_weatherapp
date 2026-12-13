package com.example.previsaotempo.dados

import com.example.previsaotempo.dominio.BuscaLugar
import com.example.previsaotempo.dominio.Lugar
import com.example.previsaotempo.dominio.ResultadoBuscaLugar
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import kotlinx.serialization.json.double
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/** Lê o JSON de /v1/search da Open-Meteo Geocoding. Sem o campo `results`, a lista fica vazia. */
object RespostaGeocodificacao {
    private val json = Json { ignoreUnknownKeys = true }

    fun converter(corpo: String): List<Lugar> {
        val resultados = json.parseToJsonElement(corpo).jsonObject["results"]?.jsonArray ?: return emptyList()
        return resultados.map { item ->
            val objeto = item.jsonObject
            val regiaoEPais = listOfNotNull(
                objeto["admin1"]?.jsonPrimitive?.content?.takeIf { it.isNotBlank() },
                objeto["country"]?.jsonPrimitive?.content?.takeIf { it.isNotBlank() },
            )
            Lugar(
                nome = objeto.getValue("name").jsonPrimitive.content,
                latitude = objeto.getValue("latitude").jsonPrimitive.double,
                longitude = objeto.getValue("longitude").jsonPrimitive.double,
                detalhe = regiaoEPais.joinToString(", "),
            )
        }
    }
}

/** Cliente de geocodificação da Open-Meteo, somente leitura. */
class GeocodificacaoOpenMeteo(
    private val urlBase: String = "https://geocoding-api.open-meteo.com/v1/search",
    private val limite: Int = 10,
) : BuscaLugar {

    override suspend fun buscar(termo: String): ResultadoBuscaLugar = try {
        val corpo = buscarCorpo(termo)
        ResultadoBuscaLugar.Sucesso(RespostaGeocodificacao.converter(corpo))
    } catch (e: IOException) {
        ResultadoBuscaLugar.SemConexao
    } catch (e: ErroServidor) {
        ResultadoBuscaLugar.Falha
    } catch (e: IllegalArgumentException) {
        ResultadoBuscaLugar.Falha
    } catch (e: kotlinx.serialization.SerializationException) {
        ResultadoBuscaLugar.Falha
    }

    private suspend fun buscarCorpo(termo: String): String = withContext(Dispatchers.IO) {
        val conexao = URL(montarUrl(termo)).openConnection() as HttpURLConnection
        try {
            conexao.requestMethod = "GET"
            conexao.connectTimeout = 5_000
            conexao.readTimeout = 5_000
            val codigo = conexao.responseCode
            if (codigo != HttpURLConnection.HTTP_OK) throw ErroServidor(codigo)
            conexao.inputStream.bufferedReader(Charsets.UTF_8).use { it.readText() }
        } finally {
            conexao.disconnect()
        }
    }

    internal fun montarUrl(termo: String): String {
        val nome = URLEncoder.encode(termo.trim(), "UTF-8")
        return "$urlBase?name=$nome&count=$limite&language=pt&format=json"
    }
}
