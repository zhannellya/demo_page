package com.example.travelkz.domain.model

data class Region(
    val id: String,
    val name: LocalizedText
) {
    companion object {
        const val ASTANA = "astana"
        const val ALMATY_CITY = "almaty_city"
        const val SHYMKENT = "shymkent"
        const val AKMOLA = "akmola"
        const val ALMATY_REGION = "almaty_region"
        const val TURKISTAN = "turkistan"
        const val MANGYSTAU = "mangystau"
        const val EAST_KZ = "east_kz"
        const val KARAGANDA = "karaganda"
        const val ZHETISU = "zhetisu"
        const val PAVLODAR = "pavlodar"
    }
}
