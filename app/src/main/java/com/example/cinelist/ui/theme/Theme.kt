package com.example.cinelist.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = Black,
    onPrimary = White,
    primaryContainer = Black,
    onPrimaryContainer = White,
    secondary = DarkGray,
    onSecondary = White,
    secondaryContainer = LightGrayCard,
    onSecondaryContainer = Black,
    tertiary = MediumGray,
    onTertiary = White,
    background = White,
    onBackground = Black,
    surface = White,
    onSurface = Black,
    surfaceVariant = LightGrayCard,
    onSurfaceVariant = DarkGray,
    surfaceContainerLowest = White,
    surfaceContainerLow = White,
    surfaceContainer = LightGrayCard,
    surfaceContainerHigh = LightGrayCard,
    surfaceContainerHighest = LightGrayCard,
    outline = MediumGray
)

@Composable
fun CinelistTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
