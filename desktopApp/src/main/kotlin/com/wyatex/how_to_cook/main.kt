package com.wyatex.how_to_cook

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "HowToCook",
    ) {
        App(
            onThemeChange = { isDark ->
                // @todo windows下头顶原生的Windows标题栏没能成功变色
                window.rootPane.putClientProperty("jetbrains.awt.windowDarkAppearance", isDark)
                // Also setting it globally for components
                System.setProperty("apple.awt.application.appearance", if (isDark) "system" else "Light")
                javax.swing.SwingUtilities.updateComponentTreeUI(window)
            }
        )
    }
}