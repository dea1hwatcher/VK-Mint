package com.vkmint.android.domain.interfaces

import com.vkmint.android.api.model.AccessIdPair
import com.vkmint.android.db.model.entity.OwnerEntities
import com.vkmint.android.domain.FetchMode
import com.vkmint.android.fragment.search.criteria.PeopleSearchCriteria
import com.vkmint.android.model.Community
import com.vkmint.android.model.CommunityDetails
import com.vkmint.android.model.Gift
import com.vkmint.android.model.GroupChats
import com.vkmint.android.model.IOwnersBundle
import com.vkmint.android.model.Market
import com.vkmint.android.model.MarketAlbum
import com.vkmint.android.model.Owner
import com.vkmint.android.model.User
import com.vkmint.android.model.UserDetails
import com.vkmint.android.model.UserUpdate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow

interface IOwnersRepository {
    fun findFriendBirtday(accountId: Long): Flow<List<User>>
    fun findBaseOwnersDataAsList(
        accountId: Long,
        ids: Collection<Long>,
        fetchMode: FetchMode
    ): Flow<List<Owner>>

    fun findBaseOwnersDataAsBundle(
        accountId: Long,
        ids: Collection<Long>,
        fetchMode: FetchMode
    ): Flow<IOwnersBundle>

    fun findBaseOwnersDataAsBundle(
        accountId: Long,
        ids: Collection<Long>,
        fetchMode: FetchMode,
        alreadyExists: Collection<Owner>?
    ): Flow<IOwnersBundle>

    fun getBaseOwnerInfo(accountId: Long, ownerId: Long, fetchMode: FetchMode): Flow<Owner>
    fun getFullUserInfo(
        accountId: Long,
        userId: Long,
        fetchMode: FetchMode
    ): Flow<Pair<User?, UserDetails?>>

    fun getMarketAlbums(
        accountId: Long,
        owner_id: Long,
        offset: Int,
        count: Int
    ): Flow<List<MarketAlbum>>

    fun getMarket(
        accountId: Long,
        owner_id: Long,
        album_id: Int?,
        offset: Int,
        count: Int,
        isService: Boolean
    ): Flow<List<Market>>

    fun getGifts(accountId: Long, user_id: Long, count: Int, offset: Int): Flow<List<Gift>>
    fun getMarketById(accountId: Long, ids: Collection<AccessIdPair>): Flow<List<Market>>
    fun getFullCommunityInfo(
        accountId: Long,
        communityId: Long,
        fetchMode: FetchMode
    ): Flow<Pair<Community?, CommunityDetails?>>

    fun cacheActualOwnersData(accountId: Long, ids: Collection<Long>): Flow<Boolean>
    fun getCommunitiesWhereAdmin(
        accountId: Long,
        admin: Boolean,
        editor: Boolean,
        moderator: Boolean
    ): Flow<List<Owner>>

    fun searchPeoples(
        accountId: Long,
        criteria: PeopleSearchCriteria,
        count: Int,
        offset: Int
    ): Flow<List<User>>

    fun insertOwners(accountId: Long, entities: OwnerEntities): Flow<Boolean>
    fun handleStatusChange(accountId: Long, userId: Long, status: String?): Flow<Boolean>

    fun observeUpdates(): SharedFlow<List<UserUpdate>>
    fun report(accountId: Long, userId: Long, type: String?, comment: String?): Flow<Int>
    fun checkAndAddFriend(accountId: Long, userId: Long): Flow<Int>

    fun getGroupChats(
        accountId: Long,
        groupId: Long,
        offset: Int?,
        count: Int?
    ): Flow<List<GroupChats>>
}