package com.example.previsaotempo.ui

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AcUnit
import androidx.compose.material.icons.filled.BlurOn
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Grain
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Thunderstorm
import androidx.compose.material.icons.filled.Umbrella
import androidx.compose.material.icons.filled.WbCloudy
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.vector.ImageVector

/** Ícone para a descrição da condição vinda de `RespostaOpenMeteo.descricaoCondicao`. */
fun iconeCondicao(condicao: String): ImageVector = when (condicao) {
    "Céu limpo" -> Icons.Filled.WbSunny
    "Parcialmente nublado" -> Icons.Filled.WbCloudy
    "Nublado" -> Icons.Filled.Cloud
    "Neblina" -> Icons.Filled.BlurOn
    "Garoa" -> Icons.Filled.Grain
    "Chuva" -> Icons.Filled.Umbrella
    "Neve" -> Icons.Filled.AcUnit
    "Tempestade" -> Icons.Filled.Thunderstorm
    else -> Icons.Filled.HelpOutline
}

private val paradasTemperatura: List<Pair<Double, Color>> = listOf(
    0.0 to Color(0xFF1565C0),
    10.0 to Color(0xFF29B6F6),
    18.0 to Color(0xFF66BB6A),
    26.0 to Color(0xFFFFA726),
    35.0 to Color(0xFFE53935),
)

/** Cor da temperatura: azul para frio, vermelho para calor, com transição linear entre as paradas. */
fun corTemperatura(celsius: Double): Color {
    val primeira = paradasTemperatura.first()
    val ultima = paradasTemperatura.last()
    if (celsius <= primeira.first) return primeira.second
    if (celsius >= ultima.first) return ultima.second
    val (inicio, corInicio) = paradasTemperatura.last { it.first <= celsius }
    val (fim, corFim) = paradasTemperatura.first { it.first >= celsius }
    if (fim == inicio) return corInicio
    val fracao = ((celsius - inicio) / (fim - inicio)).toFloat()
    return lerp(corInicio, corFim, fracao)
}

/** Cor do ícone por condição. Tons vivos e legíveis tanto no modo claro quanto no escuro. */
fun corCondicao(condicao: String): Color = when (condicao) {
    "Céu limpo" -> Color(0xFFFFB300)
    "Parcialmente nublado" -> Color(0xFFFFA726)
    "Nublado" -> Color(0xFF90A4AE)
    "Neblina" -> Color(0xFFB0BEC5)
    "Garoa" -> Color(0xFF4FC3F7)
    "Chuva" -> Color(0xFF1E88E5)
    "Neve" -> Color(0xFF81D4FA)
    "Tempestade" -> Color(0xFF9575CD)
    else -> Color(0xFF9E9E9E)
}
