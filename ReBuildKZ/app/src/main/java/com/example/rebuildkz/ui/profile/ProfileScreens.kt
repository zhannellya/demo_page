package com.example.rebuildkz.ui.profile

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.UserRole
import com.example.rebuildkz.ui.material.MaterialCard
import com.example.rebuildkz.ui.material.MaterialViewModel
import com.example.rebuildkz.ui.material.categoryName
import com.example.rebuildkz.ui.material.cityName
import com.example.rebuildkz.util.Labels

@Composable
fun ProfileScreen(
    viewModel: ProfileViewModel,
    onMyListings: () -> Unit,
    onChats: () -> Unit,
    onAdmin: () -> Unit,
    onLoggedOut: () -> Unit
) {
    val user by viewModel.user.collectAsStateWithLifecycle()
    val current = user
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Профиль", style = MaterialTheme.typography.headlineMedium)
        if (current == null) {
            Text("Сессия жоқ")
            return
        }
        Text(current.name, style = MaterialTheme.typography.titleLarge)
        Text(current.email)
        Text(current.phone)
        Text("Рөл: ${Labels.role(current.role)}")
        if (current.isBlocked) {
            Text("Есептік жазба бұғатталған", color = MaterialTheme.colorScheme.error)
        }
        Button(onClick = onMyListings, modifier = Modifier.fillMaxWidth()) { Text("Менің хабарламаларым") }
        OutlinedButton(onClick = onChats, modifier = Modifier.fillMaxWidth()) { Text("Чаттар") }
        if (current.role == UserRole.ADMIN) {
            Button(onClick = onAdmin, modifier = Modifier.fillMaxWidth()) { Text("Әкімші панелі") }
        }
        TextButton(onClick = {
            viewModel.logout()
            onLoggedOut()
        }) { Text("Шығу") }
    }
}

@Composable
fun MyListingsScreen(
    viewModel: ProfileViewModel,
    onOpen: (Long) -> Unit,
    onEdit: (Long) -> Unit
) {
    val listings by viewModel.myListings.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val cities by viewModel.cities.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize()) {
        Text("Менің хабарламаларым", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(16.dp))
        LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(listings, key = { it.id }) { material ->
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    MaterialCard(
                        material = material,
                        categoryName = categoryName(material.categoryId, categories),
                        cityName = cityName(material.cityId, cities),
                        isFavorite = false,
                        onClick = { onOpen(material.id) }
                    )
                    if (material.status == ListingStatus.REJECTED && !material.rejectionReason.isNullOrBlank()) {
                        Text("Себебі: ${material.rejectionReason}", color = MaterialTheme.colorScheme.error, modifier = Modifier.padding(horizontal = 8.dp))
                    }
                    Row {
                        TextButton(onClick = { onEdit(material.id) }) { Text("Өңдеу") }
                        TextButton(onClick = { viewModel.delete(material.id) }) { Text("Жою") }
                        if (material.status == ListingStatus.APPROVED) {
                            TextButton(onClick = { viewModel.setStatus(material.id, ListingStatus.SOLD) }) { Text("Сатылды") }
                            TextButton(onClick = { viewModel.setStatus(material.id, ListingStatus.ARCHIVED) }) { Text("Мұрағат") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReportScreen(materialId: Long, viewModel: MaterialViewModel, onDone: () -> Unit) {
    var reason by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Хабарламаға шағым", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(reason, { reason = it }, label = { Text("Себебі") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Button(
            onClick = {
                viewModel.report(materialId, reason) { ok ->
                    if (ok) onDone() else error = "Шағым жіберілмеді"
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Жіберу") }
    }
}
