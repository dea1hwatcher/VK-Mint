package com.vkmint.android.fragment.fave.favepages

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.FavePage
import com.vkmint.android.model.Owner

interface IFavePagesView : IMvpView, IErrorView {
    fun displayData(pages: List<FavePage>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun openOwnerWall(accountId: Long, owner: Owner)
    fun openMention(accountId: Long, owner: Owner)
    fun notifyItemRemoved(index: Int)
}
