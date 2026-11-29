package com.vkmint.android.fragment.fave.favevideos

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Video

interface IFaveVideosView : IMvpView, IErrorView {
    fun displayData(videos: List<Video>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun goToPreview(accountId: Long, video: Video)
    fun goPlayVideo(accountId: Long, video: Video)
}