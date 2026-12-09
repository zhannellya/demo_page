package com.example.rebuildkz.ui.auth

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rebuildkz.domain.model.UserRole

@Composable
fun RegisterScreen(
    viewModel: AuthViewModel,
    onLogin: () -> Unit,
    onRegistered: (isAdmin: Boolean) -> Unit
) {
    val ui by viewModel.ui.collectAsStateWithLifecycle()
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        Text("Тіркелу", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(name, { name = it; viewModel.clearError() }, label = { Text("Аты-жөні") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(
            email,
            { email = it; viewModel.clearError() },
            label = { Text("Электрондық пошта") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
        )
        OutlinedTextField(
            phone,
            { phone = it; viewModel.clearError() },
            label = { Text("Телефон") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
        )
        OutlinedTextField(
            password,
            { password = it; viewModel.clearError() },
            label = { Text("Құпиясөз (кемінде 6)") },
            modifier = Modifier.fillMaxWidth(),
            visualTransformation = PasswordVisualTransformation()
        )
        ui.error?.let {
            Spacer(Modifier.height(8.dp))
            Text(it, color = MaterialTheme.colorScheme.error)
        }
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                viewModel.register(name, email, password, phone) { user ->
                    onRegistered(user.role == UserRole.ADMIN)
                }
            },
            enabled = !ui.loading,
            modifier = Modifier.fillMaxWidth()
        ) { Text(if (ui.loading) "Күтіңіз..." else "Тіркелу") }
        TextButton(onClick = onLogin, modifier = Modifier.fillMaxWidth()) {
            Text("Аккаунт бар ма? Кіру")
        }
    }
}
