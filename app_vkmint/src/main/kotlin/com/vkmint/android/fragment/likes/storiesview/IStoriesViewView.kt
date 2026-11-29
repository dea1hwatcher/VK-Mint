package com.vkmint.android.fragment.likes.storiesview

import androidx.annotation.StringRes
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Owner

interface IStoriesViewView : IMvpView, IErrorView {
    fun displayOwnerList(owners: List<Pair<Owner, Boolean>>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun notifyDataRemoved(position: Int, count: Int)
    fun displayRefreshing(refreshing: Boolean)
    fun showOwnerWall(accountId: Long, owner: Owner)
    fun updateTitle(@StringRes res: Int)
}
