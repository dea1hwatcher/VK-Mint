package com.vkmint.android.api.impl

import com.vkmint.android.api.TokenType
import com.vkmint.android.api.interfaces.IStoreApi
import com.vkmint.android.api.interfaces.providers.IServiceProvider
import com.vkmint.android.api.model.Dictionary
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiSticker
import com.vkmint.android.api.model.VKApiStickerNotFull
import com.vkmint.android.api.model.VKApiStickerSet
import com.vkmint.android.api.model.VKApiStickersKeywords
import com.vkmint.android.api.model.response.HasNewStickersResponse
import com.vkmint.android.api.services.IStoreService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map

internal class StoreApi(accountId: Long, provider: IServiceProvider) :
    AbsApi(accountId, provider), IStoreApi {
    override fun getStickerKeywords(
        chunk: Int,
        chunksHash: String?
    ): Flow<Dictionary<VKApiStickersKeywords>> {
        return provideService(IStoreService(), TokenType.USER)
            .flatMapConcat {
                it.getStickersKeywords(chunk, chunksHash)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override val stickersSets: Flow<Items<VKApiStickerSet.Product>>
        get() = provideService(IStoreService(), TokenType.USER)
            .flatMapConcat {
                it.getStickersSets()
                    .map(extractResponseWithErrorHandling())
            }
    override val recentStickers: Flow<Items<VKApiSticker>>
        get() = provideService(IStoreService(), TokenType.USER)
            .flatMapConcat {
                it.getRecentStickers()
                    .map(extractResponseWithErrorHandling())
            }
    override val hasNewStickers: Flow<HasNewStickersResponse>
        get() = provideService(IStoreService(), TokenType.USER)
            .flatMapConcat {
                it.hasNewStickers()
                    .map(extractResponseWithErrorHandling())
            }

    override fun getStickers(stickers: List<VKApiStickerNotFull>): Flow<List<VKApiSticker>> {
        val ids = ArrayList<Int>(stickers.size)
        for (i in stickers) {
            ids.add(i.stickerId)
        }
        val stickerString = join(ids, ",") { it.toString() }
        return provideService(IStoreService(), TokenType.USER)
            .flatMapConcat {
                it.getStickers(stickerString)
                    .map(extractResponseWithErrorHandling())
            }
    }
}