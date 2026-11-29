package com.vkmint.android.fragment.accounts

import androidx.annotation.ColorInt
import androidx.annotation.StringRes
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.Account

interface IAccountsView : IMvpView, IErrorView, IToastView {
    fun displayData(accounts: List<Account>)
    fun resolveEmptyText(isEmpty: Boolean)
    fun invalidateMenu()
    fun startLoginViaWeb()
    fun startDirectLogin()

    fun notifyDataSetChanged()
    fun notifyItemRemoved(position: Int)
    fun notifyItemChanged(position: Int)
    fun notifyItemRangeChanged(positionStart: Int, count: Int)
    fun notifyItemRangeRemoved(positionStart: Int, count: Int)
    fun notifyItemRangeInserted(positionStart: Int, count: Int)
    fun showColoredSnack(text: String?, @ColorInt color: Int)
    fun showColoredThrowable(throwable: Throwable)
    fun showColoredSnack(@StringRes resId: Int, @ColorInt color: Int, vararg params: Any?)
    fun displayRefreshing(refreshing: Boolean)
}