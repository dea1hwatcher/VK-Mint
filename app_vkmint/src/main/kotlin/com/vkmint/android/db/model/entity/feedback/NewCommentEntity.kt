package com.vkmint.android.db.model.entity.feedback

import androidx.annotation.Keep
import com.vkmint.android.db.model.entity.CommentEntity
import com.vkmint.android.db.model.entity.DboEntity
import com.vkmint.android.model.feedback.FeedbackType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
@SerialName("new_comment")
class NewCommentEntity : FeedbackEntity {
    var commented: DboEntity? = null
        private set

    var comment: CommentEntity? = null
        private set

    @Suppress("UNUSED")
    constructor()
    constructor(@FeedbackType type: Int) {
        this.type = type
    }

    fun setComment(comment: CommentEntity?): NewCommentEntity {
        this.comment = comment
        return this
    }

    fun setCommented(commented: DboEntity?): NewCommentEntity {
        this.commented = commented
        return this
    }
}