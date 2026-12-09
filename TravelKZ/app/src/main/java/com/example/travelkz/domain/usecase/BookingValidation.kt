package com.example.travelkz.domain.usecase

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

data class BookingValidationResult(
    val dateError: String? = null,
    val guestsError: String? = null,
    val nameError: String? = null,
    val phoneError: String? = null,
    val emailError: String? = null
) {
    val isValid: Boolean
        get() = listOf(dateError, guestsError, nameError, phoneError, emailError).all { it == null }
}

object BookingValidation {
    fun isPastDate(isoDate: String): Boolean {
        return try {
            val parsed = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(isoDate) ?: return true
            val selected = Calendar.getInstance().apply {
                time = parsed
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            val today = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            selected.before(today)
        } catch (_: Exception) {
            true
        }
    }

    fun isAfterMaxDate(isoDate: String): Boolean = isoDate > "2027-12-31"
}
