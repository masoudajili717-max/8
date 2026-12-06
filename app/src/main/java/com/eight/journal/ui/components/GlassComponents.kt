package com.eight.journal.ui.components

import androidx.compose.animation.animateFloatAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clip
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.drawscope.drawRect
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eight.journal.ui.theme.GlassBorderColor
import com.eight.journal.ui.theme.GlassCardShape
import com.eight.journal.ui.theme.GlassSurfaceColor
import com.eight.journal.ui.theme.EightColors
import com.eight.journal.ui.theme.isDarkTheme
import io.github.feice11.mochi.Mochi
import io.github.feice11.mochi.MochiTheme
import io.github.feice11.mochi.rememberMochiTheme

// Glass Card using Mochi Compose with fallback
@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    elevation: Float = 4f,
    shape: androidx.compose.ui.graphics.Shape = GlassCardShape,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()
    val mochiTheme = rememberMochiTheme()

    // Use Mochi's glass surface on supported APIs
    Mochi(
        theme = mochiTheme,
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .shadow(elevation.dp, shape = shape),
        onClick = onClick
    ) {
        content()
    }
}

// Fallback glass card without Mochi (for API < 33 or when Mochi fails)
@Composable
fun FallbackGlassCard(
    modifier: Modifier = Modifier,
    elevation: Float = 4f,
    shape: androidx.compose.ui.graphics.Shape = GlassCardShape,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    val surfaceColor = GlassSurfaceColor(isDark)
    val borderColor = GlassBorderColor(isDark)

    androidx.compose.material3.Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .shadow(elevation.dp, shape = shape),
        color = surfaceColor,
        shape = shape,
        border = androidx.compose.ui.graphics.BorderStroke(1.dp, borderColor),
        tonalElevation = 0.dp,
        onClick = onClick
    ) {
        content()
    }
}

// Glass Bottom Navigation Bar
@Composable
fun GlassBottomNav(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()
    val surfaceColor = GlassSurfaceColor(isDark)
    val borderColor = GlassBorderColor(isDark)

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .background(surfaceColor)
            .border(1.dp, borderColor, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
            .shadow(8.dp, RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
    ) {
        content()
    }
}

// Glass Dialog
@Composable
fun GlassDialog(
    onDismissRequest: () -> Unit,
    title: String? = null,
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()
    val surfaceColor = GlassSurfaceColor(isDark)
    val borderColor = GlassBorderColor(isDark)

    androidx.compose.material3.Dialog(
        onDismissRequest = onDismissRequest,
        properties = androidx.compose.material3.DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp)
                .background(surfaceColor)
                .clip(RoundedCornerShape(24.dp))
                .border(1.dp, borderColor, RoundedCornerShape(24.dp))
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                title?.let {
                    Text(
                        text = it,
                        style = androidx.compose.material3.Typography(titleLarge),
                        color = EightColors().onSurface
                    )
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(16.dp))
                }
                content()
            }
        }
    }
}

// Glass Surface for general use
@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    elevation: Float = 0f,
    shape: androidx.compose.ui.graphics.Shape = RoundedCornerShape(16.dp),
    content: @Composable () -> Unit
) {
    val isDark = isDarkTheme()
    val surfaceColor = GlassSurfaceColor(isDark)
    val borderColor = GlassBorderColor(isDark)

    androidx.compose.material3.Surface(
        modifier = modifier.clip(shape),
        color = surfaceColor,
        shape = shape,
        border = if (elevation > 0) androidx.compose.ui.graphics.BorderStroke(1.dp, borderColor) else null,
        tonalElevation = elevation
    ) {
        content()
    }
}

// Glyph "8" Icon - Custom vector, not text
@Composable
fun Glyph8Icon(
    modifier: Modifier = Modifier.size(48.dp),
    color: Color = EightColors().primary,
    animated: Boolean = false
) {
    val scale by remember { mutableStateOf(1f) }
    val rotation by remember { mutableStateOf(0f) }

    if (animated) {
        // Animation handled by parent
    }

    androidx.compose.ui.graphics.vector.ImageVector.Builder(
        name = "Glyph8",
        defaultWidth = 48,
        defaultHeight = 48,
        viewportWidth = 48f,
        viewportHeight = 48f
    ).apply {
        // Custom vector path for glyph "8" - metallic silver glass style
        // Outer loop
        moveTo(24f, 8f)
        curveTo(24f, 8f, 14f, 8f, 14f, 18f)
        curveTo(14f, 28f, 24f, 28f, 24f, 28f)
        curveTo(24f, 28f, 34f, 28f, 34f, 18f)
        curveTo(34f, 8f, 24f, 8f, 24f, 8f)
        close()

        // Inner loop top
        moveTo(24f, 12f)
        curveTo(24f, 12f, 18f, 12f, 18f, 17f)
        curveTo(18f, 22f, 24f, 22f, 24f, 22f)
        curveTo(24f, 22f, 30f, 22f, 30f, 17f)
        curveTo(30f, 12f, 24f, 12f, 24f, 12f)
        close()

        // Inner loop bottom
        moveTo(24f, 26f)
        curveTo(24f, 26f, 18f, 26f, 18f, 31f)
        curveTo(18f, 36f, 24f, 36f, 24f, 36f)
        curveTo(24f, 36f, 30f, 36f, 30f, 31f)
        curveTo(30f, 26f, 24f, 26f, 24f, 26f)
        close()
    }.build().let { icon ->
        Icon(
            imageVector = icon,
            contentDescription = "8",
            modifier = modifier
                .graphicsLayer {
                    scaleX = scale
                    scaleY = scale
                    this.rotation = rotation
                },
            tint = color
        )
    }
}

// Animated Number for P&L counters
@Composable
fun AnimatedNumber(
    value: Double,
    modifier: Modifier = Modifier,
    style: androidx.compose.ui.text.TextStyle = androidx.compose.material3.Typography(headlineMedium),
    color: Color = EightColors().onSurface,
    prefix: String = "",
    suffix: String = "",
    decimals: Int = 2
) {
    val animatedValue by animateFloatAsState(
        targetValue = value.toFloat(),
        animationSpec = spring(dampingRatio = 0.8, stiffness = 200)
    )

    val formatted = remember(animatedValue) {
        val absValue = Math.abs(animatedValue)
        val formattedValue = if (decimals > 0) {
            "%,.${decimals}f".format(absValue)
        } else {
            "%,.0f".format(absValue)
        }
        val sign = if (value >= 0) "+" else "-"
        "$prefix$sign$formattedValue$suffix"
    }

    Text(
        text = formatted,
        style = style,
        color = color,
        modifier = modifier
    )
}

// Animated P&L with color coding
@Composable
fun AnimatedPnL(
    value: Double,
    modifier: Modifier = Modifier,
    style: androidx.compose.ui.text.TextStyle = androidx.compose.material3.Typography(headlineMedium),
    showSign: Boolean = true
) {
    val isDark = isDarkTheme()
    val profitColor = if (isDark) com.eight.journal.ui.theme.ProfitColorDark else com.eight.journal.ui.theme.ProfitColor
    val lossColor = if (isDark) com.eight.journal.ui.theme.LossColorDark else com.eight.journal.ui.theme.LossColor

    val color = if (value > 0) profitColor else if (value < 0) lossColor else EightColors().onSurfaceVariant

    AnimatedNumber(
        value = value,
        modifier = modifier,
        style = style,
        color = color,
        prefix = if (showSign) "" else "",
        decimals = 2
    )
}

// Stat Card for dashboard
@Composable
fun StatCard(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector? = null,
    trend: Double? = null,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    val isDark = isDarkTheme()
    val colors = EightColors()

    GlassCard(
        modifier = modifier
            .fillMaxWidth()
            .height(100.dp)
            .padding(16.dp),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                verticalArrangement = androidx.compose.foundation.layout.Arrangement.Center,
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = title,
                    style = androidx.compose.material3.Typography(labelMedium),
                    color = colors.onSurfaceVariant
                )
                androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = value,
                    style = androidx.compose.material3.Typography(headlineSmall),
                    color = colors.onSurface
                )
                trend?.let { t ->
                    androidx.compose.foundation.layout.Spacer(modifier = Modifier.height(4.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = if (t >= 0) androidx.compose.material.icons.filled.TrendingUp else androidx.compose.material.icons.filled.TrendingDown,
                            contentDescription = "",
                            tint = if (t >= 0) com.eight.journal.ui.theme.ProfitColor else com.eight.journal.ui.theme.LossColor,
                            modifier = Modifier.size(14.dp)
                        )
                        androidx.compose.foundation.layout.Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${if (t >= 0) "+" else ""}%,.1f%%".format(t),
                            style = androidx.compose.material3.Typography(labelSmall),
                            color = if (t >= 0) com.eight.journal.ui.theme.ProfitColor else com.eight.journal.ui.theme.LossColor
                        )
                    }
                }
            }
            icon?.let {
                Icon(
                    imageVector = it,
                    contentDescription = "",
                    tint = colors.primary,
                    modifier = Modifier.size(32.dp)
                )
            }
        }
    }
}