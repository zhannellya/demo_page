package com.example.travelkz.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelkz.data.repository.BookingRepository
import com.example.travelkz.data.repository.NotificationRepository
import com.example.travelkz.data.repository.TourRepository
import com.example.travelkz.domain.model.Booking
import com.example.travelkz.domain.model.PaymentMethod
import com.example.travelkz.domain.model.Tour
import com.example.travelkz.domain.model.User
import com.example.travelkz.domain.usecase.BookingValidation
import com.example.travelkz.utils.BookingDates
import com.example.travelkz.utils.BookingPriceCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class BookingFormState(
    val tour: Tour? = null,
    val startDate: String = "",
    val adults: Int = 1,
    val children: Int = 0,
    val fullName: String = "",
    val phone: String = "",
    val email: String = "",
    val comment: String = "",
    val paymentMethod: PaymentMethod = PaymentMethod.KASPI,
    val loading: Boolean = false,
    val error: String? = null,
    val created: Booking? = null
) {
    val total: Int
        get() {
            val price = tour?.pricePerPerson ?: 0
            val guests = adults + children
            return if (guests < 1 || price <= 0) 0
            else BookingPriceCalculator.total(price, adults, children)
        }
}

class BookingViewModel(
    private val tourId: String,
    private val user: User,
    private val tourRepository: TourRepository,
    private val bookingRepository: BookingRepository,
    private val notificationRepository: NotificationRepository
) : ViewModel() {
    private val _state = MutableStateFlow(BookingFormState())
    val state = _state.asStateFlow()

    init {
        val tour = tourRepository.getTour(tourId)
        _state.update {
            it.copy(
                tour = tour,
                startDate = tour?.availableDates?.let { BookingDates.selectable(it).firstOrNull() }.orEmpty(),
                fullName = user.fullName,
                phone = user.phone,
                email = user.email
            )
        }
    }

    fun update(transform: (BookingFormState) -> BookingFormState) {
        _state.update(transform)
    }

    fun submit(
        emptyField: String,
        guestError: String,
        spotsError: String,
        pastDateError: String,
        bookingError: String
    ) {
        val current = _state.value
        if (current.loading) return
        val tour = current.tour ?: return
        val guests = current.adults + current.children
        val error = when {
            current.startDate.isBlank() -> emptyField
            BookingValidation.isPastDate(current.startDate) -> pastDateError
            BookingValidation.isAfterMaxDate(current.startDate) -> pastDateError
            guests < 1 -> guestError
            guests > tour.availableSpots -> spotsError
            current.fullName.isBlank() || current.phone.isBlank() || current.email.isBlank() -> emptyField
            else -> null
        }
        if (error != null) {
            _state.update { it.copy(error = error) }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(loading = true, error = null) }
            val result = bookingRepository.create(
                tour = tour,
                userId = user.id,
                startDate = current.startDate,
                adults = current.adults,
                children = current.children,
                fullName = current.fullName,
                phone = current.phone,
                email = current.email,
                comment = current.comment,
                paymentMethod = current.paymentMethod
            )
            result.onSuccess { booking ->
                notificationRepository.addBookingNotification(user.id, booking.bookingNumber, tour.name.kk)
                _state.update { it.copy(loading = false, created = booking) }
            }.onFailure {
                _state.update { it.copy(loading = false, error = bookingError) }
            }
        }
    }
}
