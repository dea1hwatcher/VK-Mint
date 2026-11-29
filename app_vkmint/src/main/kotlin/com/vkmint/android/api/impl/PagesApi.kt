package com.vkmint.android.api.impl

import com.vkmint.android.api.TokenType
import com.vkmint.android.api.interfaces.IPagesApi
import com.vkmint.android.api.interfaces.providers.IServiceProvider
import com.vkmint.android.api.model.VKApiWikiPage
import com.vkmint.android.api.services.IPagesService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map

internal class PagesApi(accountId: Long, provider: IServiceProvider) :
    AbsApi(accountId, provider), IPagesApi {
    override fun get(
        ownerId: Long,
        pageId: Int,
        global: Boolean?,
        sitePreview: Boolean?,
        title: String?,
        needSource: Boolean?,
        needHtml: Boolean?
    ): Flow<VKApiWikiPage> {
        return provideService(IPagesService(), TokenType.USER)
            .flatMapConcat {
                it.get(
                    ownerId,
                    pageId,
                    integerFromBoolean(global),
                    integerFromBoolean(sitePreview),
                    title,
                    integerFromBoolean(
                        needSource
                    ),
                    integerFromBoolean(needHtml)
                )
                    .map(extractResponseWithErrorHandling())
            }
    }
}