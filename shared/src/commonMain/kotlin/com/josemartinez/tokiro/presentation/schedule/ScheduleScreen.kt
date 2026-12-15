package com.josemartinez.tokiro.presentation.schedule

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.stringResource
import tokiro.shared.generated.resources.Res
import tokiro.shared.generated.resources.nav_schedule

@Composable
fun ScheduleScreen() {
    Text(stringResource(Res.string.nav_schedule))
}