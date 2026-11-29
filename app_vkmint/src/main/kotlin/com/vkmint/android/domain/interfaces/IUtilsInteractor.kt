package com.vkmint.android.domain.interfaces

import com.vkmint.android.api.model.VKApiCheckedLink
import com.vkmint.android.api.model.response.VKApiChatResponse
import com.vkmint.android.api.model.response.VKApiLinkResponse
import com.vkmint.android.model.Owner
import com.vkmint.android.model.Privacy
import com.vkmint.android.model.ShortLink
import com.vkmint.android.model.SimplePrivacy
import kotlinx.coroutines.flow.Flow

interface IUtilsInteractor {
    fun createFullPrivacies(
        accountId: Long,
        orig: Map<Int, SimplePrivacy>
    ): Flow<Map<Int, Privacy>>

    fun resolveDomain(accountId: Long, domain: String?): Flow<Owner?>
    fun getShortLink(accountId: Long, url: String?, t_private: Int?): Flow<ShortLink>
    fun getLastShortenedLinks(accountId: Long, count: Int?, offset: Int?): Flow<List<ShortLink>>
    fun deleteFromLastShortened(accountId: Long, key: String?): Flow<Int>
    fun checkLink(accountId: Long, url: String?): Flow<VKApiCheckedLink>
    fun joinChatByInviteLink(accountId: Long, link: String?): Flow<VKApiChatResponse>
    fun getInviteLink(accountId: Long, peer_id: Long?, reset: Int?): Flow<VKApiLinkResponse>
    fun customScript(accountId: Long, code: String?): Flow<Int>
    fun getServerTime(accountId: Long): Flow<Long>
}