package com.example.rebuildkz.ui.admin

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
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
import com.example.rebuildkz.domain.model.ComplaintStatus
import com.example.rebuildkz.domain.model.ListingStatus
import com.example.rebuildkz.domain.model.UserRole
import com.example.rebuildkz.ui.material.StatusBadge
import com.example.rebuildkz.util.Constants
import com.example.rebuildkz.util.Labels

@Composable
fun AdminDashboardScreen(
    viewModel: AdminViewModel,
    onUsers: () -> Unit,
    onListings: () -> Unit,
    onPending: () -> Unit,
    onCategories: () -> Unit,
    onCities: () -> Unit,
    onComplaints: () -> Unit,
    onLogs: () -> Unit,
    onAddAdmin: () -> Unit
) {
    val stats by viewModel.stats.collectAsStateWithLifecycle()
    val user by viewModel.user.collectAsStateWithLifecycle()
    if (user?.role != UserRole.ADMIN) {
        Text("Қол жеткізу жоқ", modifier = Modifier.padding(16.dp))
        return
    }
    Column(
        Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text("Әкімші панелі", style = MaterialTheme.typography.headlineMedium)
        StatCard("Пайдаланушылар", stats.users.toString(), onUsers)
        StatCard("Барлық хабарлама", stats.allListings.toString(), onListings)
        StatCard("Күтуде", stats.pending.toString(), onPending)
        StatCard("Тегін", stats.free.toString(), onListings)
        StatCard("Шағымдар", stats.complaints.toString(), onComplaints)
        Button(onClick = onCategories, modifier = Modifier.fillMaxWidth()) { Text("Санаттар") }
        Button(onClick = onCities, modifier = Modifier.fillMaxWidth()) { Text("Қалалар") }
        Button(onClick = onLogs, modifier = Modifier.fillMaxWidth()) { Text("Әрекет журналы") }
        OutlinedButton(onClick = onAddAdmin, modifier = Modifier.fillMaxWidth()) { Text("Әкімші қосу") }
    }
}

@Composable
private fun StatCard(title: String, value: String, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.bodyMedium)
            Text(value, style = MaterialTheme.typography.headlineMedium)
        }
    }
}

@Composable
fun AdminUsersScreen(viewModel: AdminViewModel) {
    val users by viewModel.users.collectAsStateWithLifecycle()
    val current by viewModel.user.collectAsStateWithLifecycle()
    if (current?.role != UserRole.ADMIN) {
        Text("Қол жеткізу жоқ", modifier = Modifier.padding(16.dp))
        return
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text("Пайдаланушылар", style = MaterialTheme.typography.headlineMedium) }
        items(users, key = { it.id }) { u ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text("${u.name} · ${Labels.role(u.role)}")
                    Text(u.email)
                    if (u.isBlocked) Text("Бұғатталған", color = MaterialTheme.colorScheme.error)
                    Row {
                        TextButton(onClick = { viewModel.setBlocked(u.id, !u.isBlocked) }) {
                            Text(if (u.isBlocked) "Бұғаттан шығару" else "Бұғаттау")
                        }
                        TextButton(onClick = {
                            viewModel.setRole(u.id, if (u.role == UserRole.ADMIN) UserRole.USER else UserRole.ADMIN)
                        }) {
                            Text(if (u.role == UserRole.ADMIN) "USER ету" else "ADMIN ету")
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminListingsScreen(viewModel: AdminViewModel, pendingOnly: Boolean, onOpen: (Long) -> Unit) {
    val listings by viewModel.listings.collectAsStateWithLifecycle()
    val current by viewModel.user.collectAsStateWithLifecycle()
    var reason by remember { mutableStateOf("") }
    if (current?.role != UserRole.ADMIN) {
        Text("Қол жеткізу жоқ", modifier = Modifier.padding(16.dp))
        return
    }
    val visible = if (pendingOnly) listings.filter { it.status == ListingStatus.PENDING } else listings
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text(if (pendingOnly) "Күтудегі хабарламалар" else "Барлық хабарлама", style = MaterialTheme.typography.headlineMedium) }
        if (pendingOnly) {
            item {
                OutlinedTextField(reason, { reason = it }, label = { Text("Қабылдамау себебі") }, modifier = Modifier.fillMaxWidth())
            }
        }
        items(visible, key = { it.id }) { m ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) { StatusBadge(m) }
                    Text(m.title, style = MaterialTheme.typography.titleMedium)
                    Text(Labels.price(m.price, m.isFree))
                    Row {
                        TextButton(onClick = { onOpen(m.id) }) { Text("Ашу") }
                        if (m.status == ListingStatus.PENDING) {
                            TextButton(onClick = { viewModel.approve(m.id) }) { Text("Мақұлдау") }
                            TextButton(onClick = { viewModel.reject(m.id, reason.ifBlank { "Талапқа сай емес" }) }) { Text("Қабылдамау") }
                        }
                        TextButton(onClick = { viewModel.deleteListing(m.id) }) { Text("Жою") }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminCategoriesScreen(viewModel: AdminViewModel) {
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val current by viewModel.user.collectAsStateWithLifecycle()
    var name by remember { mutableStateOf("") }
    if (current?.role != UserRole.ADMIN) {
        Text("Қол жеткізу жоқ", modifier = Modifier.padding(16.dp))
        return
    }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Санаттар", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(name, { name = it }, label = { Text("Жаңа санат") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            viewModel.addCategory(name, Constants.PHOTO_KEYS.first())
            name = ""
        }) { Text("Қосу") }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(categories, key = { it.id }) { cat ->
                var edit by remember(cat.id) { mutableStateOf(cat.nameKk) }
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        OutlinedTextField(edit, { edit = it }, modifier = Modifier.fillMaxWidth())
                        Row {
                            TextButton(onClick = { viewModel.updateCategory(cat.copy(nameKk = edit)) }) { Text("Сақтау") }
                            TextButton(onClick = { viewModel.deleteCategory(cat) }) { Text("Жою") }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminCitiesScreen(viewModel: AdminViewModel) {
    val cities by viewModel.cities.collectAsStateWithLifecycle()
    val current by viewModel.user.collectAsStateWithLifecycle()
    var name by remember { mutableStateOf("") }
    if (current?.role != UserRole.ADMIN) {
        Text("Қол жеткізу жоқ", modifier = Modifier.padding(16.dp))
        return
    }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Қалалар", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(name, { name = it }, label = { Text("Жаңа қала") }, modifier = Modifier.fillMaxWidth())
        Button(onClick = {
            viewModel.addCity(name)
            name = ""
        }) { Text("Қосу") }
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(cities, key = { it.id }) { city ->
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                    Text(city.nameKk, modifier = Modifier.padding(12.dp))
                    TextButton(onClick = { viewModel.deleteCity(city) }) { Text("Жою") }
                }
            }
        }
    }
}

@Composable
fun AdminComplaintsScreen(viewModel: AdminViewModel) {
    val complaints by viewModel.complaints.collectAsStateWithLifecycle()
    val current by viewModel.user.collectAsStateWithLifecycle()
    if (current?.role != UserRole.ADMIN) {
        Text("Қол жеткізу жоқ", modifier = Modifier.padding(16.dp))
        return
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text("Шағымдар", style = MaterialTheme.typography.headlineMedium) }
        items(complaints, key = { it.id }) { c ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text("Хабарлама #${c.materialId}")
                    Text(c.reason)
                    Text(Labels.complaint(c.status))
                    if (c.status == ComplaintStatus.OPEN) {
                        Button(onClick = { viewModel.closeComplaint(c.id) }) { Text("Жабу") }
                    }
                }
            }
        }
    }
}

@Composable
fun AdminLogsScreen(viewModel: AdminViewModel) {
    val logs by viewModel.logs.collectAsStateWithLifecycle()
    val current by viewModel.user.collectAsStateWithLifecycle()
    if (current?.role != UserRole.ADMIN) {
        Text("Қол жеткізу жоқ", modifier = Modifier.padding(16.dp))
        return
    }
    LazyColumn(contentPadding = PaddingValues(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        item { Text("Әрекет журналы", style = MaterialTheme.typography.headlineMedium) }
        items(logs, key = { it.id }) { log ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text(log.action, style = MaterialTheme.typography.titleMedium)
                    Text(log.details)
                }
            }
        }
    }
}

@Composable
fun AdminAddAdminScreen(viewModel: AdminViewModel, onDone: () -> Unit) {
    val current by viewModel.user.collectAsStateWithLifecycle()
    val message by viewModel.message.collectAsStateWithLifecycle()
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    if (current?.role != UserRole.ADMIN) {
        Text("Қол жеткізу жоқ", modifier = Modifier.padding(16.dp))
        return
    }
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Әкімші қосу", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(name, { name = it }, label = { Text("Аты-жөні") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(email, { email = it }, label = { Text("Пошта") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(phone, { phone = it }, label = { Text("Телефон") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(password, { password = it }, label = { Text("Құпиясөз") }, modifier = Modifier.fillMaxWidth())
        message?.let { Text(it) }
        Button(onClick = {
            viewModel.addAdmin(name, email, password, phone)
            onDone()
        }, modifier = Modifier.fillMaxWidth()) { Text("Қосу") }
    }
}
