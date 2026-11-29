package com.vkmint.android.db.interfaces

import androidx.annotation.CheckResult
import com.vkmint.android.db.model.BanAction
import com.vkmint.android.db.model.UserPatch
import com.vkmint.android.db.model.entity.CommunityDetailsEntity
import com.vkmint.android.db.model.entity.CommunityEntity
import com.vkmint.android.db.model.entity.FriendListEntity
import com.vkmint.android.db.model.entity.OwnerEntities
import com.vkmint.android.db.model.entity.UserDetailsEntity
import com.vkmint.android.db.model.entity.UserEntity
import com.vkmint.android.model.Manager
import com.vkmint.android.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow

interface IOwnersStorage : IStorage {
    fun findFriendsListsByIds(
        accountId: Long,
        userId: Long,
        ids: Collection<Long>
    ): Flow<MutableMap<Long, FriendListEntity>>

    @CheckResult
    fun getLocalizedUserActivity(accountId: Long, userId: Long): Flow<String?>
    fun findUserDboById(accountId: Long, ownerId: Long): Flow<UserEntity?>
    fun findCommunityDboById(accountId: Long, ownerId: Long): Flow<CommunityEntity?>
    fun findUserByDomain(accountId: Long, domain: String?): Flow<UserEntity?>
    fun findCommunityByDomain(accountId: Long, domain: String?): Flow<CommunityEntity?>
    fun findUserDbosByIds(accountId: Long, ids: List<Long>): Flow<List<UserEntity>>
    fun findCommunityDbosByIds(accountId: Long, ids: List<Long>): Flow<List<CommunityEntity>>
    fun storeUserDbos(accountId: Long, users: List<UserEntity>): Flow<Boolean>
    fun storeCommunityDbos(accountId: Long, communityEntities: List<CommunityEntity>): Flow<Boolean>
    fun storeOwnerEntities(accountId: Long, entities: OwnerEntities?): Flow<Boolean>

    @CheckResult
    fun getMissingUserIds(accountId: Long, ids: Collection<Long>): Flow<Collection<Long>>

    @CheckResult
    fun getMissingCommunityIds(accountId: Long, ids: Collection<Long>): Flow<Collection<Long>>
    fun fireBanAction(action: BanAction): Flow<Boolean>
    fun observeBanActions(): SharedFlow<BanAction>
    fun fireManagementChangeAction(manager: Pair<Long, Manager>): Flow<Boolean>
    fun observeManagementChanges(): SharedFlow<Pair<Long, Manager>>
    fun getGroupsDetails(accountId: Long, groupId: Long): Flow<CommunityDetailsEntity?>
    fun storeGroupsDetails(
        accountId: Long,
        groupId: Long,
        dbo: CommunityDetailsEntity
    ): Flow<Boolean>

    fun getUserDetails(accountId: Long, userId: Long): Flow<UserDetailsEntity?>
    fun storeUserDetails(accountId: Long, userId: Long, dbo: UserDetailsEntity): Flow<Boolean>
    fun applyPathes(accountId: Long, patches: List<UserPatch>): Flow<Boolean>
    fun findFriendBirtday(accountId: Long): Flow<List<User>>
}