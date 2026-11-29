package com.vkmint.android.fragment.localserver.videoslocalserver

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Video

interface IVideosLocalServerView : IMvpView, IErrorView {
    fun displayList(videos: List<Video>)
    fun notifyListChanged()
    fun notifyItemChanged(index: Int)
    fun notifyItemRemoved(index: Int)
    fun notifyDataAdded(position: Int, count: Int)
    fun displayLoading(loading: Boolean)
    fun doVideoMenu(accountId: Long, position: Int, video: Video)
    fun onDownloadVideoNextStage()
    fun onStartVideoDownload(accountId: Long, position: Int, video: Video)
    fun showSuccess()
    fun displayEditFileNameDialog(hash: String, fileName: String)
}