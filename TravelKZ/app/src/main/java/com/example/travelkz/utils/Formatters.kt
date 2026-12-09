package com.example.travelkz.utils

import com.example.travelkz.domain.model.AppLanguage
import java.text.NumberFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Formatters {
    fun price(amount: Int, language: AppLanguage): String {
        val locale = when (language) {
            AppLanguage.KK -> Locale("kk", "KZ")
            AppLanguage.RU -> Locale("ru", "RU")
            AppLanguage.EN -> Locale.US
        }
        val formatted = NumberFormat.getIntegerInstance(locale).format(amount)
        return "$formatted ₸"
    }

    fun duration(days: Int, language: AppLanguage): String {
        return when (language) {
            AppLanguage.KK -> "$days күн"
            AppLanguage.RU -> "$days дн."
            AppLanguage.EN -> if (days == 1) "1 day" else "$days days"
        }
    }

    fun date(millis: Long, language: AppLanguage): String {
        val locale = when (language) {
            AppLanguage.KK -> Locale("kk", "KZ")
            AppLanguage.RU -> Locale("ru", "RU")
            AppLanguage.EN -> Locale.US
        }
        return SimpleDateFormat("dd.MM.yyyy", locale).format(Date(millis))
    }

    fun dateTime(millis: Long): String {
        return SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault()).format(Date(millis))
    }

    fun time(millis: Long): String {
        return SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(millis))
    }

    fun isoToDisplay(isoDate: String): String {
        return try {
            val parsed = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(isoDate)
            SimpleDateFormat("dd.MM.yyyy", Locale.US).format(parsed ?: Date())
        } catch (_: Exception) {
            isoDate
        }
    }
}
