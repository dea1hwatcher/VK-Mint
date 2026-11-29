package com.vkmint.android.fragment.photos.photoallcomment

import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.Comment

interface IPhotoAllCommentView : IMvpView, IErrorView, IToastView,
    IAttachmentsPlacesView {
    fun displayData(comments: MutableList<Comment>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun dismissDeepLookingCommentProgress()
    fun displayDeepLookingCommentProgress()
    fun moveFocusTo(index: Int, smooth: Boolean)
    fun notifyDataAddedToTop(count: Int)
    fun notifyItemChanged(index: Int)
}