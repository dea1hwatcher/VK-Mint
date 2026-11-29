package com.vkmint.android.api.adapters

import com.vkmint.android.api.adapters.AttachmentsDtoAdapter.Companion.parse
import com.vkmint.android.api.model.VKApiAttachments
import com.vkmint.android.api.model.VKApiNotSupported
import com.vkmint.android.api.model.interfaces.VKApiAttachment
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonObject

class AttachmentsEntryDtoAdapter : AbsDtoAdapter<VKApiAttachments.Entry>("VKApiAttachments.Entry") {
    @Throws(Exception::class)
    override fun deserialize(
        json: JsonElement
    ): VKApiAttachments.Entry {
        if (!checkObject(json)) {
            return VKApiAttachments.Entry(
                VKApiAttachment.TYPE_NOT_SUPPORT,
                VKApiNotSupported("null", "null")
            )
        }
        val o = json.jsonObject
        val type = optString(o, "type") ?: return VKApiAttachments.Entry(
            VKApiAttachment.TYPE_NOT_SUPPORT,
            VKApiNotSupported("null", "null")
        )
        val attachment: VKApiAttachment? = try {
            parse(type, o)
        } catch (e: Exception) {
            e.printStackTrace()
            return VKApiAttachments.Entry(
                VKApiAttachment.TYPE_NOT_SUPPORT,
                VKApiNotSupported(type, "null")
            )
        }
        if (attachment != null) {
            return VKApiAttachments.Entry(type, attachment)
        }
        return VKApiAttachments.Entry(
            VKApiAttachment.TYPE_NOT_SUPPORT,
            VKApiNotSupported(type, "null")
        )
    }
}