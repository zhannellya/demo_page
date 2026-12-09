package com.example.travelkz.ui.screens.admin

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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.ui.components.EmptyState
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.Formatters

@Composable
fun AdminChatListScreen(onChat: (String) -> Unit, onBack: (() -> Unit)? = null) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    val chats by container.chatRepository.observeAllChats().collectAsStateWithLifecycle(emptyList())
    Column(Modifier.fillMaxSize()) {
        TravelKZTopBar(strings.allConversations, onBack)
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
                            AsyncImage(
                                chat.organizerAvatar,
                                contentDescription = null,
                                modifier = Modifier.size(48.dp).clip(CircleShape),
                                contentScale = ContentScale.Crop
                            )
                            Column(Modifier.weight(1f).padding(horizontal = 12.dp)) {
                                Text(chat.organizerName, style = MaterialTheme.typography.titleMedium)
                                Text(chat.userId.take(12), color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(chat.lastMessage, maxLines = 1, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            if (chat.lastMessageAt > 0) {
                                Text(Formatters.time(chat.lastMessageAt), style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
