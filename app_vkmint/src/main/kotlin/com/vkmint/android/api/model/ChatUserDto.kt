package com.vkmint.android.api.model

import com.vkmint.android.api.adapters.ChatUserDtoAdapter
import kotlinx.serialization.Serializable

@Serializable(with = ChatUserDtoAdapter::class)
class ChatUserDto {
    var user: VKApiOwner? = null
    var invited_by = 0L
    var type: String? = null
}