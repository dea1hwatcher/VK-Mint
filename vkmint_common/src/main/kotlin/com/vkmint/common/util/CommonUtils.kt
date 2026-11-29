package com.vkmint.common.util

import android.app.Activity
import android.content.Context
import android.content.res.ColorStateList
import android.graphics.PorterDuff
import android.graphics.PorterDuffColorFilter
import android.os.Build
import android.view.inputmethod.InputMethodManager
import android.widget.ImageView
import androidx.annotation.ColorInt
import kotlin.math.ceil

object CommonUtils {
    fun dp(context: Context, value: Float): Int {
        return if (value == 0f) {
            0
        } else {
            ceil((context.resources.displayMetrics.density * value).toDouble()).toInt()
        }
    }

    fun dpf2(context: Context, value: Float): Float {
        return if (value == 0f) {
            0f
        } else {
            context.resources.displayMetrics.density * value
        }
    }

    fun clamp(value: Float, min: Float, max: Float): Float {
        return value.coerceIn(min, max)
    }

    fun hasVanillaIceCreamTarget(context: Context): Boolean {
        return Build.VERSION.SDK_INT >= Build.VERSION_CODES.VANILLA_ICE_CREAM &&
            context.applicationInfo.targetSdkVersion >= Build.VERSION_CODES.VANILLA_ICE_CREAM
    }

    fun finishActivityImmediate(activity: Activity) {
        activity.finish()
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            @Suppress("deprecation")
            activity.overridePendingTransition(0, 0)
        }
    }

    fun setTint(view: ImageView?, @ColorInt color: Int) {
        view?.imageTintList = ColorStateList.valueOf(color)
    }

    fun setColorFilter(view: ImageView?, @ColorInt color: Int) {
        if (view == null) {
            return
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            view.colorFilter = PorterDuffColorFilter(color, PorterDuff.Mode.MULTIPLY)
        } else {
            @Suppress("deprecation")
            view.setColorFilter(color, PorterDuff.Mode.MULTIPLY)
        }
    }

    fun keyboardHide(context: Context) {
        try {
            val activity = context as? Activity ?: return
            val inputManager =
                context.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager?
            inputManager?.hideSoftInputFromWindow(
                activity.window.decorView.rootView.windowToken,
                0
            )
        } catch (_: Exception) {
        }
    }

    fun getCauseIfRuntime(throwable: Throwable?): Throwable {
        var target = throwable
        while (target is RuntimeException) {
            if (target.cause == null) {
                break
            }
            target = target.cause
        }
        return target ?: Throwable()
    }
}
