package com.vkmint.android.view.zoomhelper

internal object InstanceState {
    val zoomHelper: ZoomHelper? by lazy {
        ZoomHelper()
    }
}