package com.example.travelkz.data.local

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.travelkz.domain.model.AppLanguage
import com.example.travelkz.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("travelkz_prefs")

class PreferencesDataStore(context: Context) {
    private val store = context.applicationContext.dataStore

    val session: Flow<SessionPrefs> = store.data.map { prefs ->
        SessionPrefs(
            onboardingDone = prefs[ONBOARDING] ?: false,
            userId = prefs[USER_ID],
            language = AppLanguage.fromCode(prefs[LANGUAGE] ?: AppLanguage.KK.code),
            themeMode = ThemeMode.valueOf(prefs[THEME] ?: ThemeMode.SYSTEM.name),
            notificationsEnabled = prefs[NOTIFICATIONS] ?: true,
            geolocationEnabled = prefs[GEO] ?: true
        )
    }

    suspend fun setOnboardingDone() {
        store.edit { it[ONBOARDING] = true }
    }

    suspend fun setUserId(userId: String?) {
        store.edit { prefs ->
            if (userId == null) prefs.remove(USER_ID) else prefs[USER_ID] = userId
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        store.edit { it[LANGUAGE] = language.code }
    }

    suspend fun setTheme(mode: ThemeMode) {
        store.edit { it[THEME] = mode.name }
    }

    suspend fun setNotifications(enabled: Boolean) {
        store.edit { it[NOTIFICATIONS] = enabled }
    }

    suspend fun setGeolocation(enabled: Boolean) {
        store.edit { it[GEO] = enabled }
    }

    data class SessionPrefs(
        val onboardingDone: Boolean,
        val userId: String?,
        val language: AppLanguage,
        val themeMode: ThemeMode,
        val notificationsEnabled: Boolean,
        val geolocationEnabled: Boolean
    )

    private companion object {
        val ONBOARDING = booleanPreferencesKey("onboarding")
        val USER_ID = stringPreferencesKey("user_id")
        val LANGUAGE = stringPreferencesKey("language")
        val THEME = stringPreferencesKey("theme")
        val NOTIFICATIONS = booleanPreferencesKey("notifications")
        val GEO = booleanPreferencesKey("geo")
    }
}
