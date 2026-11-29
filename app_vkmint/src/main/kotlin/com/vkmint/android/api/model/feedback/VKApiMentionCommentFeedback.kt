package com.vkmint.android.api.model.feedback

import com.vkmint.android.api.model.VKApiComment
import com.vkmint.android.api.model.interfaces.Commentable
import kotlinx.serialization.Serializable

@Serializable
class VKApiMentionCommentFeedback : VKApiBaseFeedback() {
    var where: VKApiComment? = null
    var comment_of: Commentable? = null
}