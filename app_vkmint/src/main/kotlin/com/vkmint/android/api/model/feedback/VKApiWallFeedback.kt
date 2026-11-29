package com.vkmint.android.api.model.feedback

import com.vkmint.android.api.model.VKApiPost
import kotlinx.serialization.Serializable

@Serializable
class VKApiWallFeedback : VKApiBaseFeedback() {
    var post: VKApiPost? = null
}