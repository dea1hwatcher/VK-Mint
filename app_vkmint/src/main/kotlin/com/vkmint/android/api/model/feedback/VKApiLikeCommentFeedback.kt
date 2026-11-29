package com.vkmint.android.api.model.feedback

import com.vkmint.android.api.model.VKApiComment
import com.vkmint.android.api.model.interfaces.Commentable
import kotlinx.serialization.Serializable

@Serializable
class VKApiLikeCommentFeedback : VKApiBaseFeedback() {
    var users: UserArray? = null
    var comment: VKApiComment? = null
    var commented: Commentable? = null
}