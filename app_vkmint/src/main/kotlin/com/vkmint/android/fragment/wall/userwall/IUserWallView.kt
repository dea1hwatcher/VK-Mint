package com.vkmint.android.fragment.wall.userwall

import androidx.annotation.DrawableRes
import com.vkmint.android.fragment.base.core.IProgressView
import com.vkmint.android.fragment.wall.IWallView
import com.vkmint.android.model.FriendsCounters
import com.vkmint.android.model.Owner
import com.vkmint.android.model.PostFilter
import com.vkmint.android.model.User
import com.vkmint.android.model.UserDetails

interface IUserWallView : IWallView, IProgressView {
    fun displayWallFilters(filters: MutableList<PostFilter>)
    fun notifyWallFiltersChanged()
    fun setupPrimaryActionButton(@DrawableRes resourceId: Int?)
    fun openFriends(accountId: Long, userId: Long, tab: Int, counters: FriendsCounters?)
    fun openGroups(accountId: Long, userId: Long, user: User?)
    fun openGifts(accountId: Long, ownerId: Long, owner: Owner?)
    fun showEditStatusDialog(initialValue: String?)
    fun showAddToFriendsMessageDialog()
    fun showDeleteFromFriendsMessageDialog()
    fun showUnbanMessageDialog()
    fun showAvatarContextMenu(canUploadAvatar: Boolean)
    fun showMention(accountId: Long, ownerId: Long)
    fun displayCounters(
        friends: Int,
        mutual: Int,
        followers: Int,
        groups: Int,
        photos: Int,
        audios: Int,
        videos: Int,
        articles: Int,
        products: Int,
        gifts: Int,
        products_services: Int,
        narratives: Int,
        clips: Int
    )

    fun displayUserStatus(statusText: String?, swAudioIcon: Boolean)
    fun invalidateOptionsMenu()
    fun displayBaseUserInfo(user: User)
    fun openUserDetails(accountId: Long, user: User, details: UserDetails)

    fun displayUserCover(blacklisted: Boolean, resource: String?, supportOpen: Boolean)
}