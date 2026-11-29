package com.vkmint.common.util

import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.view.MotionEvent
import android.view.View
import androidx.dynamicanimation.animation.DynamicAnimation
import androidx.dynamicanimation.animation.SpringAnimation
import androidx.dynamicanimation.animation.SpringForce

/**
 * Material 3 Expressive motion physics helpers backed by damped SpringAnimation
 * with automatic fallback when system animators are disabled (Reduced Motion).
 */
object M3EMotionHelper {
    const val SPATIAL_STIFFNESS: Float = 700f
    const val SPATIAL_DAMPING_RATIO: Float = 0.75f
    const val EFFECTS_STIFFNESS: Float = 800f
    const val EFFECTS_DAMPING_RATIO: Float = SpringForce.DAMPING_RATIO_NO_BOUNCY

    fun areAnimatorsEnabled(): Boolean = ValueAnimator.areAnimatorsEnabled()

    fun createSpatialSpring(finalPosition: Float): SpringForce =
        SpringForce(finalPosition)
            .setStiffness(SPATIAL_STIFFNESS)
            .setDampingRatio(SPATIAL_DAMPING_RATIO)

    fun createEffectsSpring(finalPosition: Float): SpringForce =
        SpringForce(finalPosition)
            .setStiffness(EFFECTS_STIFFNESS)
            .setDampingRatio(EFFECTS_DAMPING_RATIO)

    fun springTo(
        view: View,
        property: DynamicAnimation.ViewProperty,
        finalValue: Float,
        spatial: Boolean = true
    ): SpringAnimation? {
        if (!areAnimatorsEnabled()) {
            property.setValue(view, finalValue)
            return null
        }
        return SpringAnimation(view, property).apply {
            spring = if (spatial) createSpatialSpring(finalValue) else createEffectsSpring(finalValue)
            start()
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    fun attachExpressivePressSpring(view: View, pressedScale: Float = 0.96f) {
        view.setOnTouchListener { v, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    springTo(v, DynamicAnimation.SCALE_X, pressedScale, spatial = true)
                    springTo(v, DynamicAnimation.SCALE_Y, pressedScale, spatial = true)
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    springTo(v, DynamicAnimation.SCALE_X, 1f, spatial = true)
                    springTo(v, DynamicAnimation.SCALE_Y, 1f, spatial = true)
                }
            }
            false
        }
    }
}
