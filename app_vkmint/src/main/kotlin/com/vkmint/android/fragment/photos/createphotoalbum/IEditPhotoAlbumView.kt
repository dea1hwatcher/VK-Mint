package com.vkmint.android.fragment.photos.createphotoalbum

import com.vkmint.android.api.model.VKApiPhotoAlbum
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.ISteppersView
import com.vkmint.android.model.PhotoAlbum
import com.vkmint.android.view.steppers.impl.CreatePhotoAlbumStepsHost

interface IEditPhotoAlbumView : ISteppersView<CreatePhotoAlbumStepsHost>, IErrorView {
    fun goToAlbum(accountId: Long, album: VKApiPhotoAlbum)
    fun goToEditedAlbum(accountId: Long, album: PhotoAlbum?, ret: Boolean?)
}