package com.vkmint.android.db.interfaces

import com.vkmint.android.db.model.entity.NewsDboEntity
import com.vkmint.android.db.model.entity.OwnerEntities
import com.vkmint.android.model.criteria.FeedCriteria
import kotlinx.coroutines.flow.Flow

interface IFeedStorage : IStorage {
    fun findByCriteria(criteria: FeedCriteria): Flow<List<NewsDboEntity>>
    fun store(
        accountId: Long,
        data: List<NewsDboEntity>,
        owners: OwnerEntities?,
        clearBeforeStore: Boolean
    ): Flow<IntArray>
}
