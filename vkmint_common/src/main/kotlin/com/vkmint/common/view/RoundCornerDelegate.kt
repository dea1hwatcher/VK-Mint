package com.vkmint.common.view

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.util.AttributeSet
import android.util.TypedValue
import android.view.View
import androidx.annotation.ColorInt
import androidx.core.content.withStyledAttributes
import com.vkmint.common.R

internal class RoundCornerDelegate(private val host: View) {
    private val viewPaint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
        isDither = true
        isAntiAlias = true
    }
    private val path = Path()

    companion object {
        const val DEFAULT_RADIUS = 12f
        const val DEFAULT_FILL_COLOR = Color.RED
        const val DEFAULT_STROKE_COLOR = Color.BLACK
        const val DEFAULT_FILL_ALPHA = 255
        const val DEFAULT_STROKE_ALPHA = 255
        const val DEFAULT_IS_STROKE = false
        const val DEFAULT_STROKE_WIDTH = 1f
    }

    var radiusTopLeft = DEFAULT_RADIUS
    var radiusTopRight = DEFAULT_RADIUS
    var radiusBottomLeft = DEFAULT_RADIUS
    var radiusBottomRight = DEFAULT_RADIUS
    var fillColor = DEFAULT_FILL_COLOR
    var strokeColor = DEFAULT_STROKE_COLOR
    var fillAlpha = DEFAULT_FILL_ALPHA
    var strokeAlpha = DEFAULT_STROKE_ALPHA
    var isStroke = DEFAULT_IS_STROKE
    var strokeWidth = DEFAULT_STROKE_WIDTH
    private var excludeStrokeTop = false
    private var excludeStrokeBottom = false
    private var excludeStrokeLeft = false
    private var excludeStrokeRight = false

    private fun dp2px(dpValue: Float): Float = TypedValue.applyDimension(
        TypedValue.COMPLEX_UNIT_DIP,
        dpValue,
        host.resources.displayMetrics
    )

    @SuppressLint("CustomViewStyleable")
    fun initializeAttributes(context: Context, attrs: AttributeSet?) {
        host.setWillNotDraw(false)
        if (attrs != null) {
            context.withStyledAttributes(attrs, R.styleable.RoundCornerLinearView) {
                radiusTopLeft = getDimension(
                    R.styleable.RoundCornerLinearView_radius_top_left,
                    dp2px(DEFAULT_RADIUS)
                )
                radiusTopRight = getDimension(
                    R.styleable.RoundCornerLinearView_radius_top_right,
                    dp2px(DEFAULT_RADIUS)
                )
                radiusBottomLeft = getDimension(
                    R.styleable.RoundCornerLinearView_radius_bottom_left,
                    dp2px(DEFAULT_RADIUS)
                )
                radiusBottomRight = getDimension(
                    R.styleable.RoundCornerLinearView_radius_bottom_right,
                    dp2px(DEFAULT_RADIUS)
                )
                fillColor =
                    getColor(R.styleable.RoundCornerLinearView_fill_color, DEFAULT_FILL_COLOR)
                strokeColor = getColor(
                    R.styleable.RoundCornerLinearView_view_stroke_color,
                    DEFAULT_STROKE_COLOR
                )
                fillAlpha = getInt(R.styleable.RoundCornerLinearView_fill_alpha, DEFAULT_FILL_ALPHA)
                strokeAlpha =
                    getInt(R.styleable.RoundCornerLinearView_stroke_alpha, DEFAULT_STROKE_ALPHA)
                isStroke =
                    getBoolean(R.styleable.RoundCornerLinearView_view_is_stroke, DEFAULT_IS_STROKE)
                strokeWidth = getDimension(
                    R.styleable.RoundCornerLinearView_view_stroke_width,
                    dp2px(DEFAULT_STROKE_WIDTH)
                )
                excludeStrokeTop =
                    getBoolean(R.styleable.RoundCornerLinearView_stroke_exclude_top, false)
                excludeStrokeBottom =
                    getBoolean(R.styleable.RoundCornerLinearView_stroke_exclude_bottom, false)
                excludeStrokeLeft =
                    getBoolean(R.styleable.RoundCornerLinearView_stroke_exclude_left, false)
                excludeStrokeRight =
                    getBoolean(R.styleable.RoundCornerLinearView_stroke_exclude_right, false)
            }
        }
    }

    fun setStrokeExclude(top: Boolean, bottom: Boolean, left: Boolean, right: Boolean) {
        excludeStrokeTop = top
        excludeStrokeBottom = bottom
        excludeStrokeLeft = left
        excludeStrokeRight = right
        host.invalidate()
    }

    private fun doPaint(canvas: Canvas, @ColorInt color: Int, alpha: Int, isStrokeMode: Boolean) {
        val widthTmp = host.width - strokeWidth
        val heightTmp = host.height - strokeWidth
        if (widthTmp <= 0 || heightTmp <= 0) {
            return
        }
        viewPaint.color = color
        viewPaint.alpha = alpha
        viewPaint.style = if (isStrokeMode) Paint.Style.STROKE else Paint.Style.FILL
        viewPaint.strokeWidth = strokeWidth
        viewPaint.shader = null
        viewPaint.strokeCap = Paint.Cap.ROUND
        viewPaint.strokeJoin = Paint.Join.ROUND
        path.reset()
        path.fillType = Path.FillType.EVEN_ODD
        var isMove: Boolean
        if (!excludeStrokeTop || !isStrokeMode) {
            isMove = false
            path.moveTo(strokeWidth, radiusTopLeft)
            if (radiusTopLeft > 0f) {
                path.arcTo(
                    strokeWidth,
                    strokeWidth,
                    2 * radiusTopLeft,
                    2 * radiusTopLeft,
                    180f,
                    90f,
                    false
                )
            }
            path.lineTo(widthTmp - radiusTopRight, strokeWidth)
        } else {
            isMove = true
        }
        if (!excludeStrokeRight || !isStrokeMode) {
            if (isMove) {
                isMove = false
                path.moveTo(widthTmp - radiusTopRight, strokeWidth)
            }
            if (radiusTopRight > 0f) {
                path.arcTo(
                    widthTmp - 2 * radiusTopRight,
                    strokeWidth,
                    widthTmp,
                    2 * radiusTopRight,
                    270f,
                    90f,
                    false
                )
            }
            path.lineTo(widthTmp, heightTmp - radiusBottomRight)
        } else {
            isMove = true
        }
        if (!excludeStrokeBottom || !isStrokeMode) {
            if (isMove) {
                isMove = false
                path.moveTo(widthTmp, heightTmp - radiusBottomRight)
            }
            if (radiusBottomRight > 0f) {
                path.arcTo(
                    widthTmp - 2 * radiusBottomRight,
                    heightTmp - 2 * radiusBottomRight,
                    widthTmp,
                    heightTmp,
                    0f,
                    90f,
                    false
                )
            }
            path.lineTo(strokeWidth + radiusBottomLeft, heightTmp)
        } else {
            isMove = true
        }
        if (!excludeStrokeLeft || !isStrokeMode) {
            if (isMove) {
                path.moveTo(radiusBottomLeft, heightTmp)
            }
            if (radiusBottomLeft > 0f) {
                path.arcTo(
                    strokeWidth,
                    heightTmp - 2 * radiusBottomLeft,
                    2 * radiusBottomLeft,
                    heightTmp,
                    90f,
                    90f,
                    false
                )
            }
            path.lineTo(strokeWidth, radiusTopLeft)
        }
        path.close()
        canvas.drawPath(path, viewPaint)
    }

    fun onDraw(canvas: Canvas) {
        if (!isStroke) {
            doPaint(canvas, fillColor, fillAlpha, false)
            if (strokeWidth > dp2px(1f)) {
                doPaint(canvas, strokeColor, strokeAlpha, true)
            }
        } else {
            doPaint(canvas, strokeColor, strokeAlpha, true)
        }
    }
}
