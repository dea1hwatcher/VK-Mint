package com.vkmint.android.fragment.fave.favelinks

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.FaveLink

interface IFaveLinksView : IMvpView, IErrorView {
    fun displayLinks(links: List<FaveLink>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun displayRefreshing(refreshing: Boolean)
    fun openLink(accountId: Long, link: FaveLink)
    fun notifyItemRemoved(index: Int)
}