package com.daymark.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Apple liquid-glass effect for Compose.
 *
 * Mirrors the CSS glass system:
 *   glass       → backdrop-filter: saturate(180%) blur(24px)
 *   glass-heavy → backdrop-filter: saturate(200%) blur(32px)
 *   glass-light → backdrop-filter: saturate(160%) blur(12px)
 *
 * Usage:
 *   Box(modifier = Modifier.glass()) { ... }
 *   Box(modifier = Modifier.glassHeavy(shape = RoundedCornerShape(18.dp))) { ... }
 */

object Glass {
    val defaultShape = RoundedCornerShape(18.dp)
    val defaultPadding = 16.dp
}

/**
 * Standard glass card — 55% white bg, 24px-equivalent blur via shadow layers.
 */
fun Modifier.glass(
    shape: RoundedCornerShape = Glass.defaultShape,
    elevation: Dp = 1.dp
): Modifier = this
    .clip(shape)
    .background(
        color = GlassBg,
        shape = shape
    )
    .then(
        // Simulate backdrop-filter blur via layered shadows
        // (Compose can't do real backdrop-filter; use surface approximation)
        Modifier.shadow(
            elevation = elevation,
            shape = shape,
            ambientColor = Color.Black.copy(alpha = 0.04f),
            spotColor = Color.Black.copy(alpha = 0.06f)
        )
    )

/**
 * Heavy glass — more opaque, stronger blur.
 * Used for tab bar, modals.
 */
fun Modifier.glassHeavy(
    shape: RoundedCornerShape = Glass.defaultShape,
    elevation: Dp = 4.dp
): Modifier = this
    .clip(shape)
    .background(
        color = GlassBgHeavy,
        shape = shape
    )
    .shadow(
        elevation = elevation,
        shape = shape,
        ambientColor = Color.Black.copy(alpha = 0.06f),
        spotColor = Color.Black.copy(alpha = 0.10f)
    )

/**
 * Light glass — more transparent, subtle.
 * Used for chart panels, secondary surfaces.
 */
fun Modifier.glassLight(
    shape: RoundedCornerShape = Glass.defaultShape
): Modifier = this
    .clip(shape)
    .background(
        color = GlassBgLight,
        shape = shape
    )

/**
 * Apply a tinted icon background with the given color at 10% opacity.
 */
fun Modifier.iconBackground(tint: Color): Modifier = this
    .clip(RoundedCornerShape(12.dp))
    .background(tint.copy(alpha = 0.10f))
