package com.example.reclaim.core.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ReclaimColorScheme = darkColorScheme(
    primary = Primary,
    onPrimary = Background,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = TextPrimary,

    secondary = Gold,
    onSecondary = Background,

    background = Background,
    onBackground = TextPrimary,

    surface = Surface,
    onSurface = TextPrimary,

    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = TextSecondary,

    error = Error,
    onError = Background
)

@Composable
fun ReclaimTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ReclaimColorScheme,
        typography = Typography,
        content = content
    )
}