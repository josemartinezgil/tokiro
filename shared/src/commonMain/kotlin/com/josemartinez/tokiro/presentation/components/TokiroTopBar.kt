package com.josemartinez.tokiro.presentation.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.josemartinez.tokiro.presentation.theme.DarkModeHeader
import com.josemartinez.tokiro.presentation.theme.LightModeHeader
import com.josemartinez.tokiro.presentation.theme.Dimensions

@Composable
fun TokiroTopBar(
    darkMode: Boolean
) {
    val headerColor = if (darkMode) {
        DarkModeHeader
    } else {
        LightModeHeader
    }

    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = headerColor
    ) {
        TokiroLogo(
            modifier = Modifier
                .statusBarsPadding()
                .padding(Dimensions.screenPadding)
        )
    }
}