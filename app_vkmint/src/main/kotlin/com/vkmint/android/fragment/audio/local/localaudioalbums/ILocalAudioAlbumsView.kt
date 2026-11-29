package com.vkmint.android.fragment.audio.local.localaudioalbums

import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.LocalImageAlbum

interface ILocalAudioAlbumsView : IMvpView {
    fun displayData(data: List<LocalImageAlbum>)
    fun setEmptyTextVisible(visible: Boolean)
    fun displayProgress(loading: Boolean)
    fun openAlbum(album: LocalImageAlbum)
    fun notifyDataChanged()
    fun requestReadExternalStoragePermission()

    fun updateCurrentId(currentId: Int)
}
