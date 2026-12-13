package com.example.previsaotempo.dominio

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDateTime

class ValidadeCacheTest {

    private val salvo = LocalDateTime.parse("2024-06-10T10:00")

    @Test
    fun `cache de ha 1 hora e valido`() {
        assertTrue(ValidadeCache.estaValido(salvo, LocalDateTime.parse("2024-06-10T11:00")))
    }

    @Test
    fun `cache exatamente no limite de 24 horas ainda e valido`() {
        assertTrue(ValidadeCache.estaValido(salvo, LocalDateTime.parse("2024-06-11T10:00")))
    }

    @Test
    fun `cache com mais de 24 horas nao e valido`() {
        assertFalse(ValidadeCache.estaValido(salvo, LocalDateTime.parse("2024-06-11T10:01")))
    }

    @Test
    fun `cache com data no futuro nao e valido`() {
        assertFalse(ValidadeCache.estaValido(salvo, LocalDateTime.parse("2024-06-10T09:59")))
    }
}
