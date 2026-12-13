package com.example.previsaotempo.ui

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class CoresTest {

    @Test
    fun `temperatura abaixo da menor parada usa o azul mais frio`() {
        assertEquals(corTemperatura(0.0), corTemperatura(-15.0))
    }

    @Test
    fun `temperatura acima da maior parada usa o vermelho`() {
        assertEquals(corTemperatura(35.0), corTemperatura(42.0))
    }

    @Test
    fun `frio tem mais azul e calor tem mais vermelho`() {
        val frio = corTemperatura(2.0)
        val calor = corTemperatura(33.0)

        assertTrue(frio.blue > frio.red)
        assertTrue(calor.red > calor.blue)
    }

    @Test
    fun `temperatura entre duas paradas fica com verde entre os dois extremos`() {
        val inicio = corTemperatura(10.0).green
        val fim = corTemperatura(18.0).green
        val meio = corTemperatura(14.0).green

        assertTrue(meio >= minOf(inicio, fim) && meio <= maxOf(inicio, fim))
    }
}
