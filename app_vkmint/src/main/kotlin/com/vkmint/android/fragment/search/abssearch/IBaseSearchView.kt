package com.vkmint.android.fragment.search.abssearch

import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.fragment.search.options.BaseOption

interface IBaseSearchView<T> : IMvpView, IErrorView, IToastView,
    IAttachmentsPlacesView {
    fun displayData(data: MutableList<T>)
    fun setEmptyTextVisible(visible: Boolean)
    fun notifyDataSetChanged()
    fun notifyItemChanged(index: Int)
    fun notifyDataAdded(position: Int, count: Int)
    fun showLoading(loading: Boolean)
    fun displayFilter(accountId: Long, options: ArrayList<BaseOption>)
}