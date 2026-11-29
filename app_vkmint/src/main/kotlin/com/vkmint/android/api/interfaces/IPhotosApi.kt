package com.vkmint.android.api.interfaces

import androidx.annotation.CheckResult
import com.vkmint.android.api.model.AccessIdPair
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiComment
import com.vkmint.android.api.model.VKApiPhoto
import com.vkmint.android.api.model.VKApiPhotoAlbum
import com.vkmint.android.api.model.VKApiPhotoTags
import com.vkmint.android.api.model.VKApiPrivacy
import com.vkmint.android.api.model.interfaces.IAttachmentToken
import com.vkmint.android.api.model.response.DefaultCommentsResponse
import com.vkmint.android.api.model.response.UploadChatPhotoResponse
import com.vkmint.android.api.model.response.UploadOwnerPhotoResponse
import com.vkmint.android.api.model.server.VKApiChatPhotoUploadServer
import com.vkmint.android.api.model.server.VKApiOwnerPhotoUploadServer
import com.vkmint.android.api.model.server.VKApiPhotoMessageServer
import com.vkmint.android.api.model.server.VKApiUploadServer
import com.vkmint.android.api.model.server.VKApiWallUploadServer
import kotlinx.coroutines.flow.Flow

interface IPhotosApi {
    @CheckResult
    fun deleteAlbum(albumId: Int, groupId: Long?): Flow<Boolean>

    @CheckResult
    fun restore(ownerId: Long?, photoId: Int): Flow<Boolean>

    @CheckResult
    fun delete(ownerId: Long?, photoId: Int): Flow<Boolean>

    @CheckResult
    fun deleteComment(ownerId: Long?, commentId: Int): Flow<Boolean>

    @CheckResult
    fun restoreComment(ownerId: Long?, commentId: Int): Flow<Boolean>

    @CheckResult
    fun editComment(
        ownerId: Long?, commentId: Int, message: String?,
        attachments: Collection<IAttachmentToken>?
    ): Flow<Boolean>

    @CheckResult
    fun createAlbum(
        title: String?, groupId: Long?, description: String?,
        privacyView: VKApiPrivacy?, privacyComment: VKApiPrivacy?,
        uploadByAdminsOnly: Boolean?, commentsDisabled: Boolean?
    ): Flow<VKApiPhotoAlbum>

    @CheckResult
    fun editAlbum(
        albumId: Int, title: String?, description: String?, ownerId: Long?,
        privacyView: VKApiPrivacy?, privacyComment: VKApiPrivacy?,
        uploadByAdminsOnly: Boolean?, commentsDisabled: Boolean?
    ): Flow<Boolean>

    @CheckResult
    fun copy(ownerId: Long, photoId: Int, accessKey: String?): Flow<Int>

    @CheckResult
    fun createComment(
        ownerId: Long?, photoId: Int, fromGroup: Boolean?, message: String?,
        replyToComment: Int?, attachments: Collection<IAttachmentToken>?,
        stickerId: Int?, accessKey: String?, generatedUniqueId: Int?
    ): Flow<Int>

    @CheckResult
    fun getComments(
        ownerId: Long?, photoId: Int, needLikes: Boolean?,
        startCommentId: Int?, offset: Int?, count: Int?, sort: String?,
        accessKey: String?, extended: Boolean?, fields: String?
    ): Flow<DefaultCommentsResponse>

    @CheckResult
    fun getById(ids: Collection<AccessIdPair>): Flow<List<VKApiPhoto>>

    @CheckResult
    fun getUploadServer(albumId: Int, groupId: Long?): Flow<VKApiUploadServer>

    @CheckResult
    fun saveOwnerPhoto(
        photo: String?
    ): Flow<UploadOwnerPhotoResponse>

    @CheckResult
    fun getOwnerPhotoUploadServer(ownerId: Long): Flow<VKApiOwnerPhotoUploadServer>

    @CheckResult
    fun getChatUploadServer(chatId: Long): Flow<VKApiChatPhotoUploadServer>

    @CheckResult
    fun setChatPhoto(file: String?): Flow<UploadChatPhotoResponse>

    @CheckResult
    fun saveWallPhoto(
        userId: Long?,
        groupId: Long?,
        photo: String?,
        latitude: Double?,
        longitude: Double?,
        caption: String?
    ): Flow<List<VKApiPhoto>>

    @CheckResult
    fun getWallUploadServer(groupId: Long?): Flow<VKApiWallUploadServer>

    @CheckResult
    fun save(
        albumId: Int, groupId: Long?, photosList: String?,
        latitude: Double?, longitude: Double?, caption: String?
    ): Flow<List<VKApiPhoto>>

    @CheckResult
    fun get(
        ownerId: Long?, albumId: String?, photoIds: Collection<Int>?, rev: Boolean?,
        offset: Int?, count: Int?
    ): Flow<Items<VKApiPhoto>>

    @CheckResult
    fun getUsersPhoto(
        ownerId: Long?,
        extended: Int?,
        sort: Int?,
        offset: Int?,
        count: Int?
    ): Flow<Items<VKApiPhoto>>

    @CheckResult
    fun getAll(
        ownerId: Long?,
        extended: Int?,
        photoSizes: Int?,
        offset: Int?,
        count: Int?
    ): Flow<Items<VKApiPhoto>>

    @CheckResult
    fun getMessagesUploadServer(): Flow<VKApiPhotoMessageServer>

    @CheckResult
    fun saveMessagesPhoto(photo: String?): Flow<List<VKApiPhoto>>

    @CheckResult
    fun getAlbums(
        ownerId: Long?, albumIds: Collection<Int>?, offset: Int?,
        count: Int?, needSystem: Boolean?, needCovers: Boolean?
    ): Flow<Items<VKApiPhotoAlbum>>

    @CheckResult
    fun getTags(ownerId: Long?, photoId: Int?, accessKey: String?): Flow<List<VKApiPhotoTags>>

    @CheckResult
    fun getAllComments(
        ownerId: Long?,
        albumId: Int?,
        needLikes: Int?,
        offset: Int?,
        count: Int?
    ): Flow<Items<VKApiComment>>

    @CheckResult
    fun search(
        q: String?,
        latGps: Double?,
        longGps: Double?,
        sort: Int?,
        radius: Int?,
        startTime: Long?,
        endTime: Long?,
        offset: Int?,
        count: Int?
    ): Flow<Items<VKApiPhoto>>
}
