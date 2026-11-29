package com.vkmint.android.domain.interfaces

import com.vkmint.android.api.model.response.IgnoreItemResponse
import com.vkmint.android.fragment.search.criteria.NewsFeedCriteria
import com.vkmint.android.model.FeedOwners
import com.vkmint.android.model.News
import com.vkmint.android.model.NewsfeedComment
import com.vkmint.android.model.Owner
import com.vkmint.android.model.Post
import kotlinx.coroutines.flow.Flow

interface IFeedInteractor {
    fun getCachedFeed(accountId: Long): Flow<List<News>>
    fun getActualFeed(
        accountId: Long,
        count: Int,
        startFrom: String?,
        filters: String?,
        maxPhotos: Int?,
        sourceIds: String?
    ): Flow<Pair<List<News>, String?>>

    fun search(
        accountId: Long,
        criteria: NewsFeedCriteria,
        count: Int,
        startFrom: String?
    ): Flow<Pair<List<Post>, String?>>

    fun addBan(accountId: Long, listIds: Collection<Long>): Flow<Int>
    fun ignoreItem(
        accountId: Long,
        type: String?,
        owner_id: Long?,
        item_id: Int?
    ): Flow<IgnoreItemResponse>

    fun deleteBan(accountId: Long, listIds: Collection<Long>): Flow<Int>
    fun getBanned(accountId: Long): Flow<List<Owner>>

    fun getMentions(
        accountId: Long,
        owner_id: Long?,
        count: Int?,
        offset: Int?,
        startTime: Long?,
        endTime: Long?
    ): Flow<Pair<List<NewsfeedComment>, String?>>

    fun getFeedListById(
        accountId: Long,
        dbId: Long,
        refresh: Boolean
    ): Flow<FeedOwners?>
}