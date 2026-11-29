package com.vkmint.android.activity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import com.vkmint.android.activity.slidr.Slidr.attach
import com.vkmint.android.activity.slidr.model.SlidrConfig
import com.vkmint.android.settings.CurrentTheme
import com.vkmint.android.util.MainActivityTransforms
import com.vkmint.android.util.ViewUtils

/**
 * Тот же MainActivity, предназначенный для шаринга контента
 * Отличие только в том, что этот активити может существовать в нескольких экземплярах
 */
class SwipebleActivity : MainActivity() {
    @get:MainActivityTransforms
    override val mainActivityTransform: Int
        get() = MainActivityTransforms.SWIPEBLE

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        attach(
            this,
            SlidrConfig.Builder().scrimColor(CurrentTheme.getColorBackground(this)).build()
        )
        // потому, что в onBackPressed к этому числу будут прибавлять 2000 !!!! и выход за границы
        mLastBackPressedTime = Long.MAX_VALUE - DOUBLE_BACK_PRESSED_TIMEOUT
    }

    override fun onDestroy() {
        ViewUtils.keyboardHide(this)
        super.onDestroy()
    }

    companion object {

        fun applyIntent(intent: Intent) {
            intent.putExtra(EXTRA_NO_REQUIRE_PIN, true)
        }

        fun start(context: Context, intent: Intent) {
            intent.putExtra(EXTRA_NO_REQUIRE_PIN, true)
            context.startActivity(intent)
        }
    }
}