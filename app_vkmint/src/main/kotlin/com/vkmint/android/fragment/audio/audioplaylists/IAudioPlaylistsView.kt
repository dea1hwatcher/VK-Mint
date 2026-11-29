package com.vkmint.android.fragment.audio.audioplaylists

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.AudioPlaylist

interface IAudioPlaylistsView : IMvpView, IErrorView, IToastView {
    fun displayData(pages: List<AudioPlaylist>)
    fun notifyDataSetChanged()
    fun notifyItemRemoved(position: Int)
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun doAddAudios(accountId: Long)
    fun showHelper()
}