package com.example.travelkz

import com.example.travelkz.utils.Validators
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RegistrationValidationTest {
    @Test
    fun acceptsCompleteForm() {
        val result = Validators.validateRegistration(
            fullName = "Aigerim",
            phone = "+77011234567",
            email = "aigerim@travelkz.kz",
            password = "123456",
            confirmPassword = "123456",
            privacyAccepted = true,
            emptyField = "empty",
            invalidEmail = "email",
            shortPassword = "short",
            passwordMismatch = "mismatch",
            privacyRequired = "privacy"
        )
        assertTrue(result.isValid)
    }

    @Test
    fun rejectsPasswordMismatch() {
        val result = Validators.validateRegistration(
            "Aigerim", "+7701", "a@b.kz", "123456", "654321", true,
            "empty", "email", "short", "mismatch", "privacy"
        )
        assertFalse(result.isValid)
        assertTrue(result.confirmPasswordError == "mismatch")
    }

    @Test
    fun rejectsMissingPrivacy() {
        val result = Validators.validateRegistration(
            "Aigerim", "+7701", "a@b.kz", "123456", "123456", false,
            "empty", "email", "short", "mismatch", "privacy"
        )
        assertFalse(result.isValid)
        assertTrue(result.privacyError == "privacy")
    }

    @Test
    fun rejectsEmptyName() {
        val result = Validators.validateRegistration(
            "", "+7701", "a@b.kz", "123456", "123456", true,
            "empty", "email", "short", "mismatch", "privacy"
        )
        assertFalse(result.isValid)
        assertTrue(result.fullNameError == "empty")
    }
}
