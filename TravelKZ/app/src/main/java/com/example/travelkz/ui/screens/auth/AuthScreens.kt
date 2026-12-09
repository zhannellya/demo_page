package com.example.travelkz.ui.screens.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.travelkz.di.LocalAppContainer
import com.example.travelkz.ui.components.TravelKZTopBar
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.utils.Constants
import com.example.travelkz.utils.viewModelFactory
import com.example.travelkz.viewmodel.AuthViewModel

@Composable
private fun authViewModel(): AuthViewModel {
    val container = LocalAppContainer.current
    return viewModel(factory = viewModelFactory { AuthViewModel(container.authRepository) })
}

@Composable
fun LoginScreen(
    demoMode: Boolean,
    onLoggedIn: () -> Unit,
    onRegister: () -> Unit,
    onForgot: () -> Unit
) {
    val strings = LocalStrings.current
    val vm = authViewModel()
    val state by vm.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.success) { if (state.success) onLoggedIn() }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        Text(strings.appName, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text(strings.welcomeBack, color = MaterialTheme.colorScheme.onSurfaceVariant)
        if (demoMode) {
            Spacer(Modifier.height(8.dp))
            Text("${strings.demoMode}: ${strings.demoLoginHint}", color = MaterialTheme.colorScheme.primary)
            Text("${strings.demoAccount}: ${Constants.DEMO_EMAIL} / ${Constants.DEMO_PASSWORD}")
        }
        Spacer(Modifier.height(20.dp))
        OutlinedTextField(
            value = state.email,
            onValueChange = { value -> vm.update { it.copy(email = value, emailError = null) } },
            label = { Text(strings.email) },
            isError = state.emailError != null,
            supportingText = { state.emailError?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        OutlinedTextField(
            value = state.password,
            onValueChange = { value -> vm.update { it.copy(password = value, passwordError = null) } },
            label = { Text(strings.password) },
            visualTransformation = PasswordVisualTransformation(),
            isError = state.passwordError != null,
            supportingText = { state.passwordError?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        TextButton(onClick = onForgot, modifier = Modifier.align(Alignment.End)) { Text(strings.forgotPassword) }
        Button(
            onClick = {
                vm.login(strings.emptyField, strings.invalidEmail, strings.shortPassword, strings.loginError)
            },
            enabled = !state.loading,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) { Text(if (state.loading) strings.loading else strings.login) }
        if (demoMode) {
            Spacer(Modifier.height(8.dp))
            OutlinedButton(
                onClick = { vm.loginDemo(strings.loginError) },
                enabled = !state.loading,
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp)
            ) { Text(strings.continueAsDemo) }
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(strings.noAccount)
            TextButton(onClick = onRegister) { Text(strings.register) }
        }
    }
}

@Composable
fun RegisterScreen(onLoggedIn: () -> Unit, onLogin: () -> Unit) {
    val strings = LocalStrings.current
    val vm = authViewModel()
    val state by vm.state.collectAsStateWithLifecycle()
    LaunchedEffect(state.success) { if (state.success) onLoggedIn() }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(20.dp)) {
        TravelKZTopBar(title = strings.createAccount, onBack = onLogin)
        OutlinedTextField(state.fullName, { v -> vm.update { it.copy(fullName = v, fullNameError = null) } }, label = { Text(strings.fullName) }, isError = state.fullNameError != null, supportingText = { state.fullNameError?.let { Text(it) } }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(state.phone, { v -> vm.update { it.copy(phone = v, phoneError = null) } }, label = { Text(strings.phone) }, isError = state.phoneError != null, supportingText = { state.phoneError?.let { Text(it) } }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(state.email, { v -> vm.update { it.copy(email = v, emailError = null) } }, label = { Text(strings.email) }, isError = state.emailError != null, supportingText = { state.emailError?.let { Text(it) } }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(state.password, { v -> vm.update { it.copy(password = v, passwordError = null) } }, label = { Text(strings.password) }, visualTransformation = PasswordVisualTransformation(), isError = state.passwordError != null, supportingText = { state.passwordError?.let { Text(it) } }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(state.confirmPassword, { v -> vm.update { it.copy(confirmPassword = v, confirmPasswordError = null) } }, label = { Text(strings.confirmPassword) }, visualTransformation = PasswordVisualTransformation(), isError = state.confirmPasswordError != null, supportingText = { state.confirmPasswordError?.let { Text(it) } }, modifier = Modifier.fillMaxWidth())
        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(state.privacyAccepted, { checked -> vm.update { it.copy(privacyAccepted = checked, privacyError = null) } })
            Text(strings.privacyAgree)
        }
        state.privacyError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Button(
            onClick = {
                vm.register(
                    strings.emptyField, strings.invalidEmail, strings.shortPassword,
                    strings.passwordMismatch, strings.privacyRequired, strings.registerError
                )
            },
            enabled = !state.loading,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) { Text(if (state.loading) strings.loading else strings.register) }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(strings.haveAccount)
            TextButton(onClick = onLogin) { Text(strings.login) }
        }
    }
}

@Composable
fun ForgotPasswordScreen(onBack: () -> Unit) {
    val strings = LocalStrings.current
    val vm = authViewModel()
    val state by vm.state.collectAsStateWithLifecycle()
    Column(Modifier.fillMaxSize().padding(20.dp)) {
        TravelKZTopBar(title = strings.forgotPassword, onBack = onBack)
        Text(strings.forgotBody, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(
            value = state.email,
            onValueChange = { v -> vm.update { it.copy(email = v, emailError = null) } },
            label = { Text(strings.email) },
            isError = state.emailError != null,
            supportingText = { state.emailError?.let { Text(it) } },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = { vm.resetPassword(strings.emptyField, strings.invalidEmail) },
            enabled = !state.loading,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) { Text(if (state.loading) strings.loading else strings.sendReset) }
        if (state.success) {
            Spacer(Modifier.height(12.dp))
            Text(strings.resetSent, color = MaterialTheme.colorScheme.primary)
        }
    }
}
