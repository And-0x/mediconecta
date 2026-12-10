package com.utp.mediconecta

import com.utp.mediconecta.data.MedicationPharmacyRow
import com.utp.mediconecta.util.DateUtils
import com.utp.mediconecta.util.PasswordHasher
import com.utp.mediconecta.util.ValidationUtils
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import java.time.LocalDate

class MediConectaUnitTest {

    @Test
    fun passwordHasherProducesUniqueSaltsAndVerifiesPasswords() {
        val saltA = PasswordHasher.createSalt()
        val saltB = PasswordHasher.createSalt()
        assertNotEquals(saltA, saltB)

        val hash = PasswordHasher.hash("Andres123*", saltA)
        assertTrue(PasswordHasher.verify("Andres123*", saltA, hash))
        assertFalse(PasswordHasher.verify("WrongPass", saltA, hash))
        assertFalse(PasswordHasher.verify("Andres123*", saltB, hash))
    }

    @Test
    fun dateUtilsFormatsValidDatesAndHandlesInvalidInputs() {
        assertEquals("14", DateUtils.day("2026-03-14"))
        assertEquals("31", DateUtils.day("2026-12-31"))
        assertEquals("--", DateUtils.day("fecha-invalida"))
        assertEquals("---", DateUtils.month("fecha-invalida"))
        assertEquals("invalida", DateUtils.pretty("invalida"))

        val tomorrow = LocalDate.now().plusDays(1).toString()
        val yesterday = LocalDate.now().minusDays(1).toString()
        assertTrue(DateUtils.isUpcoming(LocalDate.now().toString()))
        assertTrue(DateUtils.isUpcoming(tomorrow))
        assertFalse(DateUtils.isUpcoming(yesterday))
    }

    @Test
    fun validationUtilsValidatesEmailsSplitsNamesAndBuildsInitials() {
        assertTrue(ValidationUtils.isValidEmail("andres.demo@mediconecta.app"))
        assertTrue(ValidationUtils.isValidEmail("  user+test@utp.ac.pa  "))
        assertFalse(ValidationUtils.isValidEmail("sin-arroba.com"))
        assertFalse(ValidationUtils.isValidEmail("user@"))
        assertFalse(ValidationUtils.isValidEmail(""))

        assertEquals("Andrés" to "Soto", ValidationUtils.splitFullName("  Andrés   Soto "))
        assertEquals("Roger" to "Herman Jr", ValidationUtils.splitFullName("Roger Herman Jr"))
        assertEquals("Alan" to "", ValidationUtils.splitFullName("Alan"))
        assertEquals("" to "", ValidationUtils.splitFullName("   "))

        assertEquals("AS", ValidationUtils.buildInitials("Andrés", "Soto"))
        assertEquals("A", ValidationUtils.buildInitials("Andrés", ""))
        assertEquals("MC", ValidationUtils.buildInitials("", " "))
    }

    @Test
    fun medicationPharmacyRowMapsToAvailabilityItem() {
        val row = MedicationPharmacyRow(
            medicamentoId = 3L,
            farmaciaId = 2L,
            farmaciaNombre = "Farmacia Metro",
            direccion = "El Dorado",
            telefono = "+507 300-7000",
            latitud = 9.00656,
            longitud = -79.533908,
            cantidad = 12,
            precio = 4.35
        )
        val item = row.toAvailabilityItem()
        assertEquals(2L, item.farmaciaId)
        assertEquals("Farmacia Metro", item.farmaciaNombre)
        assertEquals(12, item.cantidad)
        assertEquals(4.35, item.precio, 0.0001)
    }
}
