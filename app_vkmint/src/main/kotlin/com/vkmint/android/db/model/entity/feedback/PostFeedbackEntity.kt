package com.vkmint.android.db.model.entity.feedback

import androidx.annotation.Keep
import com.vkmint.android.db.model.entity.PostDboEntity
import com.vkmint.android.model.feedback.FeedbackType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
@SerialName("post")
class PostFeedbackEntity : FeedbackEntity {
    @SerialName("post")
    var post: PostDboEntity? = null
        private set

    @Suppress("UNUSED")
    constructor()
    constructor(@FeedbackType type: Int) {
        this.type = type
    }

    fun setPost(post: PostDboEntity?): PostFeedbackEntity {
        this.post = post
        return this
    }
}