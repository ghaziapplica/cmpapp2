package com.topgdev.cmpapp2

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "CMPapp2",
    ) {
        App()
    }
}