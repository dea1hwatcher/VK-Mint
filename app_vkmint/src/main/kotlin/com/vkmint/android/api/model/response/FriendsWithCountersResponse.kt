package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class FriendsWithCountersResponse {
    @SerialName("friends")
    var friends: Items<VKApiUser>? = null

    @SerialName("counters")
    var counters: VKApiUser.Counters? = null
}