package com.vkmint.android.api.adapters

import com.vkmint.android.api.model.VKApiMessage
import com.vkmint.android.api.model.local_json.ChatJsonResponse
import com.vkmint.android.kJson
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject

class ChatJsonResponseDtoAdapter : AbsDtoAdapter<ChatJsonResponse>("ChatJsonResponse") {
    @Throws(Exception::class)
    override fun deserialize(
        json: JsonElement
    ): ChatJsonResponse {
        val story = ChatJsonResponse()
        if (!checkObject(json)) {
            return story
        }
        val root = json.jsonObject
        story.type = optString(root, "type")
        story.page_avatar = optString(root, "page_avatar")
        story.page_id = optLong(root, "page_id")
        story.page_instagram = optString(root, "page_instagram")
        story.page_phone_number = optString(root, "page_phone_number")
        story.page_site = optString(root, "page_site")
        story.page_title = optString(root, "page_title")
        story.version = root["version"]?.let {
            kJson.decodeFromJsonElement(ChatJsonResponse.Version.serializer(), it)
        }
        story.messages = parseArray(
            story.type?.let { root[it]?.jsonArray },
            emptyList(), VKApiMessage.serializer()
        )
        return story
    }
}