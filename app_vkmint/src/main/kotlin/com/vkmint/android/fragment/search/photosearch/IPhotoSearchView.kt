package com.vkmint.android.fragment.search.photosearch

import com.vkmint.android.fragment.search.abssearch.IBaseSearchView
import com.vkmint.android.model.Photo

interface IPhotoSearchView : IBaseSearchView<Photo> {
    fun displayGallery(accountId: Long, photos: ArrayList<Photo>, position: Int)
    fun displayGalleryNative(accountId: Long, photos: Long, position: Int)
}