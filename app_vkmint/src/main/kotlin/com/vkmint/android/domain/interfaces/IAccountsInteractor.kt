package com.vkmint.android.domain.interfaces

import android.content.Context
import com.vkmint.android.api.model.RefreshToken
import com.vkmint.android.api.model.VKApiProcessAuthCode
import com.vkmint.android.api.model.VKApiProfileInfo
import com.vkmint.android.api.model.response.PushSettingsResponse.ConversationsPush.ConversationPushItem
import com.vkmint.android.model.Account
import com.vkmint.android.model.BannedPart
import com.vkmint.android.model.ContactConversation
import com.vkmint.android.model.Owner
import kotlinx.coroutines.flow.Flow

interface IAccountsInteractor {
    fun getBanned(accountId: Long, count: Int, offset: Int): Flow<BannedPart>
    fun banOwners(accountId: Long, owners: Collection<Owner>): Flow<Boolean>
    fun unbanOwner(accountId: Long, ownerId: Long): Flow<Boolean>
    fun changeStatus(accountId: Long, status: String?): Flow<Boolean>
    fun setOffline(accountId: Long): Flow<Boolean>
    fun setOnline(accountId: Long): Flow<Boolean>
    fun getProfileInfo(accountId: Long): Flow<VKApiProfileInfo>
    fun getPushSettings(accountId: Long): Flow<List<ConversationPushItem>>
    fun saveProfileInfo(
        accountId: Long,
        first_name: String?,
        last_name: String?,
        maiden_name: String?,
        screen_name: String?,
        bdate: String?,
        home_town: String?,
        sex: Int?
    ): Flow<Int>

    fun getAll(refresh: Boolean): Flow<List<Account>>

    fun importMessagesContacts(
        accountId: Long,
        context: Context,
        offset: Int?,
        count: Int?
    ): Flow<List<ContactConversation>>

    fun processAuthCode(
        accountId: Long,
        auth_code: String, action: Int
    ): Flow<VKApiProcessAuthCode>

    fun getContactList(
        accountId: Long,
        offset: Int?,
        count: Int?
    ): Flow<List<ContactConversation>>

    fun resetMessagesContacts(
        accountId: Long,
        offset: Int?,
        count: Int?
    ): Flow<List<ContactConversation>>

    fun refreshToken(
        accountId: Long,
        receipt: String?,
        receipt2: String?,
        nonce: String?,
        timestamp: Long?
    ): Flow<RefreshToken>

    fun getExchangeToken(
        accountId: Long
    ): Flow<RefreshToken>

    fun validateAction(accountId: Long, confirm: Boolean, hash: String): Flow<Boolean>
}