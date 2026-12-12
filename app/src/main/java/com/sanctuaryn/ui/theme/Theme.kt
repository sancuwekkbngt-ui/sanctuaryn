package com.sanctuaryn.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Red = Color(0xFFFF2438)
private val Background = Color(0xFF090A0D)
private val Surface = Color(0xFF15171D)
private val Text = Color(0xFFF4F4F6)

@Composable
fun SanctuarynTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Red,
            onPrimary = Color.White,
            background = Background,
            onBackground = Text,
            surface = Surface,
            onSurface = Text,
            secondary = Color(0xFFFF6472)
        ),
        content = content
    )
}
