package com.vkmint.android.db.model.entity.feedback

import androidx.annotation.Keep
import com.vkmint.android.db.model.entity.CommentEntity
import com.vkmint.android.db.model.entity.DboEntity
import com.vkmint.android.model.feedback.FeedbackType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Base class for types [mention_comments, mention_comment_photo, mention_comment_video]
 */
@Keep
@Serializable
@SerialName("mention_comment")
class MentionCommentEntity : FeedbackEntity {
    var where: CommentEntity? = null
        private set

    var commented: DboEntity? = null
        private set

    @Suppress("UNUSED")
    constructor()
    constructor(@FeedbackType type: Int) {
        this.type = type
    }

    fun setWhere(where: CommentEntity?): MentionCommentEntity {
        this.where = where
        return this
    }

    fun setCommented(commented: DboEntity?): MentionCommentEntity {
        this.commented = commented
        return this
    }
}