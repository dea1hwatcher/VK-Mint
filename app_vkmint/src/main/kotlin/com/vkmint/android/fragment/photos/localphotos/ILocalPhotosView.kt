package com.vkmint.android.fragment.photos.localphotos

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.LocalPhoto

interface ILocalPhotosView : IMvpView, IErrorView {
    fun displayData(data: List<LocalPhoto>)
    fun setEmptyTextVisible(visible: Boolean)
    fun displayProgress(loading: Boolean)
    fun returnResultToParent(photos: ArrayList<LocalPhoto>)
    fun updateSelectionAndIndexes()
    fun setFabVisible(visible: Boolean, anim: Boolean)
    fun requestReadExternalStoragePermission()
}