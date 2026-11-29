package com.vkmint.android.fragment.wall.wallattachments.wallsearchcommentsattachments

import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Comment

interface IWallSearchCommentsAttachmentsView : IMvpView, IErrorView,
    IAttachmentsPlacesView {
    fun displayData(comments: MutableList<Comment>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun toolbarTitle(title: String)
    fun toolbarSubtitle(subtitle: String)
    fun onSetLoadingStatus(isLoad: Int)
    fun moveFocusTo(index: Int)
    fun notifyItemChanged(index: Int)
    fun goToPost(accountId: Long, ownerId: Long, postId: Int)
}