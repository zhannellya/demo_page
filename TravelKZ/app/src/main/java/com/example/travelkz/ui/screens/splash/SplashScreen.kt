package com.example.travelkz.ui.screens.splash

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.travelkz.ui.l10n.LocalStrings
import com.example.travelkz.ui.theme.Gold
import com.example.travelkz.ui.theme.TealDark
import com.example.travelkz.ui.theme.TealPrimary
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    val strings = LocalStrings.current
    var start by remember { mutableStateOf(false) }
    val alpha by animateFloatAsState(if (start) 1f else 0f, tween(900), label = "alpha")
    val scale by animateFloatAsState(if (start) 1f else 0.7f, tween(900), label = "scale")
    LaunchedEffect(Unit) {
        start = true
        delay(1600)
        onFinished()
    }
    Box(
        modifier = Modifier.fillMaxSize().background(Brush.verticalGradient(listOf(TealDark, TealPrimary))),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.alpha(alpha).scale(scale)) {
            Box(
                modifier = Modifier.size(96.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Outlined.Public, contentDescription = null, tint = Gold, modifier = Modifier.size(56.dp))
            }
            Spacer(Modifier.height(16.dp))
            Text("TravelKZ", color = Color.White, fontSize = 34.sp, fontWeight = FontWeight.Bold)
            Text(strings.slogan, color = Gold, fontStyle = FontStyle.Italic, fontSize = 16.sp)
        }
    }
}
