package com.josemartinez.tokiro.presentation.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightModeColorScheme = lightColorScheme(
    primary = TokiroRed,
    onPrimary = TokiroWhite,
    secondary = LightModeSecondaryText,
    onSecondary = TokiroWhite,
    background = LightModeBackground,
    onBackground = LightModePrimaryText,
    surface = LightModeSurface,
    onSurface = LightModePrimaryText,
    surfaceVariant = LightModeBackground,
    onSurfaceVariant = LightModeSecondaryText,
    outlineVariant = LightModeDivider
)

private val DarkModeColorScheme = darkColorScheme(
    primary = DarkModeAccent,
    onPrimary = DarkModeBackground,
    secondary = DarkModeSecondaryText,
    onSecondary = DarkModeBackground,
    background = DarkModeBackground,
    onBackground = DarkModePrimaryText,
    surface = DarkModeSurface,
    onSurface = DarkModePrimaryText,
    surfaceVariant = DarkModeBackground,
    onSurfaceVariant = DarkModeSecondaryText,
    outlineVariant = DarkModeDivider
)

@Composable
fun TokiroTheme(
    darkMode: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkMode) {
        DarkModeColorScheme
    } else {
        LightModeColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = TokiroTypography(),
        content = content
    )
}