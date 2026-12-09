package com.example.rebuildkz.data.repository

import com.example.rebuildkz.data.dao.AdminLogDao
import com.example.rebuildkz.data.dao.MaterialDao
import com.example.rebuildkz.data.entity.AdminLogEntity
import com.example.rebuildkz.data.local.toEntity
import com.example.rebuildkz.data.local.toModel
import com.example.rebuildkz.domain.model.ListingDraft
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.Material
import com.example.rebuildkz.domain.model.MaterialFilters
import com.example.rebuildkz.domain.model.User
import com.example.rebuildkz.domain.usecase.AuthRules
import com.example.rebuildkz.domain.usecase.ListingRules
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class MaterialRepository(
    private val materialDao: MaterialDao,
    private val adminLogDao: AdminLogDao
) {
    fun observeApproved(): Flow<List<Material>> =
        materialDao.observeByStatus(ListingStatus.APPROVED.name).map { it.map { e -> e.toModel() } }

    fun observeAll(): Flow<List<Material>> = materialDao.observeAll().map { it.map { e -> e.toModel() } }

    fun observePending(): Flow<List<Material>> =
        materialDao.observeByStatus(ListingStatus.PENDING.name).map { it.map { e -> e.toModel() } }

    fun observeBySeller(sellerId: Long): Flow<List<Material>> =
        materialDao.observeBySeller(sellerId).map { it.map { e -> e.toModel() } }

    fun observeById(id: Long): Flow<Material?> = materialDao.observeById(id).map { it?.toModel() }

    fun search(filters: MaterialFilters): Flow<List<Material>> {
        val freeFilter = when (filters.isFree) {
            true -> 1
            false -> 2
            null -> 0
        }
        return materialDao.search(
            query = filters.query.trim(),
            cityId = filters.cityId ?: 0L,
            categoryId = filters.categoryId ?: 0L,
            condition = filters.condition?.name ?: "",
            freeFilter = freeFilter,
            minPrice = filters.minPrice ?: -1.0,
            maxPrice = filters.maxPrice ?: -1.0
        ).map { it.map { e -> e.toModel() } }
    }

    suspend fun get(id: Long): Material? = materialDao.getById(id)?.toModel()

    suspend fun create(user: User, draft: ListingDraft): Result<Long> {
        if (!AuthRules.canPost(user)) {
            return Result.failure(IllegalStateException(AuthRules.ERR_BLOCKED_POST))
        }
        val validation = ListingRules.validateDraft(draft)
        if (!validation.isValid) {
            return Result.failure(IllegalArgumentException(validation.firstError))
        }
        val now = System.currentTimeMillis()
        val material = Material(
            sellerId = user.id,
            title = draft.title.trim(),
            description = draft.description.trim(),
            categoryId = draft.categoryId!!,
            quantity = validation.quantity,
            unit = draft.unit.trim(),
            condition = draft.condition,
            price = ListingRules.effectivePrice(draft.isFree, validation.price),
            isFree = draft.isFree,
            cityId = draft.cityId!!,
            address = draft.address.trim(),
            phone = draft.phone.trim(),
            photos = draft.photos,
            status = ListingRules.initialStatus(),
            createdAt = now,
            updatedAt = now
        )
        return Result.success(materialDao.insert(material.toEntity()))
    }

    suspend fun updateOwn(user: User, existing: Material, draft: ListingDraft): Result<Unit> {
        if (!ListingRules.canEdit(existing, user.id)) {
            return Result.failure(IllegalStateException(ListingRules.ERR_OWNER))
        }
        if (!AuthRules.canPost(user)) {
            return Result.failure(IllegalStateException(AuthRules.ERR_BLOCKED_POST))
        }
        val validation = ListingRules.validateDraft(draft)
        if (!validation.isValid) {
            return Result.failure(IllegalArgumentException(validation.firstError))
        }
        val updated = existing.copy(
            title = draft.title.trim(),
            description = draft.description.trim(),
            categoryId = draft.categoryId!!,
            quantity = validation.quantity,
            unit = draft.unit.trim(),
            condition = draft.condition,
            price = ListingRules.effectivePrice(draft.isFree, validation.price),
            isFree = draft.isFree,
            cityId = draft.cityId!!,
            address = draft.address.trim(),
            phone = draft.phone.trim(),
            photos = draft.photos,
            status = ListingRules.resubmitStatus(existing.status),
            rejectionReason = if (existing.status == ListingStatus.REJECTED) null else existing.rejectionReason,
            updatedAt = System.currentTimeMillis()
        )
        materialDao.update(updated.toEntity())
        return Result.success(Unit)
    }

    suspend fun deleteOwn(user: User, materialId: Long): Result<Unit> {
        val existing = materialDao.getById(materialId)?.toModel()
            ?: return Result.failure(IllegalArgumentException("Хабарлама табылмады"))
        if (!ListingRules.canEdit(existing, user.id)) {
            return Result.failure(IllegalStateException(ListingRules.ERR_OWNER))
        }
        materialDao.deleteById(materialId)
        return Result.success(Unit)
    }

    suspend fun setStatus(user: User, materialId: Long, status: ListingStatus): Result<Unit> {
        val existing = materialDao.getById(materialId)?.toModel()
            ?: return Result.failure(IllegalArgumentException("Хабарлама табылмады"))
        if (!ListingRules.canEdit(existing, user.id)) {
            return Result.failure(IllegalStateException(ListingRules.ERR_OWNER))
        }
        materialDao.update(existing.copy(status = status, updatedAt = System.currentTimeMillis()).toEntity())
        return Result.success(Unit)
    }

    suspend fun adminApprove(adminId: Long, materialId: Long) {
        val existing = materialDao.getById(materialId) ?: return
        materialDao.update(
            existing.copy(
                status = ListingStatus.APPROVED.name,
                rejectionReason = null,
                updatedAt = System.currentTimeMillis()
            )
        )
        adminLogDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = "APPROVE",
                details = "Хабарлама #$materialId мақұлданды",
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun adminReject(adminId: Long, materialId: Long, reason: String) {
        val existing = materialDao.getById(materialId) ?: return
        materialDao.update(
            existing.copy(
                status = ListingStatus.REJECTED.name,
                rejectionReason = reason.trim().ifBlank { "Себеп көрсетілмеді" },
                updatedAt = System.currentTimeMillis()
            )
        )
        adminLogDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = "REJECT",
                details = "Хабарлама #$materialId қабылданбады: $reason",
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun adminDelete(adminId: Long, materialId: Long) {
        materialDao.deleteById(materialId)
        adminLogDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = "DELETE_LISTING",
                details = "Хабарлама #$materialId жойылды",
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun statsCounts(): Triple<Int, Int, Int> {
        val all = materialDao.count()
        val pending = materialDao.countByStatus(ListingStatus.PENDING.name)
        val free = materialDao.countFree()
        return Triple(all, pending, free)
    }
}
