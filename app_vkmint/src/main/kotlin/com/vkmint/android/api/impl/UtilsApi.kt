package com.vkmint.android.api.impl

import com.vkmint.android.api.TokenType
import com.vkmint.android.api.interfaces.IUtilsApi
import com.vkmint.android.api.interfaces.providers.IServiceProvider
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiCheckedLink
import com.vkmint.android.api.model.VKApiShortLink
import com.vkmint.android.api.model.response.ResolveDomailResponse
import com.vkmint.android.api.model.response.VKApiChatResponse
import com.vkmint.android.api.model.response.VKApiLinkResponse
import com.vkmint.android.api.services.IUtilsService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map

internal class UtilsApi(accountId: Long, provider: IServiceProvider) :
    AbsApi(accountId, provider), IUtilsApi {
    override fun resolveScreenName(screenName: String?): Flow<ResolveDomailResponse> {
        return provideService(
            IUtilsService(),
            TokenType.USER,
            TokenType.COMMUNITY
        )
            .flatMapConcat {
                it.resolveScreenName(screenName)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getShortLink(url: String?, t_private: Int?): Flow<VKApiShortLink> {
        return provideService(
            IUtilsService(),
            TokenType.USER,
            TokenType.COMMUNITY
        )
            .flatMapConcat {
                it.getShortLink(url, t_private)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getLastShortenedLinks(count: Int?, offset: Int?): Flow<Items<VKApiShortLink>> {
        return provideService(IUtilsService(), TokenType.USER)
            .flatMapConcat {
                it.getLastShortenedLinks(count, offset)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun deleteFromLastShortened(key: String?): Flow<Int> {
        return provideService(IUtilsService(), TokenType.USER)
            .flatMapConcat {
                it.deleteFromLastShortened(key)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun checkLink(url: String?): Flow<VKApiCheckedLink> {
        return provideService(
            IUtilsService(),
            TokenType.USER,
            TokenType.COMMUNITY
        )
            .flatMapConcat {
                it.checkLink(url)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun joinChatByInviteLink(link: String?): Flow<VKApiChatResponse> {
        return provideService(IUtilsService(), TokenType.USER)
            .flatMapConcat {
                it.joinChatByInviteLink(link)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getInviteLink(peer_id: Long?, reset: Int?): Flow<VKApiLinkResponse> {
        return provideService(IUtilsService(), TokenType.USER, TokenType.COMMUNITY)
            .flatMapConcat {
                it.getInviteLink(peer_id, reset)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun customScript(code: String?): Flow<Int> {
        return provideService(
            IUtilsService(),
            TokenType.USER,
            TokenType.COMMUNITY
        )
            .flatMapConcat {
                it.customScript(code)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getServerTime(): Flow<Long> {
        return provideService(
            IUtilsService(),
            TokenType.USER,
            TokenType.COMMUNITY
        )
            .flatMapConcat {
                it.getServerTime()
                    .map(extractResponseWithErrorHandling())
            }
    }
}