package com.vkmint.android.fragment.products

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Market

interface IProductsView : IMvpView, IErrorView {
    fun displayData(market: List<Market>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun onOpenMarket(accountId: Long, market: Market)
}