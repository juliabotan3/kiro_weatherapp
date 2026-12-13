package com.example.previsaotempo.ui

import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.time.format.TextStyle
import java.util.Locale

/** Texto do "Atualizado em" (rascunho Q3): "Hoje às 14:30" ou data e hora em outro dia. */
fun formatarAtualizadoEm(momento: LocalDateTime, hoje: LocalDate = LocalDate.now()): String {
    val hora = momento.format(DateTimeFormatter.ofPattern("HH:mm", Locale("pt", "BR")))
    return if (momento.toLocalDate() == hoje) {
        "Hoje às $hora"
    } else {
        "${momento.format(DateTimeFormatter.ofPattern("dd/MM", Locale("pt", "BR")))} às $hora"
    }
}

/** Nome do dia da semana com a data, ex.: "Seg 10/06". */
fun formatarDia(data: LocalDate, hoje: LocalDate = LocalDate.now()): String {
    if (data == hoje) return "Hoje"
    val diaSemana = data.dayOfWeek.getDisplayName(TextStyle.SHORT, Locale("pt", "BR"))
        .replaceFirstChar { it.uppercase() }
    return "$diaSemana ${data.format(DateTimeFormatter.ofPattern("dd/MM", Locale("pt", "BR")))}"
}

fun formatarGraus(valor: Double): String = "${Math.round(valor)}°"
