package com.example.rebuildkz.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.rebuildkz.data.repository.AuthRepository
import com.example.rebuildkz.domain.model.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class AuthUiState(
    val loading: Boolean = false,
    val error: String? = null
)

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {
    val currentUser: StateFlow<User?> = authRepository.currentUser.stateIn(
        viewModelScope, SharingStarted.WhileSubscribed(5_000), null
    )

    private val _ui = MutableStateFlow(AuthUiState())
    val ui: StateFlow<AuthUiState> = _ui.asStateFlow()

    fun login(email: String, password: String, onSuccess: (User) -> Unit) {
        viewModelScope.launch {
            _ui.value = AuthUiState(loading = true)
            val result = authRepository.login(email, password)
            result.fold(
                onSuccess = {
                    _ui.value = AuthUiState()
                    onSuccess(it)
                },
                onFailure = { _ui.value = AuthUiState(error = it.message) }
            )
        }
    }

    fun register(name: String, email: String, password: String, phone: String, onSuccess: (User) -> Unit) {
        viewModelScope.launch {
            _ui.value = AuthUiState(loading = true)
            val result = authRepository.register(name, email, password, phone)
            result.fold(
                onSuccess = {
                    _ui.value = AuthUiState()
                    onSuccess(it)
                },
                onFailure = { _ui.value = AuthUiState(error = it.message) }
            )
        }
    }

    fun logout() {
        viewModelScope.launch { authRepository.logout() }
    }

    fun clearError() {
        _ui.value = _ui.value.copy(error = null)
    }
}
