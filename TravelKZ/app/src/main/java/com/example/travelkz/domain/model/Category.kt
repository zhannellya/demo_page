package com.example.travelkz.domain.model

data class Category(
    val id: String,
    val name: LocalizedText,
    val icon: String
) {
    companion object {
        const val NATURE = "nature"
        const val MOUNTAINS = "mountains"
        const val LAKES = "lakes"
        const val HISTORY = "history"
        const val PARKS = "parks"
        const val CITIES = "cities"
        const val SACRED = "sacred"
        const val REST = "rest"
    }
}
