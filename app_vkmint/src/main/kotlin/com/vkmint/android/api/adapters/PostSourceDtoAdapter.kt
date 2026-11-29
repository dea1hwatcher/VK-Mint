package com.vkmint.android.api.adapters

import com.vkmint.android.api.model.VKApiPostSource
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonObject

class PostSourceDtoAdapter : AbsDtoAdapter<VKApiPostSource>("VKApiPostSource") {
    @Throws(Exception::class)
    override fun deserialize(
        json: JsonElement
    ): VKApiPostSource {
        val root = json.jsonObject
        val dto = VKApiPostSource()
        dto.type = VKApiPostSource.Type.parse(optString(root, "type"))
        dto.platform = optString(root, "platform")
        dto.data = VKApiPostSource.Data.parse(optString(root, "data"))
        dto.url = optString(root, "url")
        return dto
    }
}