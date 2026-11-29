package com.vkmint.android.fragment.audio.catalog_v2.sections

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.AbsModel
import com.vkmint.android.model.LoadMoreState

interface ICatalogV2SectionView : IMvpView, IErrorView, IToastView {
    fun displayData(pages: MutableList<AbsModel>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun notifyDataChanged(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun setupLoadMoreFooter(@LoadMoreState state: Int)
    fun updateLayoutManager(type: String)
    fun search(accountId: Long, q: String)
}