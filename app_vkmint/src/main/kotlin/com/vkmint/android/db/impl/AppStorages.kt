package com.vkmint.android.db.impl

import android.content.Context
import android.content.ContextWrapper
import com.vkmint.android.db.interfaces.IAttachmentsStorage
import com.vkmint.android.db.interfaces.ICommentsStorage
import com.vkmint.android.db.interfaces.IDatabaseStore
import com.vkmint.android.db.interfaces.IDialogsStorage
import com.vkmint.android.db.interfaces.IDocsStorage
import com.vkmint.android.db.interfaces.IFaveStorage
import com.vkmint.android.db.interfaces.IFeedStorage
import com.vkmint.android.db.interfaces.IFeedbackStorage
import com.vkmint.android.db.interfaces.ILocalMediaStorage
import com.vkmint.android.db.interfaces.IMessagesStorage
import com.vkmint.android.db.interfaces.IOwnersStorage
import com.vkmint.android.db.interfaces.IPhotoAlbumsStorage
import com.vkmint.android.db.interfaces.IPhotosStorage
import com.vkmint.android.db.interfaces.IRelativeshipStorage
import com.vkmint.android.db.interfaces.IStickersStorage
import com.vkmint.android.db.interfaces.IStorages
import com.vkmint.android.db.interfaces.ITempDataStorage
import com.vkmint.android.db.interfaces.ITopicsStore
import com.vkmint.android.db.interfaces.IVideoAlbumsStorage
import com.vkmint.android.db.interfaces.IVideoStorage
import com.vkmint.android.db.interfaces.IWallStorage

class AppStorages(base: Context) : ContextWrapper(base), IStorages {
    private val _tempData: ITempDataStorage by lazy {
        TempDataStorage(this)
    }
    private val _owners: IOwnersStorage by lazy {
        OwnersStorage(this)
    }
    private val _feed: IFeedStorage by lazy {
        FeedStorage(this)
    }
    private val _relativeShip: IRelativeshipStorage by lazy {
        RelativeshipStorage(this)
    }
    private val _photos: IPhotosStorage by lazy {
        PhotosStorage(this)
    }
    private val _fave: IFaveStorage by lazy {
        FaveStorage(this)
    }
    private val _wall: IWallStorage by lazy {
        WallStorage(this)
    }
    private val _messages: IMessagesStorage by lazy {
        MessagesStorage(this)
    }
    private val _dialogs: IDialogsStorage by lazy {
        DialogsStorage(this)
    }
    private val _feedback: IFeedbackStorage by lazy {
        FeedbackStorage(this)
    }
    private val _localMedia: ILocalMediaStorage by lazy {
        LocalMediaStorage(this)
    }
    private val _attachments: IAttachmentsStorage by lazy {
        AttachmentsStorage(this)
    }

    private val _video: IVideoStorage by lazy {
        VideoStorage(this)
    }

    private val _videoAlbums: IVideoAlbumsStorage by lazy {
        VideoAlbumsStorage(this)
    }

    private val _comments: ICommentsStorage by lazy {
        CommentsStorage(this)
    }

    private val _photoAlbums: IPhotoAlbumsStorage by lazy {
        PhotoAlbumsStorage(this)
    }

    private val _topics: ITopicsStore by lazy {
        TopicsStorage(this)
    }

    private val _docs: IDocsStorage by lazy {
        DocsStorage(this)
    }

    private val _stickers: IStickersStorage by lazy {
        StickersStorage(this)
    }
    private val _database: IDatabaseStore by lazy {
        DatabaseStorage(this)
    }


    override fun comments(): ICommentsStorage {
        return _comments
    }

    override fun photoAlbums(): IPhotoAlbumsStorage {
        return _photoAlbums
    }

    override fun topics(): ITopicsStore {
        return _topics
    }

    override fun docs(): IDocsStorage {
        return _docs
    }

    override fun stickers(): IStickersStorage {
        return _stickers
    }

    override fun database(): IDatabaseStore {
        return _database
    }

    override fun tempStore(): ITempDataStorage {
        return _tempData
    }

    override fun videoAlbums(): IVideoAlbumsStorage {
        return _videoAlbums
    }

    override fun videos(): IVideoStorage {
        return _video
    }

    override fun attachments(): IAttachmentsStorage {
        return _attachments
    }

    override fun localMedia(): ILocalMediaStorage {
        return _localMedia
    }

    override fun notifications(): IFeedbackStorage {
        return _feedback
    }

    override fun dialogs(): IDialogsStorage {
        return _dialogs
    }

    override fun messages(): IMessagesStorage {
        return _messages
    }

    override fun wall(): IWallStorage {
        return _wall
    }

    override fun fave(): IFaveStorage {
        return _fave
    }

    override fun photos(): IPhotosStorage {
        return _photos
    }

    override fun relativeship(): IRelativeshipStorage {
        return _relativeShip
    }

    override fun feed(): IFeedStorage {
        return _feed
    }

    override fun owners(): IOwnersStorage {
        return _owners
    }
}