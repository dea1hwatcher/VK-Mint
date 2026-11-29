package com.vkmint.android.fragment.localserver.audioslocalserver

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.media.music.PlayerStatus
import com.vkmint.android.model.Audio

interface IAudiosLocalServerView : IMvpView, IErrorView {
    fun displayList(audios: List<Audio>)
    fun notifyListChanged()
    fun notifyItemChanged(index: Int)
    fun notifyItemRemoved(index: Int)
    fun notifyDataAdded(position: Int, count: Int)
    fun displayLoading(loading: Boolean)
    fun displayOptionsDialog(accountId: Long, isReverse: Boolean, isDiscography: Boolean)

    fun onOpenMenu(accountId: Long, position: Int, audio: Audio)
    fun onDownloadAudioNextStage()
    fun onStartAudioDownload(accountId: Long, position: Int, audio: Audio)
    fun onShowBitrate(bitrate: Int, size: Int)
    fun onServiceBindEvent(@PlayerStatus status: Int)
    fun showSuccess()
    fun displayEditFileNameDialog(hash: String, fileName: String)
}