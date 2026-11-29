package com.vkmint.common.view

import android.content.Context
import android.graphics.Canvas
import android.util.AttributeSet
import android.widget.RelativeLayout
import androidx.annotation.ColorInt

class RoundCornerRelativeView : RelativeLayout {
    private val delegate = RoundCornerDelegate(this)

    val DEFAULT_RADIUS get() = RoundCornerDelegate.DEFAULT_RADIUS
    val DEFAULT_FILL_COLOR get() = RoundCornerDelegate.DEFAULT_FILL_COLOR
    val DEFAULT_STROKE_COLOR get() = RoundCornerDelegate.DEFAULT_STROKE_COLOR
    val DEFAULT_FILL_ALPHA get() = RoundCornerDelegate.DEFAULT_FILL_ALPHA
    val DEFAULT_STROKE_ALPHA get() = RoundCornerDelegate.DEFAULT_STROKE_ALPHA
    val DEFAULT_IS_STROKE get() = RoundCornerDelegate.DEFAULT_IS_STROKE
    val DEFAULT_STROKE_WIDTH get() = RoundCornerDelegate.DEFAULT_STROKE_WIDTH

    constructor(context: Context) : super(context, null)
    constructor(context: Context, attrs: AttributeSet?) : super(context, attrs) {
        delegate.initializeAttributes(context, attrs)
    }

    fun setFillColor(@ColorInt fillColor: Int) {
        delegate.fillColor = fillColor
        invalidate()
    }

    fun setFillAlpha(fillAlpha: Int) {
        delegate.fillAlpha = fillAlpha
        invalidate()
    }

    fun setStrokeColor(@ColorInt strokeColor: Int) {
        delegate.strokeColor = strokeColor
        invalidate()
    }

    fun setStrokeAlpha(strokeAlpha: Int) {
        delegate.strokeAlpha = strokeAlpha
        invalidate()
    }

    fun setStrokeWidth(strokeWidth: Float) {
        delegate.strokeWidth = strokeWidth
        invalidate()
    }

    fun setIsStroke(isStroke: Boolean) {
        delegate.isStroke = isStroke
        invalidate()
    }

    fun setRadiusTopLeft(radiusTopLeft: Float) {
        delegate.radiusTopLeft = radiusTopLeft
        invalidate()
    }

    fun setRadiusTopRight(radiusTopRight: Float) {
        delegate.radiusTopRight = radiusTopRight
        invalidate()
    }

    fun setRadiusBottomLeft(radiusBottomLeft: Float) {
        delegate.radiusBottomLeft = radiusBottomLeft
        invalidate()
    }

    fun setRadiusBottomRight(radiusBottomRight: Float) {
        delegate.radiusBottomRight = radiusBottomRight
        invalidate()
    }

    fun setStrokeExclude(top: Boolean, bottom: Boolean, left: Boolean, right: Boolean) {
        delegate.setStrokeExclude(top, bottom, left, right)
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        delegate.onDraw(canvas)
    }
}
