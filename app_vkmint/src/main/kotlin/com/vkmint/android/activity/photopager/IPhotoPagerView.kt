package com.vkmint.android.activity.photopager

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.Commented
import com.vkmint.android.model.Photo

interface IPhotoPagerView : IMvpView, IErrorView, IToastView {
    fun goToLikesList(accountId: Long, ownerId: Long, photoId: Int)
    fun setupLikeButton(visible: Boolean, like: Boolean, likes: Int)
    fun setupWithUserButton(users: Int)
    fun setupShareButton(visible: Boolean, reposts: Int)
    fun setupCommentsButton(visible: Boolean, count: Int)
    fun displayPhotos(photos: List<Photo>, initialIndex: Int)
    fun setToolbarTitle(currentIndex: Int, count: Int)
    fun setToolbarSubtitle(subtitle: String?)
    fun sharePhoto(accountId: Long, photo: Photo)
    fun postToMyWall(photo: Photo, accountId: Long)
    fun requestWriteToExternalStoragePermission()
    fun setButtonRestoreVisible(visible: Boolean)
    fun setupOptionMenu(canSaveYourself: Boolean, canDelete: Boolean)
    fun goToComments(accountId: Long, commented: Commented)
    fun displayPhotoListLoading(loading: Boolean)
    fun setButtonsBarVisible(visible: Boolean)
    fun setIsFullScreen(fullScreen: Boolean)
    fun setToolbarVisible(visible: Boolean)
    fun rebindPhotoAt(position: Int)
    fun rebindPhotoAtPartial(position: Int)
    fun closeOnly()
    fun returnInfo(position: Int, parcelNativePtr: Long)
    fun returnOnlyPos(position: Int)
}
