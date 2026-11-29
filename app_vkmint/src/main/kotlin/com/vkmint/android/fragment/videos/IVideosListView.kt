package com.vkmint.android.fragment.videos

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.fragment.base.core.IToolbarView
import com.vkmint.android.model.Video
import com.vkmint.android.upload.Upload

interface IVideosListView : IMvpView, IToolbarView, IErrorView, IToastView {
    fun displayData(data: List<Video>)
    fun notifyDataAdded(position: Int, count: Int)
    fun displayLoading(loading: Boolean)
    fun notifyDataSetChanged()
    fun notifyItemRemoved(position: Int)
    fun notifyItemChanged(position: Int)
    fun returnSelectionToParent(video: Video)
    fun showVideoPreview(accountId: Long, video: Video)
    fun goPlayVideo(accountId: Long, video: Video)
    fun notifyUploadItemsAdded(position: Int, count: Int)
    fun notifyUploadItemRemoved(position: Int)
    fun notifyUploadItemChanged(position: Int)
    fun notifyUploadProgressChanged(position: Int, progress: Int, smoothly: Boolean)
    fun setUploadDataVisible(visible: Boolean)
    fun startSelectUploadFileActivity(accountId: Long)
    fun requestReadExternalStoragePermission()
    fun displayUploads(data: List<Upload>)
    fun notifyUploadDataChanged()
    fun onUploaded(upload: Video)
    fun doVideoLongClick(accountId: Long, ownerId: Long, isMy: Boolean, position: Int, video: Video)
    fun displayShareDialog(accountId: Long, video: Video, canPostToMyWall: Boolean)
    fun showSuccessToast()

    companion object {
        const val ACTION_SELECT = "VideosFragment.ACTION_SELECT"
        const val ACTION_SHOW = "VideosFragment.ACTION_SHOW"
    }
}