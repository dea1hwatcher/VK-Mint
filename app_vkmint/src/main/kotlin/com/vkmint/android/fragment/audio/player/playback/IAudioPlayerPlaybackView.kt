package com.vkmint.android.fragment.audio.player.playback

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.media.music.PlayerStatus
import com.vkmint.android.model.Audio

interface IAudioPlayerPlaybackView : IMvpView, IErrorView, IToastView {
    fun displayList(audios: MutableList<Audio>, currentPos: Int)

    fun notifyListChanged()
    fun notifyItemMoved(fromPosition: Int, toPosition: Int)
    fun notifyItemRemoved(index: Int)
    fun notifyItemChanged(index: Int)
    fun notifyDataAdded(position: Int, count: Int)
    fun onStartForPlayList(audios: ArrayList<Audio>, position: Int)
    fun onOpenMenu(accountId: Long, position: Int, audio: Audio)
    fun onAudioLyricsReceived(lyricText: String, audio: Audio)
    fun onDownloadAudioNextStage()
    fun onStartAudioDownload(accountId: Long, position: Int, audio: Audio)
    fun onShowBitrate(duration: Int, size: Long)
    fun onSelectToSendAttachment(audios: ArrayList<Audio>)
    fun onServiceBindEvent(@PlayerStatus status: Int)
}