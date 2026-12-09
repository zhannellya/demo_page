package com.example.travelkz.ui.screens.settings

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.travelkz.domain.model.AppLanguage
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.ui.theme.ThemeMode
import com.example.travelkz.viewmodel.SessionState

@Composable
fun SettingsScreen(
    session: SessionState,
    onBack: () -> Unit,
    onLanguage: (AppLanguage) -> Unit,
    onTheme: (ThemeMode) -> Unit,
    onNotifications: (Boolean) -> Unit,
    onGeo: (Boolean) -> Unit,
    onPrivacy: () -> Unit,
    onTerms: () -> Unit
) {
    val strings = LocalStrings.current
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(16.dp)) {
        TravelKZTopBar(strings.settings, onBack)
        Text(strings.chooseLanguage, style = MaterialTheme.typography.titleMedium)
        Row {
            FilterChip(session.language == AppLanguage.KK, { onLanguage(AppLanguage.KK) }, label = { Text(strings.kazakh) })
            FilterChip(session.language == AppLanguage.RU, { onLanguage(AppLanguage.RU) }, label = { Text(strings.russian) }, modifier = Modifier.padding(start = 8.dp))
            FilterChip(session.language == AppLanguage.EN, { onLanguage(AppLanguage.EN) }, label = { Text(strings.english) }, modifier = Modifier.padding(start = 8.dp))
        }
        Text(strings.theme, style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 16.dp))
        Row {
            FilterChip(session.themeMode == ThemeMode.LIGHT, { onTheme(ThemeMode.LIGHT) }, label = { Text(strings.lightTheme) })
            FilterChip(session.themeMode == ThemeMode.DARK, { onTheme(ThemeMode.DARK) }, label = { Text(strings.darkTheme) }, modifier = Modifier.padding(start = 8.dp))
            FilterChip(session.themeMode == ThemeMode.SYSTEM, { onTheme(ThemeMode.SYSTEM) }, label = { Text(strings.systemTheme) }, modifier = Modifier.padding(start = 8.dp))
        }
        Row(Modifier.fillMaxWidth().padding(top = 16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(strings.enableNotifications, modifier = Modifier.weight(1f))
            Switch(session.notificationsEnabled, onNotifications)
        }
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            Text(strings.enableGeolocation, modifier = Modifier.weight(1f))
            Switch(session.geolocationEnabled, onGeo)
        }
        TextButton(onClick = onPrivacy) { Text(strings.privacyPolicy) }
        TextButton(onClick = onTerms) { Text(strings.terms) }
    }
}

@Composable
fun AboutScreen(type: String, onBack: () -> Unit) {
    val strings = LocalStrings.current
    val title = when (type) {
        "privacy" -> strings.privacyPolicy
        "terms" -> strings.terms
        else -> strings.about
    }
    val body = when (type) {
        "privacy" -> strings.privacyBody
        "terms" -> strings.termsBody
        else -> strings.aboutBody
    }
    Column(Modifier.fillMaxSize().padding(16.dp)) {
        TravelKZTopBar(title, onBack)
        Text(body, style = MaterialTheme.typography.bodyLarge)
        if (type == "about") {
            Text(strings.version, modifier = Modifier.padding(top = 16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(strings.supportBody, modifier = Modifier.padding(top = 8.dp))
        }
    }
}
