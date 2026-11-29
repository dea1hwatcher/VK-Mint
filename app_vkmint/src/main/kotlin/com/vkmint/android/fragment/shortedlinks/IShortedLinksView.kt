package com.vkmint.android.fragment.shortedlinks

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.ShortLink

interface IShortedLinksView : IMvpView, IErrorView {
    fun displayData(links: List<ShortLink>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun updateLink(url: String?)
    fun showLinkStatus(status: String?)
}