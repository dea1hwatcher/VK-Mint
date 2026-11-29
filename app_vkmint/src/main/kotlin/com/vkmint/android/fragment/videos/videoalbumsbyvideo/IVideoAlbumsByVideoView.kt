package com.vkmint.android.fragment.videos.videoalbumsbyvideo

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.VideoAlbum

interface IVideoAlbumsByVideoView : IMvpView, IErrorView {
    fun displayData(data: List<VideoAlbum>)
    fun notifyDataAdded(position: Int, count: Int)
    fun displayLoading(loading: Boolean)
    fun notifyDataSetChanged()
    fun openAlbum(accountId: Long, ownerId: Long, albumId: Int, action: String?, title: String?)
}