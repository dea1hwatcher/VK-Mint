package com.vkmint.android.fragment.feed.ownerlist.owners

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.Owner

interface IFeedOwnersView : IMvpView,
    IErrorView, IToastView {
    fun displayData(data: List<Owner>)
    fun notifyDataAdded(position: Int, count: Int)
    fun notifyDataRemoved(position: Int, count: Int)
    fun notifyDataChanged(position: Int, count: Int)
    fun notifyDataSetChanged()
    fun showLoading(loading: Boolean)

    fun onOpenWall(accountId: Long, ownerId: Long)
}
