package com.vkmint.android.fragment.accounts.processauthcode

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.menu.AdvancedItem

interface IProcessAuthCodeView : IMvpView, IErrorView {
    fun displayData(shortcuts: List<AdvancedItem>)
    fun notifyItemRemoved(position: Int)
    fun notifyDataSetChanged()
    fun success()
}
