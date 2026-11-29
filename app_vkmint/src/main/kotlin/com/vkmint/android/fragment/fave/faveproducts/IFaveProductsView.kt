package com.vkmint.android.fragment.fave.faveproducts

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Market

interface IFaveProductsView : IMvpView, IErrorView {
    fun displayData(markets: List<Market>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun onMarketOpen(accountId: Long, market: Market)
}