package com.example.rebuildkz.data.repository

import com.example.rebuildkz.data.dao.AdminLogDao
import com.example.rebuildkz.data.dao.ComplaintDao
import com.example.rebuildkz.data.entity.AdminLogEntity
import com.example.rebuildkz.data.entity.ComplaintEntity
import com.example.rebuildkz.data.local.toModel
import com.example.rebuildkz.domain.model.Complaint
import com.example.rebuildkz.domain.model.ComplaintStatus
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ComplaintRepository(
    private val complaintDao: ComplaintDao,
    private val adminLogDao: AdminLogDao
) {
    fun observeAll(): Flow<List<Complaint>> =
        complaintDao.observeAll().map { it.map { e -> e.toModel() } }

    suspend fun countOpen(): Int = complaintDao.countOpen()

    suspend fun report(reporterId: Long, materialId: Long, reason: String): Result<Long> {
        if (reason.isBlank()) {
            return Result.failure(IllegalArgumentException("Шағым себебі бос болмауы керек"))
        }
        val id = complaintDao.insert(
            ComplaintEntity(
                reporterId = reporterId,
                materialId = materialId,
                reason = reason.trim(),
                status = ComplaintStatus.OPEN.name,
                createdAt = System.currentTimeMillis()
            )
        )
        return Result.success(id)
    }

    suspend fun close(adminId: Long, complaintId: Long) {
        complaintDao.setStatus(complaintId, ComplaintStatus.CLOSED.name)
        adminLogDao.insert(
            AdminLogEntity(
                adminId = adminId,
                action = "CLOSE_COMPLAINT",
                details = "Шағым #$complaintId жабылды",
                createdAt = System.currentTimeMillis()
            )
        )
    }
}
