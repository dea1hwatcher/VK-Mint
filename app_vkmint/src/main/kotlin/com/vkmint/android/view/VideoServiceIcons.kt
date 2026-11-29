package com.vkmint.android.view

import androidx.annotation.DrawableRes
import com.vkmint.android.R
import com.vkmint.android.model.VideoPlatform

object VideoServiceIcons {

    @DrawableRes
    fun getIconByType(platform: String?): Int? {
        return if (platform == null) {
            null
        } else when (platform) {
            VideoPlatform.COUB -> R.drawable.ic_coub
            VideoPlatform.VIMEO -> R.drawable.ic_vimeo
            VideoPlatform.YOUTUBE -> R.drawable.ic_youtube
            VideoPlatform.RUTUBE -> R.drawable.ic_rutube
            else -> null
        }
    }
}