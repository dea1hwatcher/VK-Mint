package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class GroupByIdResponse {
    @SerialName("groups")
    var groups: List<VKApiCommunity>? = null

    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null
}
