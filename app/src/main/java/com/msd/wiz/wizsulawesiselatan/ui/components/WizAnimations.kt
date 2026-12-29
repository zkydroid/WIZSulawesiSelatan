package com.msd.wiz.wizsulawesiselatan.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer
import kotlinx.coroutines.launch

/**
 * Ultra-performance GPU-accelerated entrance animation for list items.
 * Animates initial items smoothly, while subsequent items render instantly
 * during fast fling/scrolling to guarantee 120Hz silky-smooth refresh rate.
 */
fun Modifier.wizSmoothItemEntrance(
    index: Int,
    durationMillis: Int = 220,
    maxStaggerItems: Int = 5
): Modifier = composed {
    if (index > maxStaggerItems) {
        return@composed this
    }

    val alpha = remember { Animatable(0f) }
    val offsetY = remember { Animatable(16f) }

    LaunchedEffect(Unit) {
        val delayMs = (index * 25).toLong()
        val spec = tween<Float>(
            durationMillis = durationMillis,
            delayMillis = delayMs.toInt(),
            easing = FastOutSlowInEasing
        )
        launch { alpha.animateTo(1f, spec) }
        launch { offsetY.animateTo(0f, spec) }
    }

    this.graphicsLayer {
        this.alpha = alpha.value
        this.translationY = offsetY.value
    }
}
