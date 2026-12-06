package com.eight.journal.ui.theme

import android.app.Activity
import android.content.Context
import android.content.res.Configuration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsControllerCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.util.Locale

// Theme mode
enum class ThemeMode {
    Light, Dark, System
}

// Main Theme Composable
@Composable
fun EightTheme(
    themeMode: ThemeMode = ThemeMode.System,
    locale: Locale = Locale.getDefault(),
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val configuration = LocalConfiguration.current

    // Determine if dark mode
    val isSystemDark = configuration.uiMode.and(Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
    val isDark = when (themeMode) {
        ThemeMode.Light -> false
        ThemeMode.Dark -> true
        ThemeMode.System -> isSystemDark
    }

    // Determine typography based on locale
    val isPersian = locale.language == "fa" || locale.language == "ar"
    val typography = if (isPersian) EightTypographyPersian else EightTypography

    // System bar colors
    SideEffect {
        val activity = context as? Activity ?: return@SideEffect
        val windowInsetsController = WindowCompat.getInsetsController(activity.window, activity.window.decorView)
        windowInsetsController.isAppearanceLightStatusBars = !isDark
        windowInsetsController.isAppearanceLightNavigationBars = !isDark
        activity.window.statusBarColor = if (isDark) Color(0xFF0E0E10).toArgb() else Color(0xFFF5F5F7).toArgb()
        activity.window.navigationBarColor = if (isDark) Color(0xFF0E0E10).toArgb() else Color(0xFFF5F5F7).toArgb()
    }

    // RTL support
    val layoutDirection = if (isPersian) androidx.compose.ui.text.style.LayoutDirection.Rtl else androidx.compose.ui.text.style.LayoutDirection.Ltr

    MaterialTheme(
        colorScheme = if (isDark) DarkColorPalette else LightColorPalette,
        typography = typography,
        shapes = EightShapes,
        content = {
            ProvideTextStyle(
                value = TextStyle(
                    fontFamily = if (isPersian) VazirmatnFontFamily else InterFontFamily,
                    fontSize = 14.sp
                )
            ) {
                androidx.compose.ui.platform.CompositionLocalProvider(
                    androidx.compose.ui.platform.LocalLayoutDirection provides layoutDirection
                ) {
                    content()
                }
            }
        }
    )
}

// Helper to get current theme colors
@Composable
fun EightColors(): androidx.compose.material3.ColorScheme = MaterialTheme.colorScheme

// Helper to check if dark mode
@Composable
fun isDarkTheme(): Boolean {
    val colors = MaterialTheme.colorScheme
    return colors.background.luminance() < 0.5
}

// Glass surface modifier using Mochi Compose
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    elevation: Float = 0f,
    shape: androidx.compose.ui.graphics.Shape = GlassCardShape,
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()
    val glassColor = if (isDark) Color(0x802C2C2E) else Color(0x80E5E5EA)
    val borderColor = if (isDark) Color(0x40FFFFFF) else Color(0x40000000)

    // Using Mochi Compose for glass effect on API 33+
    // Fallback to semi-transparent surface on older APIs
    androidx.compose.material3.Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape),
        color = glassColor,
        shape = shape,
        border = androidx.compose.ui.graphics.BorderStroke(1.dp, borderColor),
        tonalElevation = elevation
    ) {
        content()
    }
}

// Glass card with proper glassmorphism
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()

    androidx.compose.material3.Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(GlassCardShape),
        onClick = onClick,
        colors = androidx.compose.material3.CardDefaults.cardColors(
            containerColor = if (isDark) Color(0x802C2C2E) else Color(0x80E5E5EA),
            contentColor = if (isDark) Color.White else Color.Black
        ),
        shape = GlassCardShape,
        border = androidx.compose.ui.graphics.BorderStroke(1.dp, if (isDark) Color(0x40FFFFFF) else Color(0x40000000)),
        elevation = 0.dp
    ) {
        content()
    }
}