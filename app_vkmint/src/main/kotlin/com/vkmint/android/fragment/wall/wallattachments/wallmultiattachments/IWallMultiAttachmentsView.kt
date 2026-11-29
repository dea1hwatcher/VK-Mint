package com.vkmint.android.fragment.wall.wallattachments.wallmultiattachments

import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Document
import com.vkmint.android.model.Link
import com.vkmint.android.model.Photo
import com.vkmint.android.model.PhotoAlbum
import com.vkmint.android.model.Post
import com.vkmint.android.model.TmpSource
import com.vkmint.android.model.Video

interface IWallMultiAttachmentsView : IMvpView, IErrorView,
    IAttachmentsPlacesView {
    fun notifyDataRemoved(@AttachmentWallType type: Int, position: Int, count: Int)
    fun notifyDataAdded(@AttachmentWallType type: Int, position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun toolbarTitle(title: String)
    fun toolbarSubtitle(subtitle: String)
    fun onSetLoadingStatus(isLoad: Int)
    fun openPostEditor(accountId: Long, post: Post)

    fun goToTempPhotosGallery(accountId: Long, source: TmpSource, index: Int)
    fun goToTempPhotosGallery(accountId: Long, ptr: Long, index: Int)

    fun onUpdateCurrentPage(@AttachmentWallType type: Int)
    fun resolveEmptyText(@AttachmentWallType type: Int)

    fun openAllComments(accountId: Long, ownerId: Long, posts: ArrayList<Int>)

    fun displayAudioData(posts: MutableList<Post>)
    fun displayDocsData(docs: MutableList<Document>)
    fun displayLinksData(links: MutableList<Link>)
    fun displayPhotoAlbumsData(photoAlbums: MutableList<PhotoAlbum>)
    fun displayPhotoData(photos: MutableList<Photo>)
    fun displayVideoData(videos: MutableList<Video>)
    fun displayPostsWithCommentsData(posts: MutableList<Post>)
}
