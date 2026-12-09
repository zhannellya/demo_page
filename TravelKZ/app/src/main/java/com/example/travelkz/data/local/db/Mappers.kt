package com.example.travelkz.data.local.db

import com.example.travelkz.domain.model.Booking
import com.example.travelkz.domain.model.BookingParticipant
import com.example.travelkz.domain.model.BookingStatus
import com.example.travelkz.domain.model.Chat
import com.example.travelkz.domain.model.Favorite
import com.example.travelkz.domain.model.LocalizedText
import com.example.travelkz.domain.model.Message
import com.example.travelkz.domain.model.MessageSender
import com.example.travelkz.domain.model.Notification
import com.example.travelkz.domain.model.PaymentMethod
import com.example.travelkz.domain.model.Review
import com.example.travelkz.domain.model.User

fun UserEntity.toDomain() = User(id, fullName, email, phone, avatarUri, birthDate, city, createdAt, isDemo, isAdmin)

fun FavoriteEntity.toDomain() = Favorite(userId, tourId, createdAt)

fun BookingEntity.toDomain() = Booking(
    id = id,
    bookingNumber = bookingNumber,
    tourId = tourId,
    userId = userId,
    startDate = startDate,
    adults = adults,
    children = children,
    fullName = fullName,
    phone = phone,
    email = email,
    comment = comment,
    paymentMethod = PaymentMethod.valueOf(paymentMethod),
    totalPrice = totalPrice,
    status = BookingStatus.valueOf(status),
    createdAt = createdAt
)

fun Booking.toEntity() = BookingEntity(
    id, bookingNumber, tourId, userId, startDate, adults, children,
    fullName, phone, email, comment, paymentMethod.name, totalPrice, status.name, createdAt
)

fun BookingParticipantEntity.toDomain() = BookingParticipant(id, bookingId, fullName, isChild)

fun ChatEntity.toDomain() = Chat(
    id, userId, organizerId, organizerName, organizerAvatar, tourId,
    lastMessage, lastMessageAt, unreadCount, managerOnline
)

fun Chat.toEntity() = ChatEntity(
    id, userId, organizerId, organizerName, organizerAvatar, tourId,
    lastMessage, lastMessageAt, unreadCount, managerOnline
)

fun MessageEntity.toDomain() = Message(
    id, chatId, MessageSender.valueOf(sender), text, imageUri, tourId, createdAt, isRead
)

fun Message.toEntity() = MessageEntity(
    id, chatId, sender.name, text, imageUri, tourId, createdAt, isRead
)

fun ReviewEntity.toDomain() = Review(
    id, tourId, userId, userName, userAvatar, rating,
    LocalizedText(textKk, textRu, textEn), createdAt, photoUri
)

fun Review.toEntity() = ReviewEntity(
    id, tourId, userId, userName, userAvatar, rating,
    text.kk, text.ru, text.en, createdAt, photoUri
)

fun NotificationEntity.toDomain() = Notification(
    id, userId,
    LocalizedText(titleKk, titleRu, titleEn),
    LocalizedText(bodyKk, bodyRu, bodyEn),
    createdAt, isRead, relatedTourId, relatedBookingId
)
