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
 * Lightweight GPU-accelerated entrance animation for list items.
 * Uses graphicsLayer (alpha + translationY) so scrolling stays 60/120fps
 * without triggering extra measure/layout passes.
 */
fun Modifier.wizSmoothItemEntrance(
    index: Int,
    durationMillis: Int = 300,
    maxStaggerItems: Int = 6
): Modifier = composed {
    val alpha = remember { Animatable(0f) }
    val offsetY = remember { Animatable(24f) }

    LaunchedEffect(Unit) {
        val delayMs = (index.coerceAtMost(maxStaggerItems) * 35).toLong()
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
