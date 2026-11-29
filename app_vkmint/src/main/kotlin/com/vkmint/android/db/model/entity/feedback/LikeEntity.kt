package com.vkmint.android.db.model.entity.feedback

import androidx.annotation.Keep
import com.vkmint.android.db.model.entity.DboEntity
import com.vkmint.android.model.feedback.FeedbackType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
@SerialName("like")
class LikeEntity : FeedbackEntity {
    var likesOwnerIds: LongArray? = null
        private set

    var liked: DboEntity? = null
        private set

    @Suppress("UNUSED")
    constructor()
    constructor(@FeedbackType type: Int) {
        this.type = type
    }

    fun setLikesOwnerIds(likesOwnerIds: LongArray?): LikeEntity {
        this.likesOwnerIds = likesOwnerIds
        return this
    }

    fun setLiked(liked: DboEntity?): LikeEntity {
        this.liked = liked
        return this
    }
}