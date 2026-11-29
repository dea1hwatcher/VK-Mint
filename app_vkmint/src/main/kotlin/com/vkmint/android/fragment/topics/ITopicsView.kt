package com.vkmint.android.fragment.topics

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.LoadMoreState
import com.vkmint.android.model.Topic

interface ITopicsView : IMvpView, IErrorView {
    fun displayData(topics: MutableList<Topic>)
    fun notifyDataSetChanged()
    fun notifyDataAdd(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun setupLoadMore(@LoadMoreState state: Int)
    fun goToComments(accountId: Long, topic: Topic)
}