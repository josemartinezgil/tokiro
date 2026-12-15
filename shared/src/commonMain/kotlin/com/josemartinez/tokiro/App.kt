package com.josemartinez.tokiro

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.josemartinez.tokiro.presentation.theme.TokiroTheme

@Composable
@Preview
fun App() {
    TokiroTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "tokiro.",
                    style = MaterialTheme.typography.headlineLarge
                )

                Text(
                    text = "Tu tiempo. Tu ritmo.",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}