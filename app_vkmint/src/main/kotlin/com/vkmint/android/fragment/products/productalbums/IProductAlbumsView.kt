package com.vkmint.android.fragment.products.productalbums

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.MarketAlbum

interface IProductAlbumsView : IMvpView, IErrorView {
    fun displayData(market_albums: List<MarketAlbum>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun onMarketAlbumOpen(accountId: Long, market_album: MarketAlbum)
}