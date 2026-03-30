package com.aps.sipsenseai.core.extensions

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

/**
 * Applies a shimmer loading effect when is true.
 * When false, the modifier is a no-op — content renders normally.
 *
 * Usage:
 *   Text(
 *       text = if (isLoading) "" else userName,
 *       modifier = Modifier
 *           .fillMaxWidth(0.5f)
 *           .clip(RoundedCornerShape(4.dp))
 *           .shimmer(isLoading = isLoading)
 *   )
 */
fun Modifier.shimmer(
    isLoading: Boolean,
    shimmerColors: List<Color> = listOf(
        Color(0xFFF8F8F8),
        Color(0xFFEDEDED),
        Color(0xFFF8F8F8),
    ),
    durationMillis: Int = 1000,
    delayMillis: Int = 300,
): Modifier = composed {

    if (!isLoading) return@composed this

    val transition = rememberInfiniteTransition(label = "shimmer")

    val translateAnim by transition.animateFloat(
        initialValue = -200f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(
                durationMillis = durationMillis,
                easing = FastOutSlowInEasing,
                delayMillis = delayMillis
            ),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer_translate"
    )

    val brush = Brush.linearGradient(
        colors = shimmerColors,
        start = Offset(translateAnim, 0f),
        end = Offset(translateAnim + 200f, 0f)
    )

    drawWithContent {
        drawRect(brush = brush)
    }
}