package com.afonsomarques.myrefritech.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import kotlin.math.sin

private data class Snowflake(
    val horizontalPosition: Float,
    val verticalPosition: Float,
    val radiusDp: Float,
    val speed: Float,
    val phase: Float,
    val driftDp: Float
)

@Composable
fun SnowfallBackground(
    content: @Composable BoxScope.() -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val flakes = remember {
        List(30) { index ->
            Snowflake(
                horizontalPosition = (index * 0.381f) % 1f,
                verticalPosition = (index * 0.173f) % 1f,
                radiusDp = 1.2f + (index % 3) * 0.55f,
                speed = 0.45f + (index % 5) * 0.09f,
                phase = index * 0.7f,
                driftDp = 6f + (index % 4) * 3f
            )
        }
    }
    val transition = rememberInfiniteTransition(label = "snowfall")
    val progress = transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = 16_000,
                easing = LinearEasing
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "snowfall progress"
    ).value
    val flakeColor = if (colorScheme.background.luminance() < 0.5f) {
        Color.White.copy(alpha = 0.15f)
    } else {
        Color(0xFF78909C).copy(alpha = 0.20f)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            drawRect(color = colorScheme.background)

            flakes.forEach { flake ->
                val y = ((flake.verticalPosition + progress * flake.speed) % 1f) * size.height
                val x = flake.horizontalPosition * size.width +
                    sin(progress * 6.28f + flake.phase) * flake.driftDp * density

                drawCircle(
                    color = flakeColor,
                    radius = flake.radiusDp * density,
                    center = Offset(x, y)
                )
            }
        }

        content()
    }
}
