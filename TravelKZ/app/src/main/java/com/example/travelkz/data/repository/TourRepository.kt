package com.example.travelkz.data.repository

import com.example.travelkz.data.demo.CatalogData
import com.example.travelkz.data.demo.DemoTours
import com.example.travelkz.domain.model.Category
import com.example.travelkz.domain.model.Region
import com.example.travelkz.domain.model.Tour
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map

class TourRepository {
    private val tours = MutableStateFlow(DemoTours.tours)

    fun observeTours(): Flow<List<Tour>> = tours

    fun observeTour(id: String): Flow<Tour?> = tours.map { list -> list.firstOrNull { it.id == id } }

    fun getTour(id: String): Tour? = tours.value.firstOrNull { it.id == id }

    fun categories(): List<Category> = CatalogData.categories

    fun regions(): List<Region> = CatalogData.regions

    fun similar(tour: Tour): List<Tour> =
        tours.value.filter { it.id != tour.id && (it.categoryId == tour.categoryId || it.regionId == tour.regionId) }
            .take(4)

    fun popular(): List<Tour> = tours.value.filter { it.isPopular }

    fun recommended(): List<Tour> = tours.value.sortedByDescending { it.rating }.take(6)

    fun specialOffers(): List<Tour> = tours.value.filter { it.isSpecialOffer }
}
