package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ElegantGold,
    onPrimary = DeepMaroonDark,
    primaryContainer = DeepMaroon,
    onPrimaryContainer = SoftPink,
    secondary = ElegantGold,
    onSecondary = DeepMaroonDark,
    secondaryContainer = DarkSurfaceAccent,
    onSecondaryContainer = OnDarkSurfaceAccent,
    tertiary = SoftPink,
    onTertiary = DeepMaroon,
    background = DarkBackgroundAccent,
    onBackground = OnDarkSurfaceAccent,
    surface = DarkSurfaceAccent,
    onSurface = OnDarkSurfaceAccent,
    surfaceVariant = DeepMaroonDark,
    onSurfaceVariant = WarmBeige,
    outline = ElegantGold
)

private val LightColorScheme = lightColorScheme(
    primary = DeepMaroon,
    onPrimary = Color.White,
    primaryContainer = SoftPink,
    onPrimaryContainer = DeepMaroon,
    secondary = ElegantGold,
    onSecondary = TextPrimaryDark,
    secondaryContainer = WarmBeige,
    onSecondaryContainer = DeepMaroon,
    tertiary = ElegantGoldDark,
    onTertiary = Color.White,
    background = CreamWhite,
    onBackground = TextPrimaryDark,
    surface = Color.White,
    onSurface = TextPrimaryDark,
    surfaceVariant = SoftPinkLight,
    onSurfaceVariant = TextSecondaryDark,
    outline = WarmBeigeDark
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // We disable dynamicColor by default to maintain the brand colors (Maroon/Gold)
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
