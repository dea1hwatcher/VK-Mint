package com.vkmint.android.api.model.feedback

import com.vkmint.android.api.model.interfaces.Likeable
import kotlinx.serialization.Serializable

@Serializable
class VKApiLikeFeedback : VKApiBaseFeedback() {
    var users: UserArray? = null
    var liked: Likeable? = null
}