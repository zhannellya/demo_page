package com.example.rebuildkz.domain.usecase

import com.example.rebuildkz.domain.model.ListingDraft
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.Material
import com.example.rebuildkz.util.Validators

data class ListingValidationResult(
    val isValid: Boolean,
    val errors: List<String>,
    val price: Double = 0.0,
    val quantity: Double = 0.0
) {
    val firstError: String? get() = errors.firstOrNull()
}

object ListingRules {
    const val ERR_TITLE = "Тақырып бос болмауы керек"
    const val ERR_DESCRIPTION = "Сипаттама бос болмауы керек"
    const val ERR_CATEGORY = "Санат таңдаңыз"
    const val ERR_QUANTITY_EMPTY = "Саны бос болмауы керек"
    const val ERR_QUANTITY_NEGATIVE = "Саны теріс болмауы керек"
    const val ERR_UNIT = "Өлшем бірлігі бос болмауы керек"
    const val ERR_PRICE_EMPTY = "Баға бос болмауы керек"
    const val ERR_PRICE_NEGATIVE = "Баға теріс болмауы керек"
    const val ERR_CITY = "Қаланы таңдаңыз"
    const val ERR_ADDRESS = "Мекенжай бос болмауы керек"
    const val ERR_PHONE = "Телефон бос болмауы керек"
    const val ERR_PHOTOS = "Кемінде бір фото қосыңыз"
    const val ERR_OWNER = "Тек өз хабарламаңызды өңдеуге болады"

    fun validateDraft(draft: ListingDraft): ListingValidationResult {
        val errors = mutableListOf<String>()
        if (Validators.isBlank(draft.title)) errors += ERR_TITLE
        if (Validators.isBlank(draft.description)) errors += ERR_DESCRIPTION
        if (draft.categoryId == null || draft.categoryId <= 0) errors += ERR_CATEGORY
        if (Validators.isBlank(draft.unit)) errors += ERR_UNIT
        if (Validators.isBlank(draft.address)) errors += ERR_ADDRESS
        if (Validators.isBlank(draft.phone)) errors += ERR_PHONE
        if (Validators.isBlank(draft.cityId?.toString()) || draft.cityId == null || draft.cityId <= 0) {
            errors += ERR_CITY
        }
        if (draft.photos.isEmpty()) errors += ERR_PHOTOS

        val quantity = if (Validators.isBlank(draft.quantity)) {
            errors += ERR_QUANTITY_EMPTY
            0.0
        } else {
            val parsed = Validators.parseNonNegative(draft.quantity)
            if (parsed == null) {
                errors += ERR_QUANTITY_NEGATIVE
                0.0
            } else parsed
        }

        val price = if (draft.isFree) {
            0.0
        } else if (Validators.isBlank(draft.price)) {
            errors += ERR_PRICE_EMPTY
            0.0
        } else {
            val parsed = Validators.parseNonNegative(draft.price)
            if (parsed == null) {
                errors += ERR_PRICE_NEGATIVE
                0.0
            } else parsed
        }

        return ListingValidationResult(errors.isEmpty(), errors, price, quantity)
    }

    fun effectivePrice(isFree: Boolean, price: Double): Double = if (isFree) 0.0 else price

    fun initialStatus(): ListingStatus = ListingStatus.PENDING

    fun afterAdminDecision(approve: Boolean): ListingStatus =
        if (approve) ListingStatus.APPROVED else ListingStatus.REJECTED

    fun isVisibleOnHome(status: ListingStatus): Boolean = status == ListingStatus.APPROVED

    fun resubmitStatus(current: ListingStatus): ListingStatus =
        if (current == ListingStatus.REJECTED) ListingStatus.PENDING else current

    fun canEdit(material: Material, userId: Long): Boolean = material.sellerId == userId

    fun matchesFilters(material: Material, filters: com.example.rebuildkz.domain.model.MaterialFilters): Boolean {
        if (material.status != ListingStatus.APPROVED) return false
        if (filters.query.isNotBlank()) {
            val q = filters.query.trim().lowercase()
            if (!material.title.lowercase().contains(q) &&
                !material.description.lowercase().contains(q)
            ) return false
        }
        if (filters.cityId != null && material.cityId != filters.cityId) return false
        if (filters.categoryId != null && material.categoryId != filters.categoryId) return false
        if (filters.condition != null && material.condition != filters.condition) return false
        if (filters.isFree != null && material.isFree != filters.isFree) return false
        if (filters.minPrice != null && material.price < filters.minPrice) return false
        if (filters.maxPrice != null && material.price > filters.maxPrice) return false
        return true
    }
}
