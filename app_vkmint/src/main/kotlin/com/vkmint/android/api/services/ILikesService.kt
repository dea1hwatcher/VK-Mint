package com.vkmint.android.api.services

import com.vkmint.android.api.model.response.BaseResponse
import com.vkmint.android.api.model.response.IsLikeResponse
import com.vkmint.android.api.model.response.LikeResponse
import com.vkmint.android.api.model.response.LikesListResponse
import com.vkmint.android.api.rest.IServiceRest
import kotlinx.coroutines.flow.Flow

class ILikesService : IServiceRest() {
    //https://vk.ru/dev/likes.getList
    fun getList(
        type: String?,
        ownerId: Long?,
        itemId: Int?,
        pageUrl: String?,
        filter: String?,
        friendsOnly: Int?,
        extended: Int?,
        offset: Int?,
        count: Int?,
        skipOwn: Int?,
        fields: String?
    ): Flow<BaseResponse<LikesListResponse>> {
        return rest.request(
            "likes.getList", form(
                "type" to type,
                "owner_id" to ownerId,
                "item_id" to itemId,
                "page_url" to pageUrl,
                "filter" to filter,
                "friends_only" to friendsOnly,
                "extended" to extended,
                "offset" to offset,
                "count" to count,
                "skip_own" to skipOwn,
                "fields" to fields
            ), base(LikesListResponse.serializer())
        )
    }

    //https://vk.ru/dev/likes.delete
    fun delete(
        type: String?,
        ownerId: Long?,
        itemId: Int,
        accessKey: String?
    ): Flow<BaseResponse<LikeResponse>> {
        return rest.request(
            "likes.delete", form(
                "type" to type,
                "owner_id" to ownerId,
                "item_id" to itemId,
                "access_key" to accessKey
            ), base(LikeResponse.serializer())
        )
    }

    //https://vk.ru/dev/likes.add
    fun add(
        type: String?,
        ownerId: Long?,
        itemId: Int,
        accessKey: String?
    ): Flow<BaseResponse<LikeResponse>> {
        return rest.request(
            "likes.add", form(
                "type" to type,
                "owner_id" to ownerId,
                "item_id" to itemId,
                "access_key" to accessKey
            ), base(LikeResponse.serializer())
        )
    }

    //https://vk.ru/dev/likes.isLiked
    fun isLiked(
        type: String?,
        ownerId: Long?,
        itemId: Int
    ): Flow<BaseResponse<IsLikeResponse>> {
        return rest.request(
            "likes.isLiked", form(
                "type" to type,
                "owner_id" to ownerId,
                "item_id" to itemId
            ), base(IsLikeResponse.serializer())
        )
    }

    fun checkAndAddLike(
        code: String?,
        type: String?,
        ownerId: Long?,
        itemId: Int,
        accessKey: String?
    ): Flow<BaseResponse<Int>> {
        return rest.request(
            "execute", form(
                "code" to code,
                "type" to type,
                "owner_id" to ownerId,
                "item_id" to itemId,
                "access_key" to accessKey
            ), baseInt
        )
    }
}