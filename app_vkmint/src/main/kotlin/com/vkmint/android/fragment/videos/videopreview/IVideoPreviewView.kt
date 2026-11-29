package com.vkmint.android.fragment.videos.videopreview

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.Commented
import com.vkmint.android.model.Owner
import com.vkmint.android.model.Video

interface IVideoPreviewView : IMvpView, IErrorView, IToastView {
    fun displayLoading()
    fun displayLoadingError()
    fun displayVideoInfo(video: Video)
    fun displayLikes(count: Int, userLikes: Boolean)
    fun setCommentButtonVisible(visible: Boolean)
    fun displayCommentCount(count: Int)
    fun showSuccessToast()
    fun showOwnerWall(accountId: Long, ownerId: Long)
    fun showSubtitle(subtitle: String?)
    fun showComments(accountId: Long, commented: Commented)
    fun displayShareDialog(accountId: Long, video: Video, canPostToMyWall: Boolean)
    fun showVideoPlayMenu(accountId: Long, video: Video)
    fun goToLikes(accountId: Long, type: String, ownerId: Long, id: Int)
    fun displayOwner(owner: Owner)
    interface IOptionView {
        fun setCanAdd(can: Boolean)
        fun setIsMy(my: Boolean)
    }
}