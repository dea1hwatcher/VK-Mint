package com.vkmint.android.fragment.narratives

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Narratives
import com.vkmint.android.model.Story

interface INarrativesView : IMvpView, IErrorView {
    fun displayData(narratives: List<Narratives>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun onNarrativesOpen(accountId: Long, stories: ArrayList<Story>)
}
