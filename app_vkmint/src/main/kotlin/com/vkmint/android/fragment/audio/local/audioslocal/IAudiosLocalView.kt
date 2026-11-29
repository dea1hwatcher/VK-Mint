package com.vkmint.android.fragment.audio.local.audioslocal

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.media.music.PlayerStatus
import com.vkmint.android.model.Audio
import com.vkmint.android.upload.Upload

interface IAudiosLocalView : IMvpView, IErrorView, IToastView {
    fun displayList(audios: List<Audio>)
    fun notifyItemChanged(index: Int)
    fun notifyItemRemoved(index: Int)
    fun notifyItemMoved(fromPosition: Int, toPosition: Int)
    fun notifyListChanged()
    fun notifyUploadItemsAdded(position: Int, count: Int)
    fun notifyUploadItemRemoved(position: Int)
    fun notifyUploadItemChanged(position: Int)
    fun notifyUploadProgressChanged(position: Int, progress: Int, smoothly: Boolean)
    fun setUploadDataVisible(visible: Boolean)
    fun displayUploads(data: List<Upload>)
    fun displayRefreshing(refreshing: Boolean)
    fun checkPermission()
    fun goToLocalAudioAlbums(selectedId: Int)
    fun onOpenMenu(accountId: Long, position: Int, audio: Audio)
    fun onShowBitrate(bitrate: Int, size: Long)
    fun showSuccess()
    fun onServiceBindEvent(@PlayerStatus status: Int)
}