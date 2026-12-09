package com.example.rebuildkz.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rebuildkz.data.repository.AuthRepository
import com.example.rebuildkz.data.repository.ChatRepository
import com.example.rebuildkz.domain.model.Chat
import com.example.rebuildkz.domain.model.ChatPreview
import com.example.rebuildkz.domain.model.Message
import com.example.rebuildkz.domain.model.User
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class ChatViewModel(
    authRepository: AuthRepository,
    private val chatRepository: ChatRepository
) : ViewModel() {
    val user: StateFlow<User?> = authRepository.currentUser.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), null
    )
    val previews: StateFlow<List<ChatPreview>> = user.flatMapLatest { u ->
        if (u == null) flowOf(emptyList()) else chatRepository.observePreviews(u.id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val chatId = MutableStateFlow(0L)
    val chat: StateFlow<Chat?> = chatId.flatMapLatest { id ->
        if (id == 0L) flowOf(null) else chatRepository.observeChat(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
    val messages: StateFlow<List<Message>> = chatId.flatMapLatest { id ->
        if (id == 0L) flowOf(emptyList()) else chatRepository.observeMessages(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    fun open(id: Long) {
        chatId.value = id
    }

    fun send(text: String) {
        val u = user.value ?: return
        val id = chatId.value
        if (id == 0L) return
        viewModelScope.launch {
            val result = chatRepository.send(u, id, text)
            _error.value = result.exceptionOrNull()?.message
        }
    }

    fun consumeError() {
        _error.value = null
    }
}
