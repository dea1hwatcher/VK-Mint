package com.vkmint.android.activity

import com.vkmint.common.activity.NoMainActivity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import com.vkmint.android.fragment.pin.enterpin.EnterPinFragment
import com.vkmint.android.util.Utils

open class EnterPinActivity : NoMainActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .replace(noMainContainerViewId, EnterPinFragment.newInstance())
                .commit()
        }

        Utils.applyEdgeToEdgeActivity(this)
    }

    companion object {
        fun getIntent(context: Context): Intent {
            return Intent(
                context,
                if (Utils.is600dp(context)) EnterPinActivity::class.java else EnterPinActivityPortraitOnly::class.java
            )
        }
    }
}