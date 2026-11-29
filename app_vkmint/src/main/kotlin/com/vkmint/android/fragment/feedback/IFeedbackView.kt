package com.vkmint.android.fragment.feedback

import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.LoadMoreState
import com.vkmint.android.model.feedback.Feedback

interface IFeedbackView : IMvpView, IAttachmentsPlacesView, IErrorView {
    fun displayData(data: MutableList<Feedback>)
    fun showLoading(loading: Boolean)
    fun notifyDataAdding(position: Int, count: Int)
    fun notifyFirstListReceived()
    fun notifyDataSetChanged()
    fun configLoadMore(@LoadMoreState loadmoreState: Int)
    fun showLinksDialog(accountId: Long, notification: Feedback)
}