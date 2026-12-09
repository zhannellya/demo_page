package com.example.rebuildkz.ui.chat

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rebuildkz.ui.theme.PaleGreen

@Composable
fun ChatListScreen(viewModel: ChatViewModel, onOpen: (Long) -> Unit) {
    val previews by viewModel.previews.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize()) {
        Text("Чаттар", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(16.dp))
        if (previews.isEmpty()) {
            Text("Әзірге хат жоқ", modifier = Modifier.padding(16.dp))
        }
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(previews, key = { it.chat.id }) { preview ->
                Card(Modifier.fillMaxWidth().clickable { onOpen(preview.chat.id) }) {
                    Column(Modifier.padding(12.dp)) {
                        Text(preview.otherUserName, style = MaterialTheme.typography.titleMedium)
                        Text(preview.materialTitle, style = MaterialTheme.typography.bodyMedium)
                        Text(preview.chat.lastMessage.ifBlank { "Жаңа чат" }, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
fun ChatThreadScreen(chatId: Long, viewModel: ChatViewModel) {
    LaunchedEffect(chatId) { viewModel.open(chatId) }
    val messages by viewModel.messages.collectAsStateWithLifecycle()
    val user by viewModel.user.collectAsStateWithLifecycle()
    val error by viewModel.error.collectAsStateWithLifecycle()
    val chat by viewModel.chat.collectAsStateWithLifecycle()
    var text by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize()) {
        Text(
            "Сатушы / сатып алушы чаты",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(16.dp)
        )
        if (user?.isBlocked == true) {
            Text("Бұғатталған пайдаланушы чат жаза алмайды", color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(16.dp))
        }
        LazyColumn(
            modifier = Modifier.weight(1f).padding(horizontal = 12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(messages, key = { it.id }) { msg ->
                val mine = msg.senderId == user?.id
                Row(Modifier.fillMaxWidth(), horizontalArrangement = if (mine) Arrangement.End else Arrangement.Start) {
                    Text(
                        msg.text,
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(if (mine) MaterialTheme.colorScheme.primary else PaleGreen)
                            .padding(10.dp),
                        color = if (mine) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
        error?.let { Text(it, color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(8.dp)) }
        Row(Modifier.padding(8.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it; viewModel.consumeError() },
                modifier = Modifier.weight(1f),
                label = { Text("Хабарлама") }
            )
            Button(
                onClick = {
                    viewModel.send(text)
                    text = ""
                },
                enabled = user?.isBlocked != true && chat != null
            ) { Text("Жіберу") }
        }
    }
}
