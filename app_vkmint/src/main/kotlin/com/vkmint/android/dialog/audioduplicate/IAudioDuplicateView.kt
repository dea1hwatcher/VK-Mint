package com.vkmint.android.dialog.audioduplicate

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Audio

interface IAudioDuplicateView : IMvpView, IErrorView {
    fun displayData(newAudio: Audio, oldAudio: Audio)
    fun setOldBitrate(bitrate: Int?)
    fun setNewBitrate(bitrate: Int?)
    fun updateShowBitrate(needShow: Boolean)
}