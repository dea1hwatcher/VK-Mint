package com.vkmint.android.fragment.fave.favephotos

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Photo

interface IFavePhotosView : IMvpView, IErrorView {
    fun displayData(photos: List<Photo>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun goToGallery(accountId: Long, photos: ArrayList<Photo>, position: Int)
    fun goToGalleryNative(accountId: Long, photos: Long, position: Int)
}