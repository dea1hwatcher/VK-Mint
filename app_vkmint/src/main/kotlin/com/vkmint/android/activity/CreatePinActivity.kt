package com.vkmint.android.activity

import com.vkmint.common.activity.NoMainActivity

import android.os.Bundle
import com.vkmint.android.fragment.pin.createpin.CreatePinFragment
import com.vkmint.android.util.Utils

class CreatePinActivity : NoMainActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .replace(noMainContainerViewId, CreatePinFragment.newInstance())
                .commit()
        }

        Utils.applyEdgeToEdgeActivity(this)
    }
}