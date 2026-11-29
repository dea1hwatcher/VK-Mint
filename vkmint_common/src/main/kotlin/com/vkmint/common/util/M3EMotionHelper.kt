package com.vkmint.common.util

import android.animation.ValueAnimator
import android.annotation.SuppressLint
import android.content.Context
import android.util.TypedValue
import android.view.MotionEvent
import android.view.View
import androidx.annotation.AttrRes
import androidx.dynamicanimation.animation.DynamicAnimation
import androidx.dynamicanimation.animation.SpringAnimation
import androidx.dynamicanimation.animation.SpringForce
import com.google.android.material.R as MaterialR
import com.google.android.material.motion.MotionUtils
import com.vkmint.common.R

/**
 * Material 3 Expressive motion physics helpers backed by theme-resolved
 * MotionUtils springs with damped fallback and Reduced Motion support.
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

    fun resolveSpatialSpring(
        context: Context,
        finalPosition: Float,
        fast: Boolean = false
    ): SpringForce {
        val attr = if (fast) {
            MaterialR.attr.motionSpringFastSpatial
        } else {
            MaterialR.attr.motionSpringDefaultSpatial
        }
        return resolveThemeSpring(context, attr, finalPosition, SPATIAL_STIFFNESS, SPATIAL_DAMPING_RATIO)
    }

    fun resolveEffectsSpring(
        context: Context,
        finalPosition: Float,
        fast: Boolean = false
    ): SpringForce {
        val attr = if (fast) {
            MaterialR.attr.motionSpringFastEffects
        } else {
            MaterialR.attr.motionSpringDefaultEffects
        }
        return resolveThemeSpring(context, attr, finalPosition, EFFECTS_STIFFNESS, EFFECTS_DAMPING_RATIO)
    }

    private fun resolveThemeSpring(
        context: Context,
        @AttrRes attrResId: Int,
        finalPosition: Float,
        fallbackStiffness: Float,
        fallbackDamping: Float
    ): SpringForce {
        val tv = TypedValue()
        val resolved = if (context.theme.resolveAttribute(attrResId, tv, true)) {
            runCatching { MotionUtils.resolveThemeSpringForce(context, attrResId, 0) }.getOrNull()
        } else {
            null
        }
        return (resolved ?: SpringForce()
            .setStiffness(fallbackStiffness)
            .setDampingRatio(fallbackDamping))
            .setFinalPosition(finalPosition)
    }

    fun springTo(
        view: View,
        property: DynamicAnimation.ViewProperty,
        finalValue: Float,
        spatial: Boolean = true,
        fast: Boolean = true
    ): SpringAnimation? {
        if (!areAnimatorsEnabled()) {
            property.setValue(view, finalValue)
            return null
        }
        val tagId = when (property) {
            DynamicAnimation.SCALE_X -> R.id.m3e_spring_scale_x
            DynamicAnimation.SCALE_Y -> R.id.m3e_spring_scale_y
            else -> 0
        }
        val existing = if (tagId != 0) view.getTag(tagId) as? SpringAnimation else null
        val force = if (spatial) {
            resolveSpatialSpring(view.context, finalValue, fast)
        } else {
            resolveEffectsSpring(view.context, finalValue, fast)
        }
        if (existing != null) {
            existing.spring = force
            existing.animateToFinalPosition(finalValue)
            return existing
        }
        return SpringAnimation(view, property).apply {
            spring = force
            if (tagId != 0) {
                view.setTag(tagId, this)
            }
            animateToFinalPosition(finalValue)
        }
    }

    @SuppressLint("ClickableViewAccessibility")
    fun attachExpressivePressSpring(
        view: View,
        pressedScale: Float = 0.96f,
        existingListener: View.OnTouchListener? = null
    ) {
        if (view.getTag(R.id.m3e_touch_delegate) == true && existingListener == null) {
            return
        }
        view.setTag(R.id.m3e_touch_delegate, true)
        view.setOnTouchListener { v, event ->
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> {
                    springTo(v, DynamicAnimation.SCALE_X, pressedScale, spatial = true, fast = true)
                    springTo(v, DynamicAnimation.SCALE_Y, pressedScale, spatial = true, fast = true)
                }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    springTo(v, DynamicAnimation.SCALE_X, 1f, spatial = true, fast = true)
                    springTo(v, DynamicAnimation.SCALE_Y, 1f, spatial = true, fast = true)
                }
            }
            existingListener?.onTouch(v, event) ?: false
        }
    }
}
