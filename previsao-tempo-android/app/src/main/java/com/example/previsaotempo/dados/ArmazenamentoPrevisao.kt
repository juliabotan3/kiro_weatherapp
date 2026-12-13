package com.example.previsaotempo.dados

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.previsaotempo.dominio.Lugar
import kotlinx.coroutines.flow.first
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

/** Corpo JSON salvo e o instante em que foi gravado no aparelho. */
data class RegistroCache(
    val corpo: String,
    val salvoEm: LocalDateTime,
)

/** Cache local por lugar (C7). Limite de 5 MB por registro (NFR). */
interface ArmazenamentoPrevisao {
    suspend fun ler(lugar: Lugar): RegistroCache?
    suspend fun salvar(lugar: Lugar, registro: RegistroCache)
}

private val Context.armazenamentoPrevisao: DataStore<Preferences> by preferencesDataStore(name = "previsao_cache")

/** Implementação em DataStore (sem banco; Room foi rejeitado no design). */
class ArmazenamentoDataStore(private val dataStore: DataStore<Preferences>) : ArmazenamentoPrevisao {

    override suspend fun ler(lugar: Lugar): RegistroCache? {
        val preferencias = dataStore.data.first()
        val corpo = preferencias[chaveCorpo(lugar)] ?: return null
        val milissegundos = preferencias[chaveSalvoEm(lugar)] ?: return null
        return RegistroCache(
            corpo = corpo,
            salvoEm = LocalDateTime.ofInstant(Instant.ofEpochMilli(milissegundos), ZoneId.systemDefault()),
        )
    }

    override suspend fun salvar(lugar: Lugar, registro: RegistroCache) {
        val milissegundos = registro.salvoEm.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
        dataStore.edit { preferencias ->
            preferencias[chaveCorpo(lugar)] = registro.corpo
            preferencias[chaveSalvoEm(lugar)] = milissegundos
        }
    }

    private fun chaveCorpo(lugar: Lugar) = stringPreferencesKey("corpo_${chaveLugar(lugar)}")
    private fun chaveSalvoEm(lugar: Lugar) = longPreferencesKey("salvo_${chaveLugar(lugar)}")
    private fun chaveLugar(lugar: Lugar) = "${lugar.latitude}_${lugar.longitude}"

    companion object {
        fun criar(context: Context): ArmazenamentoDataStore =
            ArmazenamentoDataStore(context.applicationContext.armazenamentoPrevisao)
    }
}
