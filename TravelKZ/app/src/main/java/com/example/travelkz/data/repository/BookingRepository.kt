package com.example.travelkz.data.repository

import com.example.travelkz.data.local.db.BookingDao
import com.example.travelkz.data.local.db.BookingParticipantDao
import com.example.travelkz.data.local.db.BookingParticipantEntity
import com.example.travelkz.data.local.db.toDomain
import com.example.travelkz.data.local.db.toEntity
import com.example.travelkz.data.payment.DemoPaymentService
import com.example.travelkz.domain.model.Booking
import com.example.travelkz.domain.model.BookingParticipant
import com.example.travelkz.domain.model.BookingStatus
import com.example.travelkz.domain.model.PaymentMethod
import com.example.travelkz.domain.model.Tour
import com.example.travelkz.domain.usecase.BookingValidation
import com.example.travelkz.utils.BookingPriceCalculator
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.UUID

class BookingRepository(
    private val bookingDao: BookingDao,
    private val participantDao: BookingParticipantDao,
    private val paymentService: DemoPaymentService
) {
    fun observe(userId: String): Flow<List<Booking>> =
        bookingDao.observe(userId).map { list -> list.map { it.toDomain() } }

    suspend fun get(id: String): Booking? = bookingDao.getById(id)?.toDomain()

    suspend fun hasCompleted(userId: String, tourId: String): Boolean =
        bookingDao.byTourAndStatus(userId, tourId, BookingStatus.COMPLETED.name).isNotEmpty()

    suspend fun create(
        tour: Tour,
        userId: String,
        startDate: String,
        adults: Int,
        children: Int,
        fullName: String,
        phone: String,
        email: String,
        comment: String,
        paymentMethod: PaymentMethod
    ): Result<Booking> {
        val guests = adults + children
        if (guests < 1) return Result.failure(IllegalArgumentException("guests"))
        if (guests > tour.availableSpots) return Result.failure(IllegalArgumentException("spots"))
        if (BookingValidation.isPastDate(startDate)) return Result.failure(IllegalArgumentException("date"))
        val total = BookingPriceCalculator.total(tour.pricePerPerson, adults, children)
        val payment = paymentService.pay(total, paymentMethod)
        if (!payment.success) return Result.failure(IllegalStateException("payment"))
        val booking = Booking(
            id = UUID.randomUUID().toString(),
            bookingNumber = generateNumber(),
            tourId = tour.id,
            userId = userId,
            startDate = startDate,
            adults = adults,
            children = children,
            fullName = fullName,
            phone = phone,
            email = email,
            comment = comment,
            paymentMethod = paymentMethod,
            totalPrice = total,
            status = BookingStatus.CONFIRMED,
            createdAt = System.currentTimeMillis()
        )
        bookingDao.upsert(booking.toEntity())
        val participants = buildList {
            repeat(adults) { index ->
                add(
                    BookingParticipantEntity(
                        id = UUID.randomUUID().toString(),
                        bookingId = booking.id,
                        fullName = if (index == 0) fullName else "$fullName ${index + 1}",
                        isChild = false
                    )
                )
            }
            repeat(children) { index ->
                add(
                    BookingParticipantEntity(
                        id = UUID.randomUUID().toString(),
                        bookingId = booking.id,
                        fullName = "Child ${index + 1}",
                        isChild = true
                    )
                )
            }
        }
        participantDao.insertAll(participants)
        return Result.success(booking)
    }

    suspend fun cancel(id: String) {
        bookingDao.updateStatus(id, BookingStatus.CANCELLED.name)
    }

    suspend fun seedCompletedIfNeeded(userId: String) {
        val existing = bookingDao.byTourAndStatus(userId, "kolsai", BookingStatus.COMPLETED.name)
        if (existing.isNotEmpty()) return
        val booking = Booking(
            id = "seed-completed-kolsai",
            bookingNumber = "TKZ-2025-1001",
            tourId = "kolsai",
            userId = userId,
            startDate = "2025-08-12",
            adults = 2,
            children = 0,
            fullName = "Айгерім Нұрланқызы",
            phone = "+7 701 123 45 67",
            email = "demo@travelkz.kz",
            comment = "",
            paymentMethod = PaymentMethod.KASPI,
            totalPrice = 130_000,
            status = BookingStatus.COMPLETED,
            createdAt = 1_723_500_000_000L
        )
        bookingDao.upsert(booking.toEntity())
    }

    suspend fun participants(bookingId: String): List<BookingParticipant> =
        participantDao.forBooking(bookingId).map { it.toDomain() }

    private fun generateNumber(): String {
        val stamp = SimpleDateFormat("yyyyMMddHHmmss", Locale.US).format(Date())
        return "TKZ-$stamp"
    }
}
