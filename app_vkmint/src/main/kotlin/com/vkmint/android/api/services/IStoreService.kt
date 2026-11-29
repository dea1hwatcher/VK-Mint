package com.vkmint.android.api.services

import com.vkmint.android.api.model.Dictionary
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiSticker
import com.vkmint.android.api.model.VKApiStickerSet
import com.vkmint.android.api.model.VKApiStickersKeywords
import com.vkmint.android.api.model.response.BaseResponse
import com.vkmint.android.api.model.response.HasNewStickersResponse
import com.vkmint.android.api.rest.IServiceRest
import kotlinx.coroutines.flow.Flow

class IStoreService : IServiceRest() {
    fun getRecentStickers(): Flow<BaseResponse<Items<VKApiSticker>>> {
        return rest.request(
            "messages.getRecentStickers",
            null,
            items(VKApiSticker.serializer())
        )
    }

    fun getStickersSets(): Flow<BaseResponse<Items<VKApiStickerSet.Product>>> {
        return rest.request(
            "store.getProducts",
            form(
                "extended" to 1,
                "filters" to "active",
                "type" to "stickers"
            ),
            items(VKApiStickerSet.Product.serializer())
        )
    }

    fun getStickersKeywords(
        chunk: Int,
        chunksHash: String?
    ): Flow<BaseResponse<Dictionary<VKApiStickersKeywords>>> {
        return rest.request(
            "store.getStickersKeywords",
            form(
                "aliases" to 1,
                "all_products" to 1,
                "need_stickers" to 0,
                "chunk" to chunk,
                "chunks_hash" to chunksHash
            ),
            dictionary(VKApiStickersKeywords.serializer())
        )
    }

    fun hasNewStickers(): Flow<BaseResponse<HasNewStickersResponse>> {
        return rest.request(
            "store.hasNewItems",
            form(
                "type" to "stickers"
            ),
            base(HasNewStickersResponse.serializer())
        )
    }

    fun getStickers(stickerIds: String?): Flow<BaseResponse<List<VKApiSticker>>> {
        return rest.request(
            "store.getStickers",
            form(
                "sticker_ids" to stickerIds
            ),
            baseList(VKApiSticker.serializer())
        )
    }
}