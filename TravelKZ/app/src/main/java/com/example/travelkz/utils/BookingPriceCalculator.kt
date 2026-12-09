package com.example.travelkz.utils

object BookingPriceCalculator {
    const val CHILD_RATE = 0.5

    fun childPrice(adultPrice: Int): Int = (adultPrice * CHILD_RATE).toInt()

    fun total(adultPrice: Int, adults: Int, children: Int): Int {
        require(adults >= 0) { "Adults cannot be negative" }
        require(children >= 0) { "Children cannot be negative" }
        val guests = adults + children
        require(guests >= 1) { "At least one guest is required" }
        return adults * adultPrice + children * childPrice(adultPrice)
    }
}
