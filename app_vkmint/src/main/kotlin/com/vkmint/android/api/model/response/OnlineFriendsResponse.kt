package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class OnlineFriendsResponse {
    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null
}