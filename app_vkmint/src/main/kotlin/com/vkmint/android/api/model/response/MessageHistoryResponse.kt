package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.api.model.VKApiConversation
import com.vkmint.android.api.model.VKApiMessage
import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class MessageHistoryResponse {
    @SerialName("items")
    var messages: ArrayList<VKApiMessage>? = null

    @SerialName("count")
    var count = 0

    @SerialName("unread")
    var unread = 0

    @SerialName("conversations")
    var conversations: List<VKApiConversation>? = null

    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null

    @SerialName("groups")
    var groups: List<VKApiCommunity>? = null
}