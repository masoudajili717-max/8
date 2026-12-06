package com.eight.journal.ui.theme

import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// G2 Continuous corners (iOS-style) - using 28dp for cards, 16dp for buttons, etc.
val EightShapes = Shapes(
    extraSmall = androidx.compose.foundation.shape.RoundedCornerShape(4.dp),
    small = androidx.compose.foundation.shape.RoundedCornerShape(8.dp),
    medium = androidx.compose.foundation.shape.RoundedCornerShape(12.dp),
    large = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
    extraLarge = androidx.compose.foundation.shape.RoundedCornerShape(28.dp)
)

// For glass cards - continuous corners
val GlassCardShape = androidx.compose.foundation.shape.RoundedCornerShape(28.dp)
val GlassBottomNavShape = androidx.compose.foundation.shape.RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp)
val GlassDialogShape = androidx.compose.foundation.shape.RoundedCornerShape(24.dp)