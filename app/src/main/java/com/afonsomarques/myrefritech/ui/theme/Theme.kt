package com.afonsomarques.myrefritech.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density

private val DarkColorScheme = darkColorScheme(
    primary = BluePrimaryDark,
    onPrimary = Color(0xFF002F3B),
    primaryContainer = Color(0xFF004C5E),
    onPrimaryContainer = Color(0xFFC9F4FB),
    secondary = BlueSecondaryDark,
    onSecondary = Color(0xFF12303A),
    secondaryContainer = Color(0xFF254556),
    onSecondaryContainer = Color(0xFFD9F3FA),
    tertiary = BlueTertiaryDark,
    onTertiary = Color(0xFF003843),
    background = DarkBackground,
    onBackground = DarkOnSurface,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = Color(0xFFD4E7ED),
    surfaceContainer = Color(0xFF1B2B42),
    outline = DarkOutline,
    outlineVariant = Color(0xFF40586A),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

private val LightColorScheme = lightColorScheme(
    primary = BluePrimary,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFBDE7F5),
    onPrimaryContainer = Color(0xFF002C49),
    secondary = BlueSecondary,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFC9EDF7),
    onSecondaryContainer = Color(0xFF003443),
    tertiary = BlueTertiary,
    onTertiary = Color.White,
    background = LightBackground,
    onBackground = LightOnSurface,
    surface = LightSurface,
    onSurface = LightOnSurface,
    surfaceVariant = LightSurfaceVariant,
    onSurfaceVariant = Color(0xFF294755),
    surfaceContainer = Color(0xFFF0F6F8),
    outline = LightOutline,
    outlineVariant = Color(0xFFC6D9E0),
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

@Composable
fun MyRefriTechTheme(
    themePreference: ThemePreference = ThemePreference.SYSTEM,
    textScale: Float = 1f,
    content: @Composable () -> Unit
) {
    val systemDarkTheme = isSystemInDarkTheme()
    val darkTheme = when (themePreference) {
        ThemePreference.SYSTEM -> systemDarkTheme
        ThemePreference.LIGHT -> false
        ThemePreference.DARK -> true
    }
    val currentDensity = LocalDensity.current
    val scaledDensity = remember(currentDensity, textScale) {
        Density(
            density = currentDensity.density,
            fontScale = currentDensity.fontScale * textScale
        )
    }
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    CompositionLocalProvider(LocalDensity provides scaledDensity) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = AppShapes,
            content = content
        )
    }
}
