package com.example.travelkz.ui.screens.profile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.ChevronRight
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Info
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SupportAgent
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.travelkz.data.demo.Organizers
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.domain.model.User
import com.example.travelkz.ui.components.ConfirmDialog
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalStrings
import kotlinx.coroutines.launch

@Composable
fun ProfileScreen(
    user: User?,
    onEdit: () -> Unit,
    onBookings: () -> Unit,
    onFavorites: () -> Unit,
    onReviews: () -> Unit,
    onNotifications: () -> Unit,
    onSettings: () -> Unit,
    onAbout: () -> Unit,
    onSupport: (String) -> Unit,
    onAdmin: (() -> Unit)? = null,
    onLogout: () -> Unit
) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    var confirm by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        TravelKZTopBar(strings.profile)
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
            AsyncImage(
                model = user?.avatarUri?.ifBlank { "https://images.unsplash.com/photo-1544005313-94ddf0286df2?auto=format&fit=crop&w=400&q=80" },
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(96.dp).clip(CircleShape)
            )
            Spacer(Modifier.height(8.dp))
            Text(user?.fullName.orEmpty(), style = MaterialTheme.typography.titleLarge)
            Text(user?.email.orEmpty(), color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(user?.phone.orEmpty(), color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (user?.isAdmin == true) {
                Text(strings.adminRole, color = MaterialTheme.colorScheme.primary)
            }
            Button(onClick = onEdit, shape = RoundedCornerShape(16.dp), modifier = Modifier.padding(top = 8.dp)) { Text(strings.editProfile) }
        }
        Spacer(Modifier.height(16.dp))
        if (onAdmin != null) {
            ProfileRow(Icons.Outlined.AdminPanelSettings, strings.adminPanel, onAdmin)
        }
        ProfileRow(Icons.Outlined.BookmarkBorder, strings.myBookings, onBookings)
        ProfileRow(Icons.Outlined.FavoriteBorder, strings.favoritePlaces, onFavorites)
        ProfileRow(Icons.Outlined.RateReview, strings.myReviews, onReviews)
        ProfileRow(Icons.Outlined.Notifications, strings.notifications, onNotifications)
        ProfileRow(Icons.Outlined.Settings, strings.settings, onSettings)
        ProfileRow(Icons.Outlined.Info, strings.about, onAbout)
        ProfileRow(Icons.Outlined.SupportAgent, strings.support) {
            scope.launch {
                val userId = user?.id ?: return@launch
                val chat = container.chatRepository.openChat(userId, Organizers.nomad, null)
                onSupport(chat.id)
            }
        }
        ProfileRow(Icons.Outlined.Logout, strings.logout, { confirm = true })
    }
    ConfirmDialog(strings.logoutConfirm, confirm, {
        confirm = false
        onLogout()
    }, { confirm = false })
}

@Composable
private fun ProfileRow(icon: ImageVector, title: String, onClick: () -> Unit) {
    Surface(onClick = onClick, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Text(title, modifier = Modifier.weight(1f).padding(horizontal = 12.dp))
            Icon(Icons.Outlined.ChevronRight, contentDescription = null)
        }
    }
}

@Composable
fun EditProfileScreen(user: User, onBack: () -> Unit) {
    val strings = LocalStrings.current
    val container = LocalAppContainer.current
    var name by remember { mutableStateOf(user.fullName) }
    var phone by remember { mutableStateOf(user.phone) }
    var birth by remember { mutableStateOf(user.birthDate) }
    var city by remember { mutableStateOf(user.city) }
    var avatar by remember { mutableStateOf(user.avatarUri) }
    var saved by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val picker = rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let { avatar = it.toString() }
    }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        TravelKZTopBar(strings.editProfile, onBack)
        AsyncImage(avatar.ifBlank { user.avatarUri }, null, modifier = Modifier.size(96.dp).clip(CircleShape).clickable { picker.launch("image/*") }.align(Alignment.CenterHorizontally), contentScale = ContentScale.Crop)
        Text(strings.changeAvatar, modifier = Modifier.align(Alignment.CenterHorizontally).clickable { picker.launch("image/*") }.padding(8.dp), color = MaterialTheme.colorScheme.primary)
        OutlinedTextField(name, { name = it }, label = { Text(strings.fullName) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(phone, { phone = it }, label = { Text(strings.phone) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(birth, { birth = it }, label = { Text(strings.birthDate) }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(city, { city = it }, label = { Text(strings.city) }, modifier = Modifier.fillMaxWidth())
        if (saved) Text(strings.profileSaved, color = MaterialTheme.colorScheme.primary)
        Button(
            onClick = {
                if (name.isBlank() || phone.isBlank()) return@Button
                scope.launch {
                    container.authRepository.updateProfile(user.id, name, phone, birth, city, avatar)
                    saved = true
                    onBack()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) { Text(strings.save) }
    }
}
