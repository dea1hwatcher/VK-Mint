package com.vkmint.android.fragment.videos.localvideos

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.LocalVideo

interface ILocalVideosView : IMvpView, IErrorView {
    fun displayData(data: List<LocalVideo>)
    fun setEmptyTextVisible(visible: Boolean)
    fun displayProgress(loading: Boolean)
    fun returnResultToParent(videos: ArrayList<LocalVideo>)
    fun updateSelectionAndIndexes()
    fun setFabVisible(visible: Boolean, anim: Boolean)
}