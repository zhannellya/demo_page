package com.example.travelkz.data.repository

import com.example.travelkz.data.demo.DemoChatReplies
import com.example.travelkz.data.local.db.ChatDao
import com.example.travelkz.data.local.db.MessageDao
import com.example.travelkz.data.local.db.toDomain
import com.example.travelkz.data.local.db.toEntity
import com.example.travelkz.domain.model.Chat
import com.example.travelkz.domain.model.Message
import com.example.travelkz.domain.model.MessageSender
import com.example.travelkz.domain.model.Organizer
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.UUID

class ChatRepository(
    private val chatDao: ChatDao,
    private val messageDao: MessageDao
) {
    fun observeChats(userId: String): Flow<List<Chat>> =
        chatDao.observe(userId).map { list -> list.map { it.toDomain() } }

    fun observeAllChats(): Flow<List<Chat>> =
        chatDao.observeAll().map { list -> list.map { it.toDomain() } }

    fun observeMessages(chatId: String): Flow<List<Message>> =
        messageDao.observe(chatId).map { list -> list.map { it.toDomain() } }

    suspend fun getChat(chatId: String): Chat? = chatDao.getById(chatId)?.toDomain()

    suspend fun openChat(userId: String, organizer: Organizer, tourId: String?): Chat {
        val existing = chatDao.byOrganizer(userId, organizer.id)
        if (existing != null) {
            val updated = existing.copy(tourId = tourId ?: existing.tourId)
            chatDao.upsert(updated)
            return updated.toDomain()
        }
        val chat = Chat(
            id = UUID.randomUUID().toString(),
            userId = userId,
            organizerId = organizer.id,
            organizerName = organizer.name,
            organizerAvatar = organizer.avatarUrl,
            tourId = tourId,
            lastMessage = "",
            lastMessageAt = System.currentTimeMillis(),
            unreadCount = 0,
            managerOnline = true
        )
        chatDao.upsert(chat.toEntity())
        return chat
    }

    suspend fun sendUserMessage(chatId: String, text: String, imageUri: String = "", tourId: String? = null) {
        val chat = chatDao.getById(chatId) ?: return
        val message = Message(
            id = UUID.randomUUID().toString(),
            chatId = chatId,
            sender = MessageSender.USER,
            text = text,
            imageUri = imageUri,
            tourId = tourId,
            createdAt = System.currentTimeMillis(),
            isRead = true
        )
        messageDao.insert(message.toEntity())
        chatDao.upsert(
            chat.copy(
                lastMessage = text.ifBlank { "📷" },
                lastMessageAt = message.createdAt,
                unreadCount = 0
            )
        )
        delay(900)
        val count = messageDao.count(chatId)
        val replyText = DemoChatReplies.replyFor((count - 1).coerceAtLeast(0) / 2)
        val reply = Message(
            id = UUID.randomUUID().toString(),
            chatId = chatId,
            sender = MessageSender.MANAGER,
            text = replyText,
            createdAt = System.currentTimeMillis(),
            isRead = false
        )
        messageDao.insert(reply.toEntity())
        chatDao.upsert(
            chat.copy(
                lastMessage = replyText,
                lastMessageAt = reply.createdAt,
                unreadCount = chat.unreadCount + 1,
                managerOnline = true
            )
        )
    }

    suspend fun sendManagerMessage(chatId: String, text: String, imageUri: String = "") {
        val chat = chatDao.getById(chatId) ?: return
        val message = Message(
            id = UUID.randomUUID().toString(),
            chatId = chatId,
            sender = MessageSender.MANAGER,
            text = text,
            imageUri = imageUri,
            createdAt = System.currentTimeMillis(),
            isRead = false
        )
        messageDao.insert(message.toEntity())
        chatDao.upsert(
            chat.copy(
                lastMessage = text.ifBlank { "📷" },
                lastMessageAt = message.createdAt,
                unreadCount = chat.unreadCount + 1,
                managerOnline = true
            )
        )
    }

    suspend fun markRead(chatId: String) {
        chatDao.markRead(chatId)
    }
}
