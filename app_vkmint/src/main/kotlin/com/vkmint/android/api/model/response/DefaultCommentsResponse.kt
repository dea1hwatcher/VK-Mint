package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.VKApiComment
import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class DefaultCommentsResponse {
    @SerialName("count")
    var count = 0

    @SerialName("items")
    var items: List<VKApiComment>? = null

    @SerialName("groups")
    var groups: List<VKApiCommunity>? = null

    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null
}