package com.example.ternakkuucp2.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val TernakColorScheme = lightColorScheme(

    primary = ForestGreen,

    onPrimary = White,

    primaryContainer = LightGreen,

    onPrimaryContainer = DarkGreen,

    secondary = LeafGreen,

    onSecondary = DarkGreen,

    background = CreamWhite,

    onBackground = DarkGreen,

    surface = Color.White,

    onSurface = DarkGreen,

    error = RedError
)

@Composable
fun TernakKuUCP2Theme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = TernakColorScheme,
        typography = Typography,
        content = content
    )
}