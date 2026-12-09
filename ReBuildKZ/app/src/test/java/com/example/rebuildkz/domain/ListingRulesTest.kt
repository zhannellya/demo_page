package com.example.rebuildkz.domain

import com.example.rebuildkz.domain.model.ListingCondition
import com.example.rebuildkz.domain.model.ListingDraft
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.Material
import com.example.rebuildkz.domain.model.MaterialFilters
import com.example.rebuildkz.domain.usecase.ListingRules
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ListingRulesTest {
    private fun validDraft() = ListingDraft(
        title = "Кірпіш",
        description = "Қалған кірпіш",
        categoryId = 1,
        quantity = "10",
        unit = "дана",
        condition = ListingCondition.USED,
        price = "1000",
        isFree = false,
        cityId = 1,
        address = "Абай 1",
        phone = "+7701",
        photos = listOf("brick")
    )

    @Test
    fun rejectsEmptyFields() {
        val result = ListingRules.validateDraft(ListingDraft())
        assertFalse(result.isValid)
        assertTrue(result.errors.contains(ListingRules.ERR_TITLE))
        assertTrue(result.errors.contains(ListingRules.ERR_DESCRIPTION))
        assertTrue(result.errors.contains(ListingRules.ERR_CATEGORY))
        assertTrue(result.errors.contains(ListingRules.ERR_PHOTOS))
    }

    @Test
    fun rejectsNegativePriceAndQuantity() {
        val result = ListingRules.validateDraft(
            validDraft().copy(price = "-5", quantity = "-1")
        )
        assertFalse(result.isValid)
        assertTrue(result.errors.contains(ListingRules.ERR_PRICE_NEGATIVE))
        assertTrue(result.errors.contains(ListingRules.ERR_QUANTITY_NEGATIVE))
    }

    @Test
    fun freeListingForcesZeroPrice() {
        val result = ListingRules.validateDraft(validDraft().copy(isFree = true, price = "999"))
        assertTrue(result.isValid)
        assertEquals(0.0, ListingRules.effectivePrice(true, result.price), 0.0)
        assertEquals(0.0, ListingRules.effectivePrice(true, 50.0), 0.0)
    }

    @Test
    fun newListingStartsPendingThenApprovedOrRejected() {
        assertEquals(ListingStatus.PENDING, ListingRules.initialStatus())
        assertEquals(ListingStatus.APPROVED, ListingRules.afterAdminDecision(true))
        assertEquals(ListingStatus.REJECTED, ListingRules.afterAdminDecision(false))
        assertTrue(ListingRules.isVisibleOnHome(ListingStatus.APPROVED))
        assertFalse(ListingRules.isVisibleOnHome(ListingStatus.PENDING))
        assertFalse(ListingRules.isVisibleOnHome(ListingStatus.REJECTED))
    }

    @Test
    fun rejectedListingResubmitsAsPending() {
        assertEquals(ListingStatus.PENDING, ListingRules.resubmitStatus(ListingStatus.REJECTED))
        assertEquals(ListingStatus.APPROVED, ListingRules.resubmitStatus(ListingStatus.APPROVED))
    }

    @Test
    fun filtersMatchApprovedSaleAndFree() {
        val approved = Material(
            id = 1,
            sellerId = 2,
            title = "Плитка",
            description = "Ақ плитка",
            categoryId = 2,
            quantity = 5.0,
            unit = "м²",
            condition = ListingCondition.GOOD,
            price = 0.0,
            isFree = true,
            cityId = 3,
            address = "X",
            phone = "1",
            photos = listOf("tile"),
            status = ListingStatus.APPROVED
        )
        assertTrue(ListingRules.matchesFilters(approved, MaterialFilters(isFree = true, cityId = 3)))
        assertFalse(ListingRules.matchesFilters(approved, MaterialFilters(isFree = false)))
        assertFalse(ListingRules.matchesFilters(approved.copy(status = ListingStatus.PENDING), MaterialFilters()))
        assertFalse(ListingRules.canEdit(approved, userId = 99))
        assertTrue(ListingRules.canEdit(approved, userId = 2))
    }
}
