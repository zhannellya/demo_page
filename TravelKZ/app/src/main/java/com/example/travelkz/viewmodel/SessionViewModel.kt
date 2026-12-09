package com.example.travelkz.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelkz.data.local.PreferencesDataStore
import com.example.travelkz.data.repository.AuthRepository
import com.example.travelkz.data.repository.NotificationRepository
import com.example.travelkz.domain.model.AppLanguage
import com.example.travelkz.domain.model.User
import com.example.travelkz.ui.theme.ThemeMode
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SessionState(
    val ready: Boolean = false,
    val onboardingDone: Boolean = false,
    val user: User? = null,
    val language: AppLanguage = AppLanguage.KK,
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val notificationsEnabled: Boolean = true,
    val geolocationEnabled: Boolean = true,
    val offlineCatalog: Boolean = true
)

class SessionViewModel(
    private val prefs: PreferencesDataStore,
    private val authRepository: AuthRepository,
    private val notificationRepository: NotificationRepository
) : ViewModel() {

    @OptIn(ExperimentalCoroutinesApi::class)
    val state: StateFlow<SessionState> = prefs.session.flatMapLatest { session ->
        val base = SessionState(
            ready = true,
            onboardingDone = session.onboardingDone,
            language = session.language,
            themeMode = session.themeMode,
            notificationsEnabled = session.notificationsEnabled,
            geolocationEnabled = session.geolocationEnabled,
            offlineCatalog = !authRepository.isFirebaseAvailable
        )
        val userId = session.userId
        if (userId == null) flowOf(base)
        else authRepository.observeUser(userId).map { user -> base.copy(user = user) }
    }.stateIn(viewModelScope, SharingStarted.Eagerly, SessionState())

    init {
        viewModelScope.launch { authRepository.ensureAdminUser() }
    }

    fun completeOnboarding() = viewModelScope.launch { prefs.setOnboardingDone() }

    fun setLanguage(language: AppLanguage) = viewModelScope.launch { prefs.setLanguage(language) }

    fun setTheme(mode: ThemeMode) = viewModelScope.launch { prefs.setTheme(mode) }

    fun setNotifications(enabled: Boolean) = viewModelScope.launch { prefs.setNotifications(enabled) }

    fun setGeolocation(enabled: Boolean) = viewModelScope.launch { prefs.setGeolocation(enabled) }

    fun logout() = viewModelScope.launch { authRepository.logout() }

    fun onLoggedIn(userId: String) = viewModelScope.launch {
        notificationRepository.seedWelcome(userId)
    }
}
