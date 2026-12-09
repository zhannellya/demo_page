package com.example.travelkz

import com.example.travelkz.data.demo.DemoTours
import com.example.travelkz.domain.model.Category
import com.example.travelkz.domain.model.Region
import com.example.travelkz.utils.TourFilter
import com.example.travelkz.utils.TourFilterState
import com.example.travelkz.utils.TourSort
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TourFilterTest {
    private val tours = DemoTours.tours

    @Test
    fun filtersByRegion() {
        val result = TourFilter.apply(tours, TourFilterState(regionId = Region.ALMATY_REGION))
        assertTrue(result.isNotEmpty())
        assertTrue(result.all { it.regionId == Region.ALMATY_REGION })
    }

    @Test
    fun filtersByCategory() {
        val result = TourFilter.apply(tours, TourFilterState(categoryId = Category.LAKES))
        assertTrue(result.any { it.id == "kolsai" })
        assertTrue(result.all { it.categoryId == Category.LAKES })
    }

    @Test
    fun sortsByPriceAscending() {
        val result = TourFilter.apply(tours, TourFilterState(sort = TourSort.PRICE_ASC))
        assertEquals(result.minBy { it.pricePerPerson }.id, result.first().id)
        assertTrue(result.zipWithNext { a, b -> a.pricePerPerson <= b.pricePerPerson }.all { it })
    }

    @Test
    fun searchesByName() {
        val result = TourFilter.apply(tours, TourFilterState(query = "көлсай"))
        assertTrue(result.any { it.id == "kolsai" })
    }

    @Test
    fun filtersByMinRating() {
        val result = TourFilter.apply(tours, TourFilterState(minRating = 4.9f))
        assertTrue(result.all { it.rating >= 4.9f })
    }
}
