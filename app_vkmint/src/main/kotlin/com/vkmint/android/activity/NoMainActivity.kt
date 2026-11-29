package com.vkmint.android.activity

import android.content.Context
import android.os.Bundle
import android.view.MotionEvent
import androidx.activity.OnBackPressedCallback
import androidx.annotation.IdRes
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.vkmint.android.R
import com.vkmint.android.listener.BackPressCallback
import com.vkmint.android.listener.CanBackPressedCallback
import com.vkmint.android.listener.UpdatableNavigation
import com.vkmint.android.settings.Settings
import com.vkmint.android.settings.theme.ThemesController.currentStyle
import com.vkmint.android.util.Utils
import com.vkmint.android.view.zoomhelper.ZoomHelper.Companion.getInstance

abstract class NoMainActivity : AppCompatActivity(), UpdatableNavigation {
    private var mToolbar: Toolbar? = null
    private val mBackStackListener =
        FragmentManager.OnBackStackChangedListener {
            resolveToolbarNavigationIcon()
            updateBackPressedCallbackState()
        }
    private val mFragmentLifecycleCallbacks =
        object : FragmentManager.FragmentLifecycleCallbacks() {
            override fun onFragmentResumed(fm: FragmentManager, f: Fragment) {
                updateBackPressedCallbackState()
            }
        }
    private var isZoomPhoto = false

    private val mBackPressedCallback = object : OnBackPressedCallback(false) {
        override fun handleOnBackPressed() {
            val fm = supportFragmentManager
            val front = fm.findFragmentById(noMainContainerViewId)
            if (front is BackPressCallback) {
                if (!(front as BackPressCallback).onBackPressed()) {
                    updateBackPressedCallbackState()
                    return
                }
            }
            if (fm.backStackEntryCount <= 1) {
                isEnabled = false
                onBackPressedDispatcher.onBackPressed()
            } else {
                supportFragmentManager.popBackStack()
            }
        }
    }

    @get:LayoutRes
    protected open val noMainContentView: Int
        get() = R.layout.activity_no_main

    @get:IdRes
    protected open val noMainContainerViewId: Int
        get() = R.id.fragment

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(currentStyle())
        Utils.prepareDensity(this)
        Utils.registerColorsThorVG(this)
        super.onCreate(savedInstanceState)
        isZoomPhoto = Settings.get().main().isDo_zoom_photo
        setContentView(noMainContentView)
        supportFragmentManager.addOnBackStackChangedListener(mBackStackListener)
        supportFragmentManager.registerFragmentLifecycleCallbacks(mFragmentLifecycleCallbacks, false)
        onBackPressedDispatcher.addCallback(this, mBackPressedCallback)
        updateBackPressedCallbackState()
    }

    override fun onUpdateNavigation() {
        resolveToolbarNavigationIcon()
        updateBackPressedCallbackState()
    }

    protected fun updateBackPressedCallbackState() {
        val fm = supportFragmentManager
        val front = fm.findFragmentById(noMainContainerViewId)
        val fragmentCanIntercept = when (front) {
            is CanBackPressedCallback -> front.canBackPressed()
            is BackPressCallback -> true
            else -> false
        }
        mBackPressedCallback.isEnabled = fm.backStackEntryCount > 1 || fragmentCanIntercept
    }

    override fun attachBaseContext(newBase: Context) {
        super.attachBaseContext(Utils.updateActivityContext(newBase))
    }

    override fun dispatchTouchEvent(ev: MotionEvent): Boolean {
        return if (!isZoomPhoto) {
            super.dispatchTouchEvent(ev)
        } else getInstance()?.dispatchTouchEvent(ev, this) == true || super.dispatchTouchEvent(ev)
    }

    override fun setSupportActionBar(toolbar: Toolbar?) {
        super.setSupportActionBar(toolbar)
        mToolbar = toolbar
        resolveToolbarNavigationIcon()
    }

    private fun resolveToolbarNavigationIcon() {
        val manager = supportFragmentManager
        if (manager.backStackEntryCount > 1) {
            mToolbar?.setNavigationIcon(R.drawable.arrow_left)
        } else {
            mToolbar?.setNavigationIcon(R.drawable.close)
        }
        mToolbar?.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    override fun onDestroy() {
        supportFragmentManager.unregisterFragmentLifecycleCallbacks(mFragmentLifecycleCallbacks)
        supportFragmentManager.removeOnBackStackChangedListener(mBackStackListener)
        super.onDestroy()
    }
}