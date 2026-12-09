package com.example.rebuildkz.util

import com.example.rebuildkz.domain.model.ComplaintStatus
import com.example.rebuildkz.domain.model.ListingCondition
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.UserRole

object Labels {
    fun status(status: ListingStatus): String = when (status) {
        ListingStatus.PENDING -> "Күтуде"
        ListingStatus.APPROVED -> "Расталған"
        ListingStatus.REJECTED -> "Қабылданбады"
        ListingStatus.SOLD -> "Сатылды"
        ListingStatus.ARCHIVED -> "Мұрағат"
    }

    fun condition(condition: ListingCondition): String = when (condition) {
        ListingCondition.NEW -> "Жаңа"
        ListingCondition.USED -> "Қолданылған"
        ListingCondition.GOOD -> "Жақсы күйде"
    }

    fun offer(isFree: Boolean): String = if (isFree) "Тегін" else "Сатылады"

    fun role(role: UserRole): String = when (role) {
        UserRole.ADMIN -> "Әкімші"
        UserRole.USER -> "Пайдаланушы"
    }

    fun complaint(status: ComplaintStatus): String = when (status) {
        ComplaintStatus.OPEN -> "Ашық"
        ComplaintStatus.CLOSED -> "Жабық"
    }

    fun price(price: Double, isFree: Boolean): String =
        if (isFree) "Тегін" else "%,.0f ₸".format(price)

    fun photoColor(key: String): Long = when (key) {
        "brick" -> 0xFFB85C38
        "block" -> 0xFF8D9B6A
        "tile" -> 0xFFD9C2A3
        "wood" -> 0xFF8D6E4C
        "paint" -> 0xFF5B8C5A
        "metal" -> 0xFF6B7280
        "plumbing" -> 0xFF3D7A8C
        "door" -> 0xFF6D4C41
        "window" -> 0xFF90CAF9
        else -> 0xFF8D8578
    }
}
