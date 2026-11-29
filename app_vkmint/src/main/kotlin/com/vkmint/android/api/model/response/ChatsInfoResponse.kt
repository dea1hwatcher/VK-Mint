package com.vkmint.android.api.model.response

import com.vkmint.android.api.adapters.ChatsInfoDtoAdapter
import com.vkmint.android.api.model.VKApiChat
import kotlinx.serialization.Serializable

@Serializable(with = ChatsInfoDtoAdapter::class)
class ChatsInfoResponse {
    var chats: List<VKApiChat>? = null
}