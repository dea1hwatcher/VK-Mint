package com.vkmint.android.fragment.theme

import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.settings.theme.ThemeValue

interface IThemeView : IMvpView {
    fun displayData(data: Array<ThemeValue>)
}