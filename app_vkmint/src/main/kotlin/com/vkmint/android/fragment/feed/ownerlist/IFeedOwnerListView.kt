package com.vkmint.android.fragment.feed.ownerlist

import com.vkmint.android.db.model.entity.FeedOwnersEntity
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView

interface IFeedOwnerListView : IMvpView,
    IErrorView, IToastView {
    fun displayData(data: List<FeedOwnersEntity>)
    fun notifyDataAdded(position: Int, count: Int)
    fun notifyDataRemoved(position: Int, count: Int)
    fun notifyDataChanged(position: Int, count: Int)
    fun notifyDataSetChanged()
    fun showLoading(loading: Boolean)
    fun feedOwnerListOpen(accountId: Long, listId: Long)
}
