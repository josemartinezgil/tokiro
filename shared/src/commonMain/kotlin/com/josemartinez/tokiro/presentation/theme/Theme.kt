package com.josemartinez.tokiro.presentation.theme

import androidx.compose.material3.MaterialTheme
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

@Composable
fun TokiroTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightModeColorScheme,
        content = content
    )
}