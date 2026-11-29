package com.vkmint.android.fragment.audio.catalog_v2.listedit

import com.vkmint.android.fragment.base.core.IMvpView

interface ICatalogV2ListEditView : IMvpView {
    fun displayData(data: List<Int>)
    fun goBackAndApplyChanges()
}
