package com.example.travelkz.di

import android.content.Context
import androidx.compose.runtime.staticCompositionLocalOf
import com.example.travelkz.data.local.PreferencesDataStore
import com.example.travelkz.data.local.db.TravelKZDatabase
import com.example.travelkz.data.payment.DemoPaymentService
import com.example.travelkz.data.remote.FirebaseProvider
import com.example.travelkz.data.repository.AuthRepository
import com.example.travelkz.data.repository.BookingRepository
import com.example.travelkz.data.repository.ChatRepository
import com.example.travelkz.data.repository.FavoriteRepository
import com.example.travelkz.data.repository.NotificationRepository
import com.example.travelkz.data.repository.ReviewRepository
import com.example.travelkz.data.repository.RoomFavoriteDataSource
import com.example.travelkz.data.repository.TourRepository

class AppContainer(context: Context) {
    private val appContext = context.applicationContext
    val database = TravelKZDatabase.create(appContext)
    val prefs = PreferencesDataStore(appContext)
    val firebaseProvider = FirebaseProvider(appContext)
    val paymentService = DemoPaymentService()
    val tourRepository = TourRepository(database.customTourDao())
    val authRepository = AuthRepository(database.userDao(), prefs, firebaseProvider)
    val favoriteRepository = FavoriteRepository(RoomFavoriteDataSource(database.favoriteDao()))
    val bookingRepository = BookingRepository(
        database.bookingDao(),
        database.participantDao(),
        paymentService
    )
    val chatRepository = ChatRepository(database.chatDao(), database.messageDao())
    val reviewRepository = ReviewRepository(database.reviewDao())
    val notificationRepository = NotificationRepository(database.notificationDao())
}

val LocalAppContainer = staticCompositionLocalOf<AppContainer> {
    error("AppContainer is not provided")
}
