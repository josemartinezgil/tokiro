package com.josemartinez.tokiro

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import com.josemartinez.tokiro.presentation.components.TokiroAppIcon

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Tokiro",
        icon = TokiroAppIcon()
    ) {
        App()
    }
}
