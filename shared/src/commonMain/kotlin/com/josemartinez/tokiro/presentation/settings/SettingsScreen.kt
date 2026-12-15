package com.josemartinez.tokiro.presentation.settings

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import tokiro.shared.generated.resources.Res
import tokiro.shared.generated.resources.nav_settings

@Composable
fun SettingsScreen() {
    Text(stringResource(Res.string.nav_settings))
}