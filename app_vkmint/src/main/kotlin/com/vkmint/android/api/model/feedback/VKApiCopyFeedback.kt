package com.vkmint.android.api.model.feedback

import com.vkmint.android.api.model.interfaces.Copyable
import kotlinx.serialization.Serializable

@Serializable
class VKApiCopyFeedback : VKApiBaseFeedback() {
    var what: Copyable? = null
    var copies: Copies? = null
}