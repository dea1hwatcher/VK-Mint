package com.vkmint.android.fragment.wall.userdetails

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Owner
import com.vkmint.android.model.Peer
import com.vkmint.android.model.Photo
import com.vkmint.android.model.User
import com.vkmint.android.model.menu.AdvancedItem

interface IUserDetailsView : IMvpView, IErrorView {
    fun displayData(items: List<AdvancedItem>)
    fun notifyChanges()
    fun notifyItemChanged(pos: Int)
    fun notifyItemInserted(pos: Int)
    fun displayToolbarTitle(user: User?)
    fun openOwnerProfile(accountId: Long, ownerId: Long, owner: Owner?)
    fun onPhotosLoaded(photo: Photo)
    fun openPhotoAlbum(
        accountId: Long,
        ownerId: Long,
        albumId: Int,
        photos: ArrayList<Photo>,
        position: Int
    )

    fun openChatWith(accountId: Long, messagesOwnerId: Long, peer: Peer)
    fun openPhotoUser(user: User)
}