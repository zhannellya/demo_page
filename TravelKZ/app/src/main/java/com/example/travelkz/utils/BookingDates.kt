package com.example.travelkz.utils

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

object BookingDates {
    const val MAX_ISO = "2027-12-31"

    fun maxMillis(): Long {
        val cal = Calendar.getInstance().apply {
            set(Constants.BOOKING_MAX_YEAR, Calendar.DECEMBER, 31, 23, 59, 59)
            set(Calendar.MILLISECOND, 999)
        }
        return cal.timeInMillis
    }

    fun todayMillis(): Long {
        val cal = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return cal.timeInMillis
    }

    fun isoToMillis(iso: String): Long? = try {
        SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(iso)?.time
    } catch (_: Exception) {
        null
    }

    fun millisToIso(millis: Long): String {
        return SimpleDateFormat("yyyy-MM-dd", Locale.US).format(millis)
    }

    fun isAfterMax(isoDate: String): Boolean = isoDate > MAX_ISO

    fun extendThrough2027(dates: List<String>): List<String> {
        val extra = dates.mapNotNull { value ->
            if (value.startsWith("2026-")) value.replaceFirst("2026", "2027") else null
        }
        return (dates + extra).distinct().sorted()
    }

    fun selectable(dates: List<String>): List<String> =
        extendThrough2027(dates).filterNot { BookingValidationCompat.isPast(it) || isAfterMax(it) }
}

private object BookingValidationCompat {
    fun isPast(iso: String): Boolean {
        return try {
            val parsed = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(iso) ?: return true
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
}
