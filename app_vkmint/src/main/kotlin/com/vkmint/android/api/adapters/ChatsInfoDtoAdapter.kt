package com.vkmint.android.api.adapters

import com.vkmint.android.api.model.VKApiChat
import com.vkmint.android.api.model.response.ChatsInfoResponse
import com.vkmint.android.kJson
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonArray

class ChatsInfoDtoAdapter : AbsDtoAdapter<ChatsInfoResponse>("ChatsInfoResponse") {
    @Throws(Exception::class)
    override fun deserialize(
        json: JsonElement
    ): ChatsInfoResponse {
        val chats: List<VKApiChat>? = when {
            checkObject(json) -> {
                listOf(
                    kJson.decodeFromJsonElement(
                        VKApiChat.serializer(),
                        json
                    )
                )
            }

            checkArray(json) -> {
                val array = json.jsonArray
                parseArray(
                    array,
                    emptyList(),
                    VKApiChat.serializer()
                )
            }

            else -> {
                emptyList()
            }
        }
        val response = ChatsInfoResponse()
        response.chats = chats
        return response
    }
}