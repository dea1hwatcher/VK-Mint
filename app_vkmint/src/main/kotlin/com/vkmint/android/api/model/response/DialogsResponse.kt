package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.api.model.VKApiConversation
import com.vkmint.android.api.model.VKApiDialog
import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class DialogsResponse {
    @SerialName("items")
    var dialogs: ArrayList<VKApiDialog>? = null

    @SerialName("count")
    var count = 0

    @SerialName("unread_count")
    var unreadCount = 0

    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null

    @SerialName("groups")
    var groups: List<VKApiCommunity>? = null

    @SerialName("contacts")
    var contacts: List<VKApiConversation.ContactElement>? = null
}