package com.vkmint.android.fragment.navigationedit

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.DrawerCategory

interface IDrawerEditView : IMvpView, IErrorView {
    fun displayData(data: List<DrawerCategory>)
    fun goBackAndApplyChanges()
    fun notifyDataSetChanged()
}