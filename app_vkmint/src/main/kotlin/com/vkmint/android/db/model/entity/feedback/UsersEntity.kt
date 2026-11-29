package com.vkmint.android.db.model.entity.feedback

import androidx.annotation.Keep
import com.vkmint.android.model.feedback.FeedbackType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
@SerialName("users")
class UsersEntity : FeedbackEntity {
    var owners: LongArray? = null
        private set

    @Suppress("UNUSED")
    constructor()
    constructor(@FeedbackType type: Int) {
        this.type = type
    }

    fun setOwners(ids: LongArray?): UsersEntity {
        owners = ids
        return this
    }
}