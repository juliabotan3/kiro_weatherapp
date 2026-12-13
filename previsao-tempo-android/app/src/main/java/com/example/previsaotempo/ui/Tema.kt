package com.example.previsaotempo.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

/** Tema Material 3 que segue o modo claro ou escuro do sistema. */
@Composable
fun TemaPrevisao(content: @Composable () -> Unit) {
    val escuro = isSystemInDarkTheme()
    MaterialTheme(
        colorScheme = if (escuro) darkColorScheme() else lightColorScheme(),
        content = content,
    )
}
