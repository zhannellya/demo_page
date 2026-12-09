package com.example.rebuildkz.ui.material

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rebuildkz.util.Labels

@Composable
fun MaterialDetailScreen(
    materialId: Long,
    viewModel: MaterialViewModel,
    onChat: (Long) -> Unit,
    onEdit: (Long) -> Unit,
    onReport: (Long) -> Unit,
    onDeleted: () -> Unit
) {
    LaunchedEffect(materialId) { viewModel.load(materialId) }
    val material by viewModel.material.collectAsStateWithLifecycle()
    val seller by viewModel.seller.collectAsStateWithLifecycle()
    val user by viewModel.user.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val cities by viewModel.cities.collectAsStateWithLifecycle()
    val message by viewModel.message.collectAsStateWithLifecycle()
    val item = material ?: run {
        Text("Жүктелуде...", modifier = Modifier.padding(16.dp))
        return
    }
    val isOwner = user?.id == item.sellerId
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        PhotoStrip(item.photos, Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { StatusBadge(item) }
        Text(item.title, style = MaterialTheme.typography.headlineMedium)
        Text(Labels.price(item.price, item.isFree), style = MaterialTheme.typography.titleLarge)
        Text("${item.quantity} ${item.unit} · ${Labels.condition(item.condition)}")
        Text(categoryName(item.categoryId, categories))
        Text("${cityName(item.cityId, cities)}, ${item.address}")
        Text("Тел: ${item.phone}")
        Text("Сатушы: ${seller?.name ?: "..."}")
        Spacer(Modifier.height(8.dp))
        Text(item.description, style = MaterialTheme.typography.bodyLarge)
        if (item.status.name == "REJECTED" && !item.rejectionReason.isNullOrBlank()) {
            Spacer(Modifier.height(8.dp))
            Text("Қабылданбау себебі: ${item.rejectionReason}", color = MaterialTheme.colorScheme.error)
        }
        message?.let { Text(it, color = MaterialTheme.colorScheme.primary) }
        Spacer(Modifier.height(16.dp))
        if (isOwner) {
            Button(onClick = { onEdit(item.id) }, modifier = Modifier.fillMaxWidth()) { Text("Өңдеу") }
            OutlinedButton(
                onClick = { viewModel.delete(item.id) { if (it) onDeleted() } },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Жою") }
        } else {
            Button(
                onClick = { viewModel.openChat(item.id) { id -> if (id != null) onChat(id) } },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Сатушыға жазу") }
            OutlinedButton(onClick = { onReport(item.id) }, modifier = Modifier.fillMaxWidth()) {
                Text("Шағымдану")
            }
        }
    }
}
