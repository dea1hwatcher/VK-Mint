package com.vkmint.android.domain.interfaces

import com.vkmint.android.model.Topic
import kotlinx.coroutines.flow.Flow

interface IBoardInteractor {
    fun getCachedTopics(accountId: Long, ownerId: Long): Flow<List<Topic>>
    fun getActualTopics(
        accountId: Long,
        ownerId: Long,
        count: Int,
        offset: Int
    ): Flow<List<Topic>>
}