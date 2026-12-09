package com.example.travelkz.ui.screens.chat

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Image
import androidx.compose.material.icons.outlined.Send
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.travelkz.data.demo.Organizers
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.ui.components.EmptyState
import com.example.travelkz.ui.components.MessageBubble
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.Formatters
import kotlinx.coroutines.launch

@Composable
fun ChatListScreen(userId: String, onChat: (String) -> Unit, onSupport: () -> Unit) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    val chats by container.chatRepository.observeChats(userId).collectAsStateWithLifecycle(emptyList())
    val scope = rememberCoroutineScope()
    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(strings.chat) {
            IconButton(onClick = {
                scope.launch {
                    val chat = container.chatRepository.openChat(userId, Organizers.nomad, null)
                    onSupport()
                    onChat(chat.id)
                }
            }) { Text(strings.support, color = MaterialTheme.colorScheme.primary) }
        }
        if (chats.isEmpty()) {
            EmptyState(strings.emptyChats, strings.noMessages)
        } else {
            LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(chats, key = { it.id }) { chat ->
                    Surface(
                        onClick = { onChat(chat.id) },
                        shape = RoundedCornerShape(18.dp),
                        tonalElevation = 1.dp,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                            AsyncImage(chat.organizerAvatar, contentDescription = null, modifier = Modifier.size(48.dp).clip(CircleShape), contentScale = ContentScale.Crop)
                            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                                Text(chat.organizerName, style = MaterialTheme.typography.titleMedium)
                                Text(chat.lastMessage, maxLines = 1, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                if (chat.lastMessageAt > 0) Text(Formatters.time(chat.lastMessageAt), style = MaterialTheme.typography.labelSmall)
                                if (chat.unreadCount > 0) Text("${chat.unreadCount}")
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ChatScreen(chatId: String, onBack: () -> Unit, isManager: Boolean = false) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    val messages by container.chatRepository.observeMessages(chatId).collectAsStateWithLifecycle(emptyList())
    var chatName by remember { mutableStateOf("") }
    var tourId by remember { mutableStateOf<String?>(null) }
    var text by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val scope = rememberCoroutineScope()
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            scope.launch {
                if (isManager) container.chatRepository.sendManagerMessage(chatId, "", it.toString())
                else container.chatRepository.sendUserMessage(chatId, "", it.toString(), tourId)
            }
        }
    }
    LaunchedEffect(chatId) {
        val chat = container.chatRepository.getChat(chatId)
        chatName = chat?.organizerName.orEmpty()
        tourId = chat?.tourId
        container.chatRepository.markRead(chatId)
    }
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) listState.animateScrollToItem(messages.lastIndex)
    }
    val tour = tourId?.let { container.tourRepository.getTour(it) }
    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(chatName.ifBlank { strings.chat }, onBack) {
            Text(strings.managerOnline, color = MaterialTheme.colorScheme.primary, modifier = Modifier.padding(end = 12.dp))
        }
        LazyColumn(state = listState, modifier = Modifier.weight(1f), contentPadding = PaddingValues(vertical = 8.dp)) {
            items(messages, key = { it.id }) { message ->
                MessageBubble(message, if (message.tourId != null) tour else null)
            }
        }
        Row(Modifier.fillMaxWidth().padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { picker.launch("image/*") }) { Icon(Icons.Outlined.Image, contentDescription = strings.sendPhoto) }
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text(strings.messageHint) },
                shape = RoundedCornerShape(20.dp)
            )
            IconButton(onClick = {
                val body = text.trim()
                if (body.isNotEmpty()) {
                    text = ""
                    scope.launch {
                        if (isManager) container.chatRepository.sendManagerMessage(chatId, body)
                        else container.chatRepository.sendUserMessage(chatId, body, tourId = tourId)
                    }
                }
            }) { Icon(Icons.Outlined.Send, contentDescription = strings.send) }
        }
    }
}
