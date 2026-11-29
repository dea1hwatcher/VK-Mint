package com.vkmint.android.api.interfaces

import com.vkmint.android.api.model.Dictionary
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiSticker
import com.vkmint.android.api.model.VKApiStickerNotFull
import com.vkmint.android.api.model.VKApiStickerSet
import com.vkmint.android.api.model.VKApiStickersKeywords
import com.vkmint.android.api.model.response.HasNewStickersResponse
import kotlinx.coroutines.flow.Flow

interface IStoreApi {
    fun getStickerKeywords(chunk: Int, chunksHash: String?): Flow<Dictionary<VKApiStickersKeywords>>
    val stickersSets: Flow<Items<VKApiStickerSet.Product>>
    val recentStickers: Flow<Items<VKApiSticker>>
    val hasNewStickers: Flow<HasNewStickersResponse>
    fun getStickers(stickers: List<VKApiStickerNotFull>): Flow<List<VKApiSticker>>
}