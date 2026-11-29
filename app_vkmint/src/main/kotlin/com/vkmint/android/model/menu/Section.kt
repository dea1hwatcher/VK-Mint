package com.vkmint.android.model.menu

import androidx.annotation.DrawableRes
import com.vkmint.android.model.Text

class Section(val title: Text?) {
    @DrawableRes
    var icon: Int? = null
        private set

    fun setIcon(icon: Int?): Section {
        this.icon = icon
        return this
    }
}