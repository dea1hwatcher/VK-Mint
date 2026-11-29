package com.vkmint.android.fragment.userbanned

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Owner

interface IUserBannedView : IMvpView, IErrorView {
    fun displayOwnerList(owners: List<Owner>)
    fun notifyItemsAdded(position: Int, count: Int)
    fun notifyDataSetChanged()
    fun notifyItemRemoved(position: Int)
    fun displayRefreshing(refreshing: Boolean)
    fun startUserSelection(accountId: Long)
    fun showSuccessToast()
    fun scrollToPosition(position: Int)
    fun showOwnerProfile(accountId: Long, owner: Owner)
}