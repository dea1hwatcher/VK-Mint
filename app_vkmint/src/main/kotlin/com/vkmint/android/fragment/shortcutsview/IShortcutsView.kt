package com.vkmint.android.fragment.shortcutsview

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.ShortcutStored

interface IShortcutsView : IMvpView, IErrorView {
    fun displayData(shortcuts: List<ShortcutStored>)
    fun notifyItemRemoved(position: Int)
    fun notifyDataSetChanged()
}
