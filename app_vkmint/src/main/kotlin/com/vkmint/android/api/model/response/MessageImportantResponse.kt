package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.api.model.VKApiMessage
import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class MessageImportantResponse {
    @SerialName("messages")
    var messages: Message? = null

    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null

    @SerialName("groups")
    var groups: List<VKApiCommunity>? = null

    @Serializable
    class Message {
        @SerialName("items")
        var items: ArrayList<VKApiMessage>? = null

        @SerialName("count")
        var count = 0
    }
}