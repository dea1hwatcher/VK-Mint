package com.vkmint.android.api.model.response

import com.vkmint.android.api.adapters.NewsfeedCommentDtoAdapter
import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.api.model.VKApiPhoto
import com.vkmint.android.api.model.VKApiPost
import com.vkmint.android.api.model.VKApiTopic
import com.vkmint.android.api.model.VKApiUser
import com.vkmint.android.api.model.VKApiVideo
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class NewsfeedCommentsResponse {
    @SerialName("items")
    var items: List<Dto>? = null

    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null

    @SerialName("groups")
    var groups: List<VKApiCommunity>? = null

    @SerialName("next_from")
    var nextFrom: String? = null

    @Serializable(with = NewsfeedCommentDtoAdapter::class)
    abstract class Dto

    @Serializable
    class PostDto(val post: VKApiPost?) : Dto()

    @Serializable
    class PhotoDto(val photo: VKApiPhoto?) : Dto()

    @Serializable
    class VideoDto(val video: VKApiVideo?) : Dto()

    @Serializable
    class TopicDto(val topic: VKApiTopic?) : Dto()
}