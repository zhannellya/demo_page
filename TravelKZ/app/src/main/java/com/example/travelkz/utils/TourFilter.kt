package com.example.travelkz.utils

import com.example.travelkz.domain.model.Tour

enum class TourSort {
    POPULAR,
    PRICE_ASC,
    PRICE_DESC,
    RATING
}

enum class TourViewMode {
    LIST,
    GRID
}

data class TourFilterState(
    val query: String = "",
    val regionId: String? = null,
    val categoryId: String? = null,
    val minPrice: Int? = null,
    val maxPrice: Int? = null,
    val minRating: Float? = null,
    val minDuration: Int? = null,
    val maxDuration: Int? = null,
    val sort: TourSort = TourSort.POPULAR
) {
    val isEmpty: Boolean
        get() = query.isBlank() &&
            regionId == null &&
            categoryId == null &&
            minPrice == null &&
            maxPrice == null &&
            minRating == null &&
            minDuration == null &&
            maxDuration == null &&
            sort == TourSort.POPULAR
}

object TourFilter {
    fun apply(tours: List<Tour>, filter: TourFilterState): List<Tour> {
        val query = filter.query.trim().lowercase()
        val filtered = tours.filter { tour ->
            val matchesQuery = query.isEmpty() ||
                tour.name.kk.lowercase().contains(query) ||
                tour.name.ru.lowercase().contains(query) ||
                tour.name.en.lowercase().contains(query) ||
                tour.locationName.kk.lowercase().contains(query) ||
                tour.locationName.ru.lowercase().contains(query) ||
                tour.locationName.en.lowercase().contains(query) ||
                tour.description.kk.lowercase().contains(query)
            val matchesRegion = filter.regionId == null || tour.regionId == filter.regionId
            val matchesCategory = filter.categoryId == null || tour.categoryId == filter.categoryId
            val matchesMinPrice = filter.minPrice == null || tour.pricePerPerson >= filter.minPrice
            val matchesMaxPrice = filter.maxPrice == null || tour.pricePerPerson <= filter.maxPrice
            val matchesRating = filter.minRating == null || tour.rating >= filter.minRating
            val matchesMinDuration = filter.minDuration == null || tour.durationDays >= filter.minDuration
            val matchesMaxDuration = filter.maxDuration == null || tour.durationDays <= filter.maxDuration
            matchesQuery && matchesRegion && matchesCategory && matchesMinPrice &&
                matchesMaxPrice && matchesRating && matchesMinDuration && matchesMaxDuration
        }
        return when (filter.sort) {
            TourSort.POPULAR -> filtered.sortedWith(
                compareByDescending<Tour> { it.isPopular }.thenByDescending { it.rating }
            )
            TourSort.PRICE_ASC -> filtered.sortedBy { it.pricePerPerson }
            TourSort.PRICE_DESC -> filtered.sortedByDescending { it.pricePerPerson }
            TourSort.RATING -> filtered.sortedByDescending { it.rating }
        }
    }
}
