package com.example.travelkz.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import com.example.travelkz.domain.model.AppLanguage
import com.example.travelkz.ui.l10n.AppStrings
import com.example.travelkz.ui.l10n.LocalAppLanguage
import com.example.travelkz.ui.l10n.LocalStrings
import androidx.compose.runtime.CompositionLocalProvider

enum class ThemeMode { LIGHT, DARK, SYSTEM }

private val LightColors = lightColorScheme(
    primary = TealPrimary,
    onPrimary = White,
    primaryContainer = SkyLight,
    onPrimaryContainer = TealDeep,
    secondary = Gold,
    onSecondary = Ink,
    secondaryContainer = GoldSoft,
    onSecondaryContainer = Ink,
    tertiary = TealSoft,
    background = SkyMist,
    onBackground = Ink,
    surface = White,
    onSurface = Ink,
    surfaceVariant = SkyLight,
    onSurfaceVariant = TextSecondary,
    outline = CardStroke,
    error = ErrorRed,
    onError = White
)

private val DarkColors = darkColorScheme(
    primary = CategoryTeal,
    onPrimary = TealDeep,
    primaryContainer = DarkCard,
    onPrimaryContainer = DarkOn,
    secondary = Gold,
    onSecondary = TealDeep,
    secondaryContainer = DarkSurface,
    onSecondaryContainer = GoldSoft,
    tertiary = CategorySky,
    background = DarkBackground,
    onBackground = DarkOn,
    surface = DarkSurface,
    onSurface = DarkOn,
    surfaceVariant = DarkCard,
    onSurfaceVariant = DarkSecondary,
    outline = TealPrimary,
    error = ErrorRed,
    onError = White
)

@Composable
fun TravelKZTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    language: AppLanguage = AppLanguage.KK,
    content: @Composable () -> Unit
) {
    val dark = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val colors = if (dark) DarkColors else LightColors
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = TealDark.toArgb()
            window.navigationBarColor = TealDark.toArgb()
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = false
            controller.isAppearanceLightNavigationBars = false
        }
    }
    CompositionLocalProvider(
        LocalAppLanguage provides language,
        LocalStrings provides AppStrings.forLanguage(language)
    ) {
        MaterialTheme(
            colorScheme = colors,
            typography = TravelKZTypography,
            shapes = TravelKZShapes,
            content = content
        )
    }
}
