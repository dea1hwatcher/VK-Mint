package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class MutualFriendsResponse {
    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null
}