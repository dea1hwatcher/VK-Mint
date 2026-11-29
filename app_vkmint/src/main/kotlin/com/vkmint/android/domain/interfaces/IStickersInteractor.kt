package com.vkmint.android.domain.interfaces

import android.content.Context
import com.vkmint.android.api.model.response.HasNewStickersResponse
import com.vkmint.android.model.Sticker
import com.vkmint.android.model.StickerSet
import kotlinx.coroutines.flow.Flow

interface IStickersInteractor {
    fun receiveAndStoreCustomStickerSets(accountId: Long): Flow<Boolean>
    fun receiveAndStoreStickerSets(accountId: Long): Flow<Boolean>
    fun getStickerSets(accountId: Long): Flow<List<StickerSet>>
    fun getKeywordsStickers(accountId: Long, s: String): Flow<List<Sticker>>
    fun placeToStickerCache(context: Context): Flow<Boolean>
    fun hasNewStickers(accountId: Long): Flow<HasNewStickersResponse>
}