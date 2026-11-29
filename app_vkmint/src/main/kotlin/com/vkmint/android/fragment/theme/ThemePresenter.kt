package com.vkmint.android.fragment.theme

import com.vkmint.android.fragment.base.core.AbsPresenter
import com.vkmint.android.settings.theme.ThemesController

class ThemePresenter : AbsPresenter<IThemeView>() {
    override fun onGuiCreated(viewHost: IThemeView) {
        super.onGuiCreated(viewHost)
        viewHost.displayData(ThemesController.themes)
    }
}