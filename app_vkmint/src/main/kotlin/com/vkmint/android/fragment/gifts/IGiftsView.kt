package com.vkmint.android.fragment.gifts

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Gift

interface IGiftsView : IMvpView, IErrorView {
    fun displayData(gifts: List<Gift>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun onOpenWall(accountId: Long, ownerId: Long)
}