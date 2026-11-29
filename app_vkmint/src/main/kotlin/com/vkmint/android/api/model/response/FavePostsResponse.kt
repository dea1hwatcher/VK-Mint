package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.VKApiAttachments
import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class FavePostsResponse {
    @SerialName("count")
    var count = 0

    @SerialName("items")
    var posts: List<VKApiAttachments.Entry>? = null

    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null

    @SerialName("groups")
    var groups: List<VKApiCommunity>? = null
}