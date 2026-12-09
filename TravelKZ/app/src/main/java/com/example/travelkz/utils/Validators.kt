package com.example.travelkz.utils

data class LoginValidationResult(
    val emailError: String? = null,
    val passwordError: String? = null
) {
    val isValid: Boolean get() = emailError == null && passwordError == null
}

data class RegistrationValidationResult(
    val fullNameError: String? = null,
    val phoneError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val privacyError: String? = null
) {
    val isValid: Boolean
        get() = listOf(
            fullNameError,
            phoneError,
            emailError,
            passwordError,
            confirmPasswordError,
            privacyError
        ).all { it == null }
}

object Validators {
    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun isEmailValid(email: String): Boolean = emailRegex.matches(email.trim())

    fun isPasswordValid(password: String): Boolean = password.length >= 6

    fun validateLogin(
        email: String,
        password: String,
        emptyField: String,
        invalidEmail: String,
        shortPassword: String
    ): LoginValidationResult {
        val emailError = when {
            email.isBlank() -> emptyField
            !isEmailValid(email) -> invalidEmail
            else -> null
        }
        val passwordError = when {
            password.isBlank() -> emptyField
            !isPasswordValid(password) -> shortPassword
            else -> null
        }
        return LoginValidationResult(emailError, passwordError)
    }

    fun validateRegistration(
        fullName: String,
        phone: String,
        email: String,
        password: String,
        confirmPassword: String,
        privacyAccepted: Boolean,
        emptyField: String,
        invalidEmail: String,
        shortPassword: String,
        passwordMismatch: String,
        privacyRequired: String
    ): RegistrationValidationResult {
        return RegistrationValidationResult(
            fullNameError = if (fullName.isBlank()) emptyField else null,
            phoneError = if (phone.isBlank()) emptyField else null,
            emailError = when {
                email.isBlank() -> emptyField
                !isEmailValid(email) -> invalidEmail
                else -> null
            },
            passwordError = when {
                password.isBlank() -> emptyField
                !isPasswordValid(password) -> shortPassword
                else -> null
            },
            confirmPasswordError = when {
                confirmPassword.isBlank() -> emptyField
                password != confirmPassword -> passwordMismatch
                else -> null
            },
            privacyError = if (!privacyAccepted) privacyRequired else null
        )
    }
}
