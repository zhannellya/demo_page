package com.example.rebuildkz.util

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ValidatorsTest {
    @Test
    fun validEmail() {
        assertTrue(Validators.isValidEmail("user@rebuild.kz"))
        assertTrue(Validators.isValidEmail("admin@rebuild.kz"))
    }

    @Test
    fun invalidEmail() {
        assertFalse(Validators.isValidEmail(""))
        assertFalse(Validators.isValidEmail("not-an-email"))
        assertFalse(Validators.isValidEmail("a@b"))
        assertFalse(Validators.isValidEmail("user@"))
    }

    @Test
    fun passwordLength() {
        assertFalse(Validators.isValidPassword("12345"))
        assertTrue(Validators.isValidPassword("123456"))
        assertTrue(Validators.isValidPassword("admin123"))
    }

    @Test
    fun emptyFields() {
        assertTrue(Validators.isBlank(""))
        assertTrue(Validators.isBlank("   "))
        assertTrue(Validators.isBlank(null))
        assertFalse(Validators.isBlank("кірпіш"))
    }

    @Test
    fun nonNegativeNumbers() {
        assertTrue(Validators.isNonNegative(0.0))
        assertTrue(Validators.isNonNegative(12.5))
        assertFalse(Validators.isNonNegative(-1.0))
        assertTrue(Validators.parseNonNegative("0") == 0.0)
        assertTrue(Validators.parseNonNegative("15.5") == 15.5)
        assertTrue(Validators.parseNonNegative("-3") == null)
        assertTrue(Validators.parseNonNegative("abc") == null)
    }
}
