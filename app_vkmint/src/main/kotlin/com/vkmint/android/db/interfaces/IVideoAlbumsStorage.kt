package com.vkmint.android.db.interfaces

import com.vkmint.android.db.model.entity.VideoAlbumDboEntity
import com.vkmint.android.model.VideoAlbumCriteria
import kotlinx.coroutines.flow.Flow

interface IVideoAlbumsStorage : IStorage {
    fun findByCriteria(criteria: VideoAlbumCriteria): Flow<List<VideoAlbumDboEntity>>
    fun insertData(
        accountId: Long,
        ownerId: Long,
        data: List<VideoAlbumDboEntity>,
        invalidateBefore: Boolean
    ): Flow<Boolean>
}