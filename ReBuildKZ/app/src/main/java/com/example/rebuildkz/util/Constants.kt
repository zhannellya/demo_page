package com.example.rebuildkz.util

object Constants {
    const val DATABASE_NAME = "rebuildkz.db"
    const val PREFS_NAME = "rebuildkz_session"

    val UNITS = listOf("дана", "м²", "м³", "кг", "т", "қалта", "қорап", "метр")

    val PHOTO_KEYS = listOf(
        "brick", "block", "tile", "wood", "paint", "metal", "plumbing", "door", "window", "other"
    )

    val PHOTO_LABELS = mapOf(
        "brick" to "Кірпіш",
        "block" to "Блок",
        "tile" to "Плитка",
        "wood" to "Ағаш",
        "paint" to "Бояу",
        "metal" to "Металл",
        "plumbing" to "Сантехника",
        "door" to "Есік",
        "window" to "Терезе",
        "other" to "Басқа"
    )
}
