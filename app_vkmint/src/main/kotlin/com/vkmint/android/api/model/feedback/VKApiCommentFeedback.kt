package com.vkmint.android.api.model.feedback

import com.vkmint.android.api.model.VKApiComment
import com.vkmint.android.api.model.interfaces.Commentable
import kotlinx.serialization.Serializable

@Serializable
class VKApiCommentFeedback : VKApiBaseFeedback() {
    var comment_of: Commentable? = null
    var comment: VKApiComment? = null
}