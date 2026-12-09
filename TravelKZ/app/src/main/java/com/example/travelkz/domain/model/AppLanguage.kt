package com.example.travelkz.domain.model

enum class AppLanguage(val code: String) {
    KK("kk"),
    RU("ru"),
    EN("en");

    companion object {
        fun fromCode(code: String): AppLanguage =
            entries.firstOrNull { it.code == code } ?: KK
    }
}
