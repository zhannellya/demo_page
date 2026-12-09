package com.example.travelkz.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.travelkz.data.repository.AuthRepository
import com.example.travelkz.utils.Validators
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class AuthFormState(
    val fullName: String = "",
    val phone: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val privacyAccepted: Boolean = false,
    val loading: Boolean = false,
    val error: String? = null,
    val success: Boolean = false,
    val fullNameError: String? = null,
    val phoneError: String? = null,
    val emailError: String? = null,
    val passwordError: String? = null,
    val confirmPasswordError: String? = null,
    val privacyError: String? = null
)

class AuthViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {
    private val _state = MutableStateFlow(AuthFormState())
    val state = _state.asStateFlow()

    fun update(transform: (AuthFormState) -> AuthFormState) {
        _state.update(transform)
    }

    fun login(emptyField: String, invalidEmail: String, shortPassword: String, loginError: String) {
        val current = _state.value
        if (current.loading) return
        val result = Validators.validateLogin(
            current.email, current.password, emptyField, invalidEmail, shortPassword
        )
        if (!result.isValid) {
            _state.update {
                it.copy(
                    emailError = result.emailError,
                    passwordError = result.passwordError,
                    error = null
                )
            }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(loading = true, error = null) }
            val outcome = authRepository.login(current.email, current.password)
            _state.update {
                it.copy(
                    loading = false,
                    success = outcome.isSuccess,
                    error = if (outcome.isFailure) loginError else null
                )
            }
        }
    }

    fun loginDemo(loginError: String) {
        if (_state.value.loading) return
        viewModelScope.launch {
            _state.update { it.copy(loading = true, error = null) }
            val outcome = authRepository.loginDemo()
            _state.update {
                it.copy(
                    loading = false,
                    success = outcome.isSuccess,
                    error = if (outcome.isFailure) loginError else null
                )
            }
        }
    }

    fun register(
        emptyField: String,
        invalidEmail: String,
        shortPassword: String,
        passwordMismatch: String,
        privacyRequired: String,
        registerError: String
    ) {
        val current = _state.value
        if (current.loading) return
        val result = Validators.validateRegistration(
            current.fullName, current.phone, current.email, current.password,
            current.confirmPassword, current.privacyAccepted, emptyField, invalidEmail,
            shortPassword, passwordMismatch, privacyRequired
        )
        if (!result.isValid) {
            _state.update {
                it.copy(
                    fullNameError = result.fullNameError,
                    phoneError = result.phoneError,
                    emailError = result.emailError,
                    passwordError = result.passwordError,
                    confirmPasswordError = result.confirmPasswordError,
                    privacyError = result.privacyError
                )
            }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(loading = true, error = null) }
            val outcome = authRepository.register(
                current.fullName, current.phone, current.email, current.password
            )
            _state.update {
                it.copy(
                    loading = false,
                    success = outcome.isSuccess,
                    error = if (outcome.isFailure) registerError else null
                )
            }
        }
    }

    fun resetPassword(emptyField: String, invalidEmail: String) {
        val current = _state.value
        if (current.loading) return
        if (current.email.isBlank()) {
            _state.update { it.copy(emailError = emptyField) }
            return
        }
        if (!Validators.isEmailValid(current.email)) {
            _state.update { it.copy(emailError = invalidEmail) }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(loading = true, error = null) }
            authRepository.sendPasswordReset(current.email)
            _state.update { it.copy(loading = false, success = true) }
        }
    }
}
