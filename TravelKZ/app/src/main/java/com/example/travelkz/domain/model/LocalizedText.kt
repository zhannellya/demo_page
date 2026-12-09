package com.example.travelkz.domain.model

data class LocalizedText(
    val kk: String,
    val ru: String,
    val en: String
) {
    fun of(language: AppLanguage): String = when (language) {
        AppLanguage.KK -> kk
        AppLanguage.RU -> ru
        AppLanguage.EN -> en
    }

    companion object {
        fun all(value: String) = LocalizedText(kk = value, ru = value, en = value)
    }
}
