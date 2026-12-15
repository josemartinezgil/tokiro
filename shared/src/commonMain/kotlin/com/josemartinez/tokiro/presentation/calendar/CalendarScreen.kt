package com.josemartinez.tokiro.presentation.calendar

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import tokiro.shared.generated.resources.Res
import tokiro.shared.generated.resources.nav_calendar

@Composable
fun CalendarScreen() {
    Text(stringResource(Res.string.nav_calendar))
}