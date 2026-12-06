package com.eight.journal.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Light Theme Colors - Silver/Glass palette
private val LightColorPalette = androidx.compose.material3.lightColorPalette(
    primary = Color(0xFFC0C0C0),           // Silver primary
    onPrimary = Color(0xFF1C1C1E),         // Dark text on silver
    primaryContainer = Color(0xFFE8E8E8),  // Light silver container
    onPrimaryContainer = Color(0xFF1C1C1E),
    secondary = Color(0xFF8E8E93),         // Muted silver
    onSecondary = Color(0xFFF5F5F7),
    secondaryContainer = Color(0xFFE5E5EA),
    onSecondaryContainer = Color(0xFF1C1C1E),
    tertiary = Color(0xFF34C759),          // Profit green
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFE8F5E9),
    onTertiaryContainer = Color(0xFF1B5E20),
    error = Color(0xFFFF3B30),             // Loss red
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFEBEE),
    onErrorContainer = Color(0xFFB71C1C),
    background = Color(0xFFF5F5F7),        // Light background
    onBackground = Color(0xFF1C1C1E),
    surface = Color(0xFFE5E5EA),           // Glass surface base
    onSurface = Color(0xFF1C1C1E),
    surfaceVariant = Color(0xFFD1D1D6),
    onSurfaceVariant = Color(0xFF48484A),
    outline = Color(0xFF8E8E93),
    outlineVariant = Color(0xFFC6C6C8),
    shadow = Color(0x00000000),
    scrim = Color(0x00000000),
    inverseSurface = Color(0xFF2C2C2E),
    inverseOnSurface = Color(0xFFF5F5F7),
    inversePrimary = Color(0xFFB8B8C0)
)

// Dark Theme Colors - Metallic Silver/Glass palette (NOT pure black)
private val DarkColorPalette = androidx.compose.material3.darkColorPalette(
    primary = Color(0xFFE0E0E8),           // Metallic silver primary
    onPrimary = Color(0xFF0E0E10),
    primaryContainer = Color(0xFFB8B8C0),  // Darker silver container
    onPrimaryContainer = Color(0xFF0E0E10),
    secondary = Color(0xFFAEAEB2),         // Muted metallic
    onSecondary = Color(0xFF0E0E10),
    secondaryContainer = Color(0xFF2C2C2E), // Glass surface base
    onSecondaryContainer = Color(0xFFF5F5F7),
    tertiary = Color(0xFF30D158),          // Profit green (brighter for dark)
    onTertiary = Color(0xFF0E0E10),
    tertiaryContainer = Color(0xFF1B5E20),
    onTertiaryContainer = Color(0xFFE8F5E9),
    error = Color(0xFFFF453A),             // Loss red (brighter for dark)
    onError = Color(0xFF0E0E10),
    errorContainer = Color(0xFF3D0D0D),
    onErrorContainer = Color(0xFFFFEBEE),
    background = Color(0xFF0E0E10),        // Dark background - not pure black
    onBackground = Color(0xFFF5F5F7),
    surface = Color(0xFF1C1C1E),           // Glass surface base
    onSurface = Color(0xFFF5F5F7),
    surfaceVariant = Color(0xFF2C2C2E),
    onSurfaceVariant = Color(0xFFF5F5F7),
    outline = Color(0xFF5C5C5E),
    outlineVariant = Color(0xFF48484A),
    shadow = Color(0x00000000),
    scrim = Color(0x00000000),
    inverseSurface = Color(0xFFF5F5F7),
    inverseOnSurface = Color(0xFF1C1C1E),
    inversePrimary = Color(0xFFC0C0C0)
)

@Composable
fun EightColorPalette(
    isDark: Boolean,
    content: @Composable (colors: androidx.compose.material3.ColorScheme) -> Unit
) {
    val colors = if (isDark) DarkColorPalette else LightColorPalette
    MaterialTheme.colorScheme = colors
    content(colors)
}

// Semantic colors for trading
val ProfitColor = Color(0xFF34C759)
val LossColor = Color(0xFFFF3B30)
val ProfitColorDark = Color(0xFF30D158)
val LossColorDark = Color(0xFFFF453A)

// Glass surface colors (semi-transparent)
@Composable
fun GlassSurfaceColor(isDark: Boolean): Color {
    return if (isDark) Color(0x802C2C2E) else Color(0x80E5E5EA)
}

@Composable
fun GlassBorderColor(isDark: Boolean): Color {
    return if (isDark) Color(0x40FFFFFF) else Color(0x40000000)
}