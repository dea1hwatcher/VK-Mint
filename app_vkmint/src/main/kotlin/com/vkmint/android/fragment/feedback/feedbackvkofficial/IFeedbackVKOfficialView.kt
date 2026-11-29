package com.vkmint.android.fragment.feedback.feedbackvkofficial

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.FeedbackVKOfficial

interface IFeedbackVKOfficialView : IMvpView, IErrorView {
    fun displayData(list: List<FeedbackVKOfficial>)
    fun setEmptyTextVisible(visible: Boolean)
    fun notifyDataAdded(position: Int, count: Int)
    fun notifyItemRemoved(position: Int)
    fun notifyDataSetChanges()
    fun showRefreshing(refreshing: Boolean)
    fun notifyMarkViewedNotifications()
}