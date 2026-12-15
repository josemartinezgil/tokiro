package com.josemartinez.tokiro

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.josemartinez.tokiro.presentation.components.TokiroLogo
import com.josemartinez.tokiro.presentation.theme.LightModeHeader
import com.josemartinez.tokiro.presentation.theme.TokiroTheme

@Composable
@Preview
fun App() {
    TokiroTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .background(LightModeHeader)
                        .padding(24.dp)
                ) {
                    TokiroLogo()
                }
            }
        }
    }
}