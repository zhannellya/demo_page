package com.example.rebuildkz.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColors = lightColorScheme(
    primary = DarkGreen,
    onPrimary = White,
    primaryContainer = PaleGreen,
    onPrimaryContainer = Ink,
    secondary = MidGreen,
    onSecondary = White,
    secondaryContainer = WarmGrayMid,
    onSecondaryContainer = Ink,
    tertiary = WarmGray,
    background = WarmGrayLight,
    onBackground = Ink,
    surface = White,
    onSurface = Ink,
    surfaceVariant = WarmGrayMid,
    onSurfaceVariant = WarmGray,
    error = RejectRed,
    outline = WarmGray
)

private val ColorErrorDark = androidx.compose.ui.graphics.Color(0xFFFF8A80)

private val DarkColors = darkColorScheme(
    primary = LightGreen,
    onPrimary = Ink,
    primaryContainer = DarkGreen,
    onPrimaryContainer = PaleGreen,
    secondary = PaleGreen,
    onSecondary = Ink,
    secondaryContainer = DarkSurfaceAlt,
    onSecondaryContainer = PaleGreen,
    tertiary = WarmGrayMid,
    background = DarkBg,
    onBackground = PaleGreen,
    surface = DarkSurface,
    onSurface = White,
    surfaceVariant = DarkSurfaceAlt,
    onSurfaceVariant = WarmGrayMid,
    error = ColorErrorDark,
    outline = WarmGray
)

@Composable
fun ReBuildKZTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content
    )
}
