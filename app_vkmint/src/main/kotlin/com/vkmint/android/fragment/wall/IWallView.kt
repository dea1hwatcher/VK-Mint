package com.vkmint.android.fragment.wall

import android.net.Uri
import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.ISnackbarView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.EditingPostType
import com.vkmint.android.model.LoadMoreState
import com.vkmint.android.model.Owner
import com.vkmint.android.model.Post
import com.vkmint.android.model.Story
import com.vkmint.android.model.TmpSource
import com.vkmint.android.upload.Upload

interface IWallView : IAttachmentsPlacesView, IMvpView, ISnackbarView,
    IErrorView, IToastView {
    fun displayWallData(data: MutableList<Post>)
    fun notifyWallDataSetChanged()
    fun updateStory(stories: MutableList<Story>?)
    fun notifyWallItemChanged(position: Int)
    fun notifyWallDataAdded(position: Int, count: Int)
    fun setupLoadMoreFooter(@LoadMoreState state: Int)
    fun showRefreshing(refreshing: Boolean)
    fun openPhotoAlbums(accountId: Long, ownerId: Long, owner: Owner?)
    fun openAudios(accountId: Long, ownerId: Long, owner: Owner?)
    fun openArticles(accountId: Long, ownerId: Long, owner: Owner?)
    fun openVideosLibrary(
        accountId: Long,
        ownerId: Long,
        owner: Owner?,
        canCommunityUpload: Boolean
    )

    fun goToPostCreation(accountId: Long, ownerId: Long, @EditingPostType postType: Int)
    fun copyToClipboard(label: String?, body: String?)
    fun displayGallery(
        accountId: Long,
        albumId: Int,
        ownerId: Long,
        source: TmpSource,
        position: Int
    )

    fun displayGalleryUnSafe(
        accountId: Long,
        albumId: Int,
        ownerId: Long,
        parcelNativePointer: Long,
        position: Int
    )

    fun goToWallSearch(accountId: Long, ownerId: Long)
    fun openPostEditor(accountId: Long, post: Post)
    fun showAvatarUploadedMessage(accountId: Long, post: Post)
    fun notifyWallItemRemoved(index: Int)
    fun goToConversationAttachments(accountId: Long, ownerId: Long)
    fun goNarratives(accountId: Long, ownerId: Long)
    fun goClips(accountId: Long, ownerId: Long)
    interface IOptionView {
        fun typeOwnerId(id: Long)
        fun setIsMy(my: Boolean)
        fun setIsBlacklistedByMe(blocked: Boolean)
        fun setIsFavorite(favorite: Boolean)
        fun setIsSubscribed(subscribed: Boolean)
    }

    fun doEditStoryPhoto(uri: Uri)

    fun onRequestSkipOffset(accountId: Long, ownerId: Long, wallFilter: Int, currentPos: Int)

    fun notifyUploadItemsAdded(position: Int, count: Int)
    fun notifyUploadItemRemoved(position: Int)
    fun notifyUploadItemChanged(position: Int)
    fun notifyUploadProgressChanged(position: Int, progress: Int, smoothly: Boolean)
    fun setUploadDataVisible(visible: Boolean)
    fun displayUploads(data: List<Upload>)
    fun goMentions(accountId: Long, ownerId: Long)
}