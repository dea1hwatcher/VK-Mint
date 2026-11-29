package com.vkmint.android.api.model.feedback

import kotlinx.serialization.Serializable

@Serializable
class VKApiUsersFeedback : VKApiBaseFeedback() {
    var users: UserArray? = null
}