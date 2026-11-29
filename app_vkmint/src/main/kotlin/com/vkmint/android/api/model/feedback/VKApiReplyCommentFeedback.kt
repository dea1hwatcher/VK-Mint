package com.vkmint.android.api.model.feedback

import com.vkmint.android.api.model.VKApiComment
import com.vkmint.android.api.model.interfaces.Commentable
import kotlinx.serialization.Serializable

@Serializable
class VKApiReplyCommentFeedback : VKApiBaseFeedback() {
    var comments_of: Commentable? = null
    var own_comment: VKApiComment? = null
    var feedback_comment: VKApiComment? = null
}