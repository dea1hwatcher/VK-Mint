package com.vkmint.android.activity.storypager

import androidx.annotation.StringRes
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.media.story.IStoryPlayer
import com.vkmint.android.model.Story
import com.vkmint.android.model.Video

interface IStoryPagerView : IMvpView, IErrorView, IToastView {
    fun displayData(pageCount: Int, selectedIndex: Int)
    fun setAspectRatioAt(position: Int, w: Int, h: Int)
    fun setPreparingProgressVisible(position: Int, preparing: Boolean)
    fun attachDisplayToPlayer(adapterPosition: Int, storyPlayer: IStoryPlayer?)
    fun setToolbarTitle(@StringRes titleRes: Int, vararg params: Any?)
    fun setToolbarSubtitle(story: Story, accountId: Long)
    fun onShare(story: Story, accountId: Long)
    fun configHolder(
        adapterPosition: Int,
        progress: Boolean,
        playing: Boolean,
        aspectRatioW: Int,
        aspectRatioH: Int
    )

    fun onNext()
    fun requestWriteExternalStoragePermission()
    fun downloadPhoto(url: String, dir: String, file: String)
    fun downloadVideo(video: Video, url: String, res: String)

    fun updateCount(count: Int)
    fun notifyDataSetChanged()
    fun displayListLoading(loading: Boolean)
    fun endAction()

    fun onUpdateDuration(isVideo: Boolean, duration: Long)
    fun onUpdateSpeed(speed: Float)
}
