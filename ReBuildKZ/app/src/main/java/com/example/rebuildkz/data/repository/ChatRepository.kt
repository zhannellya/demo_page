package com.example.rebuildkz.data.repository

import com.example.rebuildkz.data.dao.ChatDao
import com.example.rebuildkz.data.dao.MaterialDao
import com.example.rebuildkz.data.dao.MessageDao
import com.example.rebuildkz.data.dao.UserDao
import com.example.rebuildkz.data.entity.ChatEntity
import com.example.rebuildkz.data.entity.MessageEntity
import com.example.rebuildkz.data.local.toModel
import com.example.rebuildkz.domain.model.Chat
import com.example.rebuildkz.domain.model.ChatPreview
import com.example.rebuildkz.domain.model.Message
import com.example.rebuildkz.domain.model.User
import com.example.rebuildkz.domain.usecase.AuthRules
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map

class ChatRepository(
    private val chatDao: ChatDao,
    private val messageDao: MessageDao,
    private val userDao: UserDao,
    private val materialDao: MaterialDao
) {
    fun observePreviews(userId: Long): Flow<List<ChatPreview>> =
        combine(
            chatDao.observeForUser(userId),
            materialDao.observeAll(),
            userDao.observeAll()
        ) { chats, materials, users ->
            val materialMap = materials.associateBy { it.id }
            val userMap = users.associateBy { it.id }
            chats.map { chat ->
                val otherId = if (chat.buyerId == userId) chat.sellerId else chat.buyerId
                ChatPreview(
                    chat = chat.toModel(),
                    materialTitle = materialMap[chat.materialId]?.title ?: "Хабарлама",
                    otherUserName = userMap[otherId]?.name ?: "Пайдаланушы"
                )
            }
        }

    fun observeChat(id: Long): Flow<Chat?> = chatDao.observeById(id).map { it?.toModel() }

    fun observeMessages(chatId: Long): Flow<List<Message>> =
        messageDao.observeByChat(chatId).map { it.map { e -> e.toModel() } }

    suspend fun openOrCreate(buyer: User, materialId: Long): Result<Long> {
        if (!AuthRules.canChat(buyer)) {
            return Result.failure(IllegalStateException(AuthRules.ERR_BLOCKED_CHAT))
        }
        val material = materialDao.getById(materialId)
            ?: return Result.failure(IllegalArgumentException("Хабарлама табылмады"))
        if (material.sellerId == buyer.id) {
            return Result.failure(IllegalArgumentException("Өз хабарламаңызға жаза алмайсыз"))
        }
        val existing = chatDao.find(materialId, buyer.id)
        if (existing != null) return Result.success(existing.id)
        val id = chatDao.insert(
            ChatEntity(
                materialId = materialId,
                buyerId = buyer.id,
                sellerId = material.sellerId,
                lastMessage = "",
                updatedAt = System.currentTimeMillis()
            )
        )
        return Result.success(id)
    }

    suspend fun send(user: User, chatId: Long, text: String): Result<Unit> {
        if (!AuthRules.canChat(user)) {
            return Result.failure(IllegalStateException(AuthRules.ERR_BLOCKED_CHAT))
        }
        if (text.isBlank()) {
            return Result.failure(IllegalArgumentException("Хабарлама бос болмауы керек"))
        }
        val entity = chatDao.getById(chatId)
            ?: return Result.failure(IllegalArgumentException("Чат табылмады"))
        val now = System.currentTimeMillis()
        messageDao.insert(
            MessageEntity(chatId = chatId, senderId = user.id, text = text.trim(), createdAt = now)
        )
        chatDao.update(entity.copy(lastMessage = text.trim(), updatedAt = now))
        maybeAutoReply(user.id, entity, text.trim())
        return Result.success(Unit)
    }

    private suspend fun maybeAutoReply(senderId: Long, chat: ChatEntity, lastText: String) {
        val otherId = if (senderId == chat.buyerId) chat.sellerId else chat.buyerId
        val other = userDao.getById(otherId) ?: return
        if (other.isBlocked) return
        delay(650)
        val reply = demoReply(lastText)
        val now = System.currentTimeMillis()
        messageDao.insert(
            MessageEntity(chatId = chat.id, senderId = otherId, text = reply, createdAt = now)
        )
        chatDao.update(chat.copy(lastMessage = reply, updatedAt = now))
    }

    private fun demoReply(text: String): String {
        val t = text.lowercase()
        return when {
            "баға" in t || "цена" in t -> "Баға келісімді, хабарламадағы сома дұрыс."
            "қашан" in t || "кел" in t -> "Бүгін кешкісін немесе ертең түстен кейін болады."
            "тегін" in t -> "Иә, тегін. Өзіңіз алып кетесіз."
            "мекен" in t || "қайда" in t -> "Мекенжай хабарламада көрсетілген, жаза беріңіз."
            else -> "Қабылданды. Жақында жауап беремін, рахмет!"
        }
    }
}
