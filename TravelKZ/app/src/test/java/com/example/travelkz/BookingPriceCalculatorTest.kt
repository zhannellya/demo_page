package com.example.travelkz

import com.example.travelkz.utils.BookingPriceCalculator
import org.junit.Assert.assertEquals
import org.junit.Test

class BookingPriceCalculatorTest {
    @Test
    fun childPriceIsHalfOfAdult() {
        assertEquals(32500, BookingPriceCalculator.childPrice(65_000))
        assertEquals(12500, BookingPriceCalculator.childPrice(25_000))
    }

    @Test
    fun totalForAdultsOnly() {
        assertEquals(130_000, BookingPriceCalculator.total(65_000, adults = 2, children = 0))
    }

    @Test
    fun totalMixesAdultsAndChildren() {
        assertEquals(97_500, BookingPriceCalculator.total(65_000, adults = 1, children = 1))
    }

    @Test(expected = IllegalArgumentException::class)
    fun rejectsZeroGuests() {
        BookingPriceCalculator.total(65_000, adults = 0, children = 0)
    }
}
