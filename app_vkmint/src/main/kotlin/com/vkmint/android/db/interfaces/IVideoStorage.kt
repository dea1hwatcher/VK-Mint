package com.vkmint.android.db.interfaces

import androidx.annotation.CheckResult
import com.vkmint.android.db.model.entity.VideoDboEntity
import com.vkmint.android.model.VideoCriteria
import kotlinx.coroutines.flow.Flow

interface IVideoStorage : IStorage {
    @CheckResult
    fun findByCriteria(criteria: VideoCriteria): Flow<List<VideoDboEntity>>

    @CheckResult
    fun insertData(
        accountId: Long,
        ownerId: Long,
        albumId: Int,
        videos: List<VideoDboEntity>,
        invalidateBefore: Boolean
    ): Flow<Boolean>
}