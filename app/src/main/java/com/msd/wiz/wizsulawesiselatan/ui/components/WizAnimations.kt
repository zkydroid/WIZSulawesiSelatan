package com.msd.wiz.wizsulawesiselatan.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Measurable
import androidx.compose.ui.layout.MeasureResult
import androidx.compose.ui.layout.MeasureScope
import androidx.compose.ui.node.LayoutModifierNode
import androidx.compose.ui.node.ModifierNodeElement
import androidx.compose.ui.platform.InspectorInfo
import androidx.compose.ui.unit.Constraints
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

/**
 * High-performance GPU-accelerated entrance animation implemented with Modifier.Node.
 * Avoids Modifier.composed / remember / LaunchedEffect overhead in LazyColumn items
 * and updates alpha/translationY strictly inside the graphics layer placement phase.
 */
fun Modifier.wizSmoothItemEntrance(
    index: Int,
    durationMillis: Int = 220,
    maxStaggerItems: Int = 5
): Modifier {
    if (index > maxStaggerItems) {
        return this
    }
    return this then SmoothItemEntranceElement(
        index = index,
        durationMillis = durationMillis
    )
}

private data class SmoothItemEntranceElement(
    val index: Int,
    val durationMillis: Int
) : ModifierNodeElement<SmoothItemEntranceNode>() {
    override fun create() = SmoothItemEntranceNode(
        index = index,
        durationMillis = durationMillis
    )

    override fun update(node: SmoothItemEntranceNode) {
        node.index = index
        node.durationMillis = durationMillis
    }

    override fun InspectorInfo.inspectableProperties() {
        name = "wizSmoothItemEntrance"
        properties["index"] = index
        properties["durationMillis"] = durationMillis
    }
}

private class SmoothItemEntranceNode(
    var index: Int,
    var durationMillis: Int
) : Modifier.Node(), LayoutModifierNode {
    private val alpha = Animatable(0f)
    private val offsetY = Animatable(16f)
    private var animationJob: Job? = null
    private var hasAnimated = false

    override fun onAttach() {
        if (hasAnimated) return
        hasAnimated = true
        val delayMs = (index * 25).coerceAtMost(150)
        val spec = tween<Float>(
            durationMillis = durationMillis,
            delayMillis = delayMs,
            easing = FastOutSlowInEasing
        )
        animationJob?.cancel()
        animationJob = coroutineScope.launch {
            launch { alpha.animateTo(1f, spec) }
            launch { offsetY.animateTo(0f, spec) }
        }
    }

    override fun onReset() {
        animationJob?.cancel()
        animationJob = null
        hasAnimated = false
    }

    override fun MeasureScope.measure(
        measurable: Measurable,
        constraints: Constraints
    ): MeasureResult {
        val placeable = measurable.measure(constraints)
        return layout(placeable.width, placeable.height) {
            placeable.placeWithLayer(0, 0) {
                this.alpha = this@SmoothItemEntranceNode.alpha.value
                this.translationY = this@SmoothItemEntranceNode.offsetY.value
            }
        }
    }
}
