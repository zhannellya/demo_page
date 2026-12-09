package com.example.travelkz.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.ChatBubbleOutline
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.ChatBubble
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.ui.navigation.Routes
import com.example.travelkz.ui.theme.TealDark
import com.example.travelkz.ui.theme.White

data class BottomItem(
    val route: String,
    val label: String,
    val selected: ImageVector,
    val unselected: ImageVector
)

@Composable
fun TravelKZTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    actions: @Composable () -> Unit = {}
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(onClick = onBack) {
                Icon(Icons.Outlined.ArrowBack, contentDescription = null)
            }
        }
        Text(title, style = MaterialTheme.typography.titleLarge, modifier = Modifier.weight(1f), fontWeight = FontWeight.Bold)
        actions()
    }
}

@Composable
fun TravelKZSearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    onClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val strings = LocalStrings.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(MaterialTheme.colorScheme.surface)
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            enabled = onClick == null,
            placeholder = { Text(strings.searchHint) },
            leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
            modifier = Modifier.weight(1f),
            singleLine = true,
            shape = RoundedCornerShape(24.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent
            )
        )
        Box(
            modifier = Modifier
                .padding(end = 6.dp)
                .size(44.dp)
                .clip(CircleShape)
                .background(MaterialTheme.colorScheme.primary)
                .clickable { onClick?.invoke() },
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Outlined.Search, contentDescription = null, tint = White)
        }
    }
}

@Composable
fun TravelKZBottomBar(current: String, onSelect: (String) -> Unit) {
    val strings = LocalStrings.current
    val items = listOf(
        BottomItem(Routes.HOME, strings.home, Icons.Rounded.Home, Icons.Outlined.Home),
        BottomItem(Routes.TOURS, strings.tours, Icons.Rounded.Explore, Icons.Outlined.Explore),
        BottomItem(Routes.FAVORITES, strings.favorites, Icons.Rounded.Favorite, Icons.Outlined.FavoriteBorder),
        BottomItem(Routes.CHAT_LIST, strings.chat, Icons.Rounded.ChatBubble, Icons.Outlined.ChatBubbleOutline),
        BottomItem(Routes.PROFILE, strings.profile, Icons.Rounded.Person, Icons.Outlined.Person)
    )
    NavigationBar(containerColor = TealDark, contentColor = White) {
        items.forEach { item ->
            val selected = current == item.route
            NavigationBarItem(
                selected = selected,
                onClick = { onSelect(item.route) },
                icon = { Icon(if (selected) item.selected else item.unselected, contentDescription = item.label) },
                label = { Text(item.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = White,
                    selectedTextColor = White,
                    unselectedIconColor = White.copy(alpha = 0.7f),
                    unselectedTextColor = White.copy(alpha = 0.7f),
                    indicatorColor = Color.White.copy(alpha = 0.16f)
                )
            )
        }
    }
}

@Composable
fun TravelKZAdminBottomBar(current: String, onSelect: (String) -> Unit) {
    val strings = LocalStrings.current
    val items = listOf(
        BottomItem(Routes.ADMIN_HOME, strings.manageTours, Icons.Rounded.AdminPanelSettings, Icons.Outlined.AdminPanelSettings),
        BottomItem(Routes.ADMIN_CHATS, strings.adminChats, Icons.Rounded.ChatBubble, Icons.Outlined.ChatBubbleOutline),
        BottomItem(Routes.PROFILE, strings.profile, Icons.Rounded.Person, Icons.Outlined.Person)
    )
    NavigationBar(containerColor = TealDark, contentColor = White) {
        items.forEach { item ->
            val selected = current == item.route
            NavigationBarItem(
                selected = selected,
                onClick = { onSelect(item.route) },
                icon = { Icon(if (selected) item.selected else item.unselected, contentDescription = item.label) },
                label = { Text(item.label) },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = White,
                    selectedTextColor = White,
                    unselectedIconColor = White.copy(alpha = 0.7f),
                    unselectedTextColor = White.copy(alpha = 0.7f),
                    indicatorColor = Color.White.copy(alpha = 0.16f)
                )
            )
        }
    }
}

@Composable
fun NotificationBell(onClick: () -> Unit) {
    IconButton(onClick = onClick) {
        Icon(Icons.Outlined.Notifications, contentDescription = null)
    }
}

@Composable
fun BottomSpacer() {
    Spacer(Modifier.height(12.dp).width(1.dp))
}
