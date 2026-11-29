package com.vkmint.android.fragment.products.marketview

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Market
import com.vkmint.android.model.Peer

interface IMarketViewView : IMvpView, IErrorView {
    fun displayLoading(loading: Boolean)
    fun displayMarket(market: Market, accountId: Long)
    fun sendMarket(accountId: Long, market: Market)
    fun onWriteToMarketer(accountId: Long, market: Market, peer: Peer)
}