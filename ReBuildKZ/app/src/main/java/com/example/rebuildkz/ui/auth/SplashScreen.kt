package com.example.rebuildkz.ui.auth

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.rebuildkz.domain.model.UserRole
import com.example.rebuildkz.ui.theme.DarkGreen
import com.example.rebuildkz.ui.theme.PaleGreen
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    viewModel: AuthViewModel,
    onOnboarding: () -> Unit,
    onHome: () -> Unit,
    onAdmin: () -> Unit
) {
    val session by viewModel.currentUser.collectAsStateWithLifecycle()
    var ready by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(1200)
        ready = true
    }
    LaunchedEffect(ready, session) {
        if (!ready) return@LaunchedEffect
        val current = session
        when {
            current == null -> onOnboarding()
            current.role == UserRole.ADMIN -> onAdmin()
            else -> onHome()
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkGreen),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text("ReBuild KZ", style = MaterialTheme.typography.headlineLarge, color = PaleGreen)
            Spacer(Modifier.height(8.dp))
            Text("Құрылыс материалдарын қайта пайдалану", color = PaleGreen)
        }
    }
}
