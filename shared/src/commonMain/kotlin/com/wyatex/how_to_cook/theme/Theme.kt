package com.wyatex.how_to_cook.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.graphics.Color

data class ThemeSettings(
    val primaryColor: Color = SakuraPink,
    val isDarkMode: Boolean = false
)

val LocalThemeSettings = compositionLocalOf { mutableStateOf(ThemeSettings()) }

private val LightColorScheme = lightColorScheme(
    primary = SakuraPink,
    primaryContainer = SoftYellow,
    secondary = SoftBlue,
    background = WhiteSoft,
    surface = WhiteSoft,
    onPrimary = Color.White,
    onBackground = TextDark,
    onSurface = TextDark
)

private val DarkColorScheme = darkColorScheme(
    primary = SakuraPinkDark,
    primaryContainer = Color(0xFF4A4A4A),
    secondary = SoftBlue,
    background = DarkBackground,
    surface = DarkBackground,
    onPrimary = Color.White,
    onBackground = TextLight,
    onSurface = TextLight
)

@Composable
fun AppTheme(
    settings: ThemeSettings = LocalThemeSettings.current.value,
    content: @Composable () -> Unit
) {
    val colorScheme = if (settings.isDarkMode) {
        DarkColorScheme.copy(
            primary = settings.primaryColor,
            primaryContainer = settings.primaryColor.copy(alpha = 0.3f),
            secondaryContainer = settings.primaryColor.copy(alpha = 0.4f),
            onSecondaryContainer = settings.primaryColor
        )
    } else {
        LightColorScheme.copy(
            primary = settings.primaryColor,
            primaryContainer = settings.primaryColor.copy(alpha = 0.2f),
            secondaryContainer = settings.primaryColor.copy(alpha = 0.3f)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        content = content
    )
}
