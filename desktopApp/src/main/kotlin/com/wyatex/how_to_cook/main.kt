package com.wyatex.how_to_cook

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "HowToCook",
    ) {
        App()
    }
}