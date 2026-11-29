package com.vkmint.android.api.model

import com.vkmint.android.api.model.interfaces.VKApiAttachment
import kotlinx.serialization.Serializable

@Serializable
class VKApiNotSupported(val attachmentType: String, val bodyJson: String?) : VKApiAttachment {
    override fun getType(): String {
        return VKApiAttachment.TYPE_NOT_SUPPORT
    }
}