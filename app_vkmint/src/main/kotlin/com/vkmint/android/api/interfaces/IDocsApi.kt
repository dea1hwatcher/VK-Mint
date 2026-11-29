package com.vkmint.android.api.interfaces

import androidx.annotation.CheckResult
import com.vkmint.android.api.model.AccessIdPair
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiDoc
import com.vkmint.android.api.model.server.VKApiDocsUploadServer
import kotlinx.coroutines.flow.Flow

interface IDocsApi {
    @CheckResult
    fun delete(ownerId: Long?, docId: Int): Flow<Boolean>

    @CheckResult
    fun add(ownerId: Long, docId: Int, accessKey: String?): Flow<Int>

    @CheckResult
    fun getById(pairs: Collection<AccessIdPair>): Flow<List<VKApiDoc>>

    @CheckResult
    fun search(query: String?, count: Int?, offset: Int?): Flow<Items<VKApiDoc>>

    @CheckResult
    fun save(file: String?, title: String?, tags: String?): Flow<VKApiDoc.Entry>

    @CheckResult
    fun getUploadServer(type: String?, groupId: Long?): Flow<VKApiDocsUploadServer>

    @CheckResult
    fun get(
        ownerId: Long?,
        count: Int?,
        offset: Int?,
        type: Int?
    ): Flow<Items<VKApiDoc>>
}