package com.example.travelkz.domain.repository

import com.example.travelkz.domain.model.Booking
import com.example.travelkz.domain.model.Chat
import com.example.travelkz.domain.model.Favorite
import com.example.travelkz.domain.model.Message
import com.example.travelkz.domain.model.Review
import com.example.travelkz.domain.model.Tour
import com.example.travelkz.domain.model.User
import kotlinx.coroutines.flow.Flow

interface TourRepositoryApi {
    fun observeTours(): Flow<List<Tour>>
    fun getTour(id: String): Tour?
}

interface AuthRepositoryApi {
    suspend fun login(email: String, password: String): Result<User>
    suspend fun register(fullName: String, phone: String, email: String, password: String): Result<User>
    suspend fun logout()
}

interface FavoriteRepositoryApi {
    fun observe(userId: String): Flow<List<Favorite>>
    suspend fun toggle(userId: String, tourId: String): Boolean
}

interface BookingRepositoryApi {
    fun observe(userId: String): Flow<List<Booking>>
    suspend fun get(id: String): Booking?
}

interface ChatRepositoryApi {
    fun observeChats(userId: String): Flow<List<Chat>>
    fun observeMessages(chatId: String): Flow<List<Message>>
}

interface ReviewRepositoryApi {
    fun observeForTour(tourId: String): Flow<List<Review>>
}
