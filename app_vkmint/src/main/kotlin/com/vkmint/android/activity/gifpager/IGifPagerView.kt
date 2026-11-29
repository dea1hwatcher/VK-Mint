package com.vkmint.android.activity.gifpager

import androidx.annotation.StringRes
import com.vkmint.android.fragment.docs.absdocumentpreview.IBasicDocumentView
import com.vkmint.android.model.Document

interface IGifPagerView : IBasicDocumentView {
    fun displayData(mDocuments: List<Document>, selectedIndex: Int)
    fun setupAddRemoveButton(addEnable: Boolean)
    fun toolbarTitle(@StringRes titleRes: Int, vararg params: Any?)
    fun toolbarSubtitle(@StringRes titleRes: Int, vararg params: Any?)
}