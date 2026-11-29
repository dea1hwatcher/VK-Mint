package com.vkmint.android.db.interfaces

import androidx.annotation.CheckResult
import com.vkmint.android.db.model.entity.DocumentDboEntity
import com.vkmint.android.model.criteria.DocsCriteria
import kotlinx.coroutines.flow.Flow

interface IDocsStorage : IStorage {
    @CheckResult
    fun get(criteria: DocsCriteria): Flow<List<DocumentDboEntity>>

    @CheckResult
    fun store(
        accountId: Long,
        ownerId: Long,
        entities: List<DocumentDboEntity>,
        clearBeforeInsert: Boolean
    ): Flow<Boolean>

    @CheckResult
    fun delete(accountId: Long, docId: Int, ownerId: Long): Flow<Boolean>
}