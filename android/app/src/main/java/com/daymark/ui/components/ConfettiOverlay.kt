package com.daymark.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.random.Random

/**
 * Confetti celebration overlay — mirrors the HTML prototype's
 * 20-particle colored confetti burst animation.
 *
 * Usage:
 *   var showConfetti by remember { mutableStateOf(false) }
 *   if (showConfetti) {
 *       ConfettiOverlay(
 *           originX = centerX,
 *           originY = centerY,
 *           onFinished = { showConfetti = false }
 *       )
 *   }
 */
@Composable
fun ConfettiOverlay(
    originX: Float,
    originY: Float,
    particleCount: Int = 20,
    durationMs: Int = 1000,
    onFinished: () -> Unit = {}
) {
    val colors = listOf(
        Color(0xFF0071E3), // accent blue
        Color(0xFF34C759), // success green
        Color(0xFF5AC8FA), // water blue
        Color(0xFFFF9F0A), // warm orange
        Color(0xFFAF52DE), // purple
        Color(0xFFFF3B30), // red
    )

    // Generate stable random particles
    val particles = remember {
        val rng = Random(0) // seeded for stability
        List(particleCount) {
            Particle(
                color = colors[rng.nextInt(colors.size)],
                dx = (rng.nextFloat() - 0.5f) * 120f,
                dy = -(rng.nextFloat() * 80f + 20f),
                rotation = (rng.nextFloat() - 0.5f) * 720f,
                width = rng.nextFloat() * 5f + 3f,
                height = rng.nextFloat() * 5f + 3f,
            )
        }
    }

    val animProgress = remember { Animatable(0f) }

    LaunchedEffect(Unit) {
        animProgress.animateTo(
            targetValue = 1f,
            animationSpec = tween(
                durationMillis = durationMs,
                easing = FastOutSlowInEasing
            )
        )
        onFinished()
    }

    val progress = animProgress.value

    Canvas(modifier = Modifier.fillMaxSize()) {
        val origin = Offset(originX, originY)

        particles.forEach { p ->
            val alpha = (1f - progress).coerceIn(0f, 1f)
            val offsetX = p.dx * progress
            val offsetY = p.dy * progress
            val rot = p.rotation * progress

            val x = origin.x + offsetX
            val y = origin.y + offsetY

            rotate(degrees = rot, pivot = Offset(x, y)) {
                drawRect(
                    color = p.color.copy(alpha = alpha),
                    topLeft = Offset(x - p.width / 2, y - p.height / 2),
                    size = Size(p.width, p.height)
                )
            }
        }
    }
}

private data class Particle(
    val color: Color,
    val dx: Float,
    val dy: Float,
    val rotation: Float,
    val width: Float,
    val height: Float,
)
