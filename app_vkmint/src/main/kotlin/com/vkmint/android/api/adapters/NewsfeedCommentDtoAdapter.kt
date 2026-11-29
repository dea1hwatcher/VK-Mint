package com.vkmint.android.api.adapters

import com.vkmint.android.api.model.CommentsDto
import com.vkmint.android.api.model.VKApiPhoto
import com.vkmint.android.api.model.VKApiPost
import com.vkmint.android.api.model.VKApiTopic
import com.vkmint.android.api.model.VKApiVideo
import com.vkmint.android.api.model.response.NewsfeedCommentsResponse.Dto
import com.vkmint.android.api.model.response.NewsfeedCommentsResponse.PhotoDto
import com.vkmint.android.api.model.response.NewsfeedCommentsResponse.PostDto
import com.vkmint.android.api.model.response.NewsfeedCommentsResponse.TopicDto
import com.vkmint.android.api.model.response.NewsfeedCommentsResponse.VideoDto
import com.vkmint.android.kJson
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonObject

class NewsfeedCommentDtoAdapter : AbsDtoAdapter<Dto>("Dto") {
    @Throws(Exception::class)
    override fun deserialize(
        json: JsonElement
    ): Dto {
        if (!checkObject(json)) {
            throw UnsupportedOperationException()
        }
        val root = json.jsonObject
        when (optString(root, "type", "post")) {
            "photo" -> {
                return PhotoDto(kJson.decodeFromJsonElement(VKApiPhoto.serializer(), root))
            }

            "post" -> {
                return PostDto(kJson.decodeFromJsonElement(VKApiPost.serializer(), root))
            }

            "video" -> {
                return VideoDto(kJson.decodeFromJsonElement(VKApiVideo.serializer(), root))
            }

            "topic" -> {
                val topic = VKApiTopic()
                topic.id = optInt(root, "post_id")
                if (root.has("to_id")) topic.owner_id = optLong(root, "to_id") else topic.owner_id =
                    optLong(root, "source_id")
                topic.title = optString(root, "text")
                topic.comments =
                    root["comments"]?.let {
                        kJson.decodeFromJsonElement(CommentsDto.serializer(), it)
                    }
                return TopicDto(topic)
            }
        }
        throw UnsupportedOperationException()
    }
}