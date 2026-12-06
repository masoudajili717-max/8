package com.eight.journal.ui.splash

import androidx.compose.animation.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.eight.journal.ui.components.Glyph8Icon
import com.eight.journal.ui.theme.EightColors
import com.eight.journal.ui.theme.EightTypography
import com.eight.journal.ui.theme.isDarkTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    modifier: Modifier = Modifier,
    onNavigateToHome: () -> Unit
) {
    val scale by animateFloatAsState(
        targetValue = 1f,
        animationSpec = spring(dampingRatio = 0.6, stiffness = 150)
    )
    val rotation by animateFloatAsState(
        targetValue = 0f,
        animationSpec = tween(durationMillis = 800, easing = { it * it * it })
    )
    val opacity by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 600)
    )
    val shimmer by animateFloatAsState(
        targetValue = 1f,
        animationSpec = tween(durationMillis = 1200, delayMillis = 300)
    )

    val isDark = isDarkTheme()
    val colors = EightColors()

    LaunchedEffect(Unit) {
        delay(2000)
        onNavigateToHome()
    }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Animated Glyph "8"
            Glyph8Icon(
                modifier = Modifier
                    .size(120.dp)
                    .graphicsLayer {
                        scaleX = scale
                        scaleY = scale
                        this.rotation = rotation * 360
                        this.alpha = opacity
                    },
                color = colors.primary,
                animated = true
            )

            // Shimmer effect overlay
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .graphicsLayer { alpha = shimmer * 0.3f }
                    .background(
                        androidx.compose.ui.graphics.Brush.horizontalGradient(
                            listOf(
                                colors.primary.copy(alpha = 0.0f),
                                colors.primary.copy(alpha = 0.3f),
                                colors.primary.copy(alpha = 0.0f)
                            )
                        )
                    )
            )

            // App name
            Text(
                text = stringResource(com.eight.journal.R.string.app_name),
                style = EightTypography.displayMedium,
                color = colors.primary.copy(alpha = opacity)
            )

            // Tagline
            Text(
                text = stringResource(com.eight.journal.R.string.splash_tagline),
                style = EightTypography.bodyLarge,
                color = colors.onSurfaceVariant.copy(alpha = opacity * 0.7f)
            )

            // Loading indicator
            androidx.compose.material3.CircularProgressIndicator(
                modifier = Modifier
                    .size(32.dp)
                    .padding(top = 16.dp)
                    .graphicsLayer { alpha = opacity },
                color = colors.primary,
                strokeWidth = 3.dp
            )
        }
    }
}