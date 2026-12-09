package com.example.rebuildkz.util

object Validators {
    private val emailRegex = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")

    fun isValidEmail(email: String): Boolean =
        email.trim().isNotEmpty() && emailRegex.matches(email.trim())

    fun isValidPassword(password: String): Boolean = password.length >= 6

    fun isBlank(value: String?): Boolean = value?.trim().isNullOrEmpty()

    fun parseNonNegative(value: String): Double? {
        val parsed = value.trim().replace(',', '.').toDoubleOrNull() ?: return null
        if (parsed < 0) return null
        return parsed
    }

    fun isNonNegative(value: Double): Boolean = value >= 0.0
}
