package com.vkmint.android.db.model.entity.feedback

import androidx.annotation.Keep
import com.vkmint.android.db.model.entity.CopiesEntity
import com.vkmint.android.db.model.entity.DboEntity
import com.vkmint.android.model.feedback.FeedbackType
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Keep
@Serializable
@SerialName("copy")
class CopyEntity : FeedbackEntity {
    var copies: CopiesEntity? = null
        private set

    var copied: DboEntity? = null
        private set

    @Suppress("UNUSED")
    constructor()
    constructor(@FeedbackType type: Int) {
        this.type = type
    }

    fun setCopies(copies: CopiesEntity?): CopyEntity {
        this.copies = copies
        return this
    }

    fun setCopied(copied: DboEntity?): CopyEntity {
        this.copied = copied
        return this
    }
}