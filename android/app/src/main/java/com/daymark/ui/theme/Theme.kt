package com.daymark.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = AppleAccent,
    onPrimary = AppleAccentOn,
    primaryContainer = AppleAccent.copy(alpha = 0.12f),
    onPrimaryContainer = AppleAccent,

    secondary = AppleFg2,
    onSecondary = Color.White,

    background = AppleSurface,
    onBackground = AppleFg,

    surface = AppleBg,
    onSurface = AppleFg,
    surfaceVariant = AppleSurfaceWarm,
    onSurfaceVariant = AppleFg2,

    outline = AppleBorder,
    outlineVariant = AppleBorderSoft,

    error = AppleDanger,
    onError = Color.White,
)

private val DarkColorScheme = darkColorScheme(
    primary = DarkAccent,
    onPrimary = Color.White,
    primaryContainer = DarkAccent.copy(alpha = 0.20f),
    onPrimaryContainer = DarkAccent,

    secondary = DarkFg2,
    onSecondary = Color.Black,

    background = DarkSurface,
    onBackground = DarkFg,

    surface = DarkBg,
    onSurface = DarkFg,
    surfaceVariant = DarkSurfaceWarm,
    onSurfaceVariant = DarkFg2,

    outline = DarkBorder,
    outlineVariant = DarkBorderSoft,

    error = DarkDanger,
    onError = Color.White,
)

@Composable
fun DayMarkTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography = AppleTypography,
        content = content
    )
}
