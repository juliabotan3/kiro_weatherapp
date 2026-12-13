package com.example.previsaotempo.localizacao

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.util.Log
import androidx.core.content.ContextCompat
import com.example.previsaotempo.dominio.Lugar
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.job
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull

/** Localização atual do aparelho, usada como lugar da previsão. */
interface ProvedorLocalizacao {
    /** Devolve null quando não há permissão ou nenhuma posição pôde ser obtida. */
    suspend fun localizacaoAtual(): Lugar?
}

/**
 * Usa a API Fused Location do Google Play Services. Funciona com permissão aproximada
 * (ACCESS_COARSE_LOCATION). Se a leitura atual falhar, usa a última posição conhecida.
 */
class ProvedorLocalizacaoAndroid(private val context: Context) : ProvedorLocalizacao {

    @SuppressLint("MissingPermission")
    override suspend fun localizacaoAtual(): Lugar? {
        val permissaoConcedida = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        if (!permissaoConcedida) {
            Log.w(TAG, "Permissão de localização não concedida")
            return null
        }

        val cliente = LocationServices.getFusedLocationProviderClient(context)
        val fonteCancelamento = CancellationTokenSource()
        currentCoroutineContext().job.invokeOnCompletion { fonteCancelamento.cancel() }

        val atual: Location? = try {
            withTimeoutOrNull(TEMPO_LEITURA_ATUAL_MS) {
                cliente.getCurrentLocation(Priority.PRIORITY_BALANCED_POWER_ACCURACY, fonteCancelamento.token).await()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(TAG, "getCurrentLocation falhou: ${e.message}", e)
            null
        }
        if (atual == null) {
            fonteCancelamento.cancel()
            Log.w(TAG, "Leitura atual sem resposta em $TEMPO_LEITURA_ATUAL_MS ms; usando última posição")
        }

        val localizacao = atual ?: try {
            cliente.lastLocation.await()
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(TAG, "lastLocation falhou: ${e.message}", e)
            null
        }
        if (localizacao == null) Log.w(TAG, "Nenhuma posição disponível")

        return localizacao?.let {
            Lugar(nome = "Localização atual", latitude = it.latitude, longitude = it.longitude)
        }
    }

    private companion object {
        const val TAG = "PrevisaoLocalizacao"
        const val TEMPO_LEITURA_ATUAL_MS = 20_000L
    }
}
