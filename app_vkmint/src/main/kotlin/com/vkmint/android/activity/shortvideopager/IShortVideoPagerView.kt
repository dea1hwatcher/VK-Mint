package com.vkmint.android.activity.shortvideopager

import androidx.annotation.StringRes
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.media.story.IStoryPlayer
import com.vkmint.android.model.Commented
import com.vkmint.android.model.Video

interface IShortVideoPagerView : IMvpView, IErrorView, IToastView {
    fun displayData(pageCount: Int, selectedIndex: Int)
    fun setAspectRatioAt(position: Int, w: Int, h: Int)
    fun setPreparingProgressVisible(position: Int, preparing: Boolean)
    fun attachDisplayToPlayer(adapterPosition: Int, storyPlayer: IStoryPlayer?)
    fun setToolbarTitle(@StringRes titleRes: Int, vararg params: Any?)
    fun setToolbarSubtitle(shortVideo: Video, accountId: Long)
    fun onShare(shortVideo: Video, accountId: Long)
    fun configHolder(
        adapterPosition: Int,
        progress: Boolean,
        playing: Boolean,
        aspectRatioW: Int,
        aspectRatioH: Int
    )

    fun onNext()
    fun requestWriteExternalStoragePermission()
    fun showMessage(@StringRes message: Int, error: Boolean)
    fun showMessage(message: String, error: Boolean)
    fun updateCount(count: Int)
    fun notifyDataSetChanged()
    fun notifyDataAdded(pos: Int, count: Int)
    fun displayListLoading(loading: Boolean)

    fun displayLikes(count: Int, userLikes: Boolean)
    fun displayCommentCount(count: Int)
    fun showComments(accountId: Long, commented: Commented)
    fun goToLikes(accountId: Long, type: String, ownerId: Long, id: Int)

    fun downloadVideo(video: Video, url: String, res: String)

    fun onUpdateDuration(duration: Long)
    fun onUpdateSpeed(speed: Float)
}
