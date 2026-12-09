package com.example.travelkz

import com.example.travelkz.utils.Validators
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LoginValidationTest {
    @Test
    fun acceptsValidEmailAndPassword() {
        val result = Validators.validateLogin(
            "demo@travelkz.kz",
            "123456",
            "empty",
            "email",
            "short"
        )
        assertTrue(result.isValid)
    }

    @Test
    fun rejectsEmptyFields() {
        val result = Validators.validateLogin("", "", "empty", "email", "short")
        assertFalse(result.isValid)
        assertTrue(result.emailError == "empty")
        assertTrue(result.passwordError == "empty")
    }

    @Test
    fun rejectsInvalidEmail() {
        val result = Validators.validateLogin("not-an-email", "123456", "empty", "email", "short")
        assertFalse(result.isValid)
        assertTrue(result.emailError == "email")
    }

    @Test
    fun rejectsShortPassword() {
        val result = Validators.validateLogin("demo@travelkz.kz", "123", "empty", "email", "short")
        assertFalse(result.isValid)
        assertTrue(result.passwordError == "short")
    }
}
