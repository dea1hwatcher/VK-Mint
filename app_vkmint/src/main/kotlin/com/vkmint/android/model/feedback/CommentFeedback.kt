package com.vkmint.android.model.feedback

import android.os.Parcel
import android.os.Parcelable
import com.vkmint.android.model.AbsModel
import com.vkmint.android.model.Comment
import com.vkmint.android.model.ParcelableModelWrapper.Companion.readModel
import com.vkmint.android.model.ParcelableModelWrapper.Companion.writeModel
import com.vkmint.android.readTypedObjectCompat
import com.vkmint.android.writeTypedObjectCompat

class CommentFeedback : Feedback {
    var commentOf: AbsModel? = null
        private set
    var comment: Comment? = null
        private set

    constructor(@FeedbackType type: Int) : super(type)
    internal constructor(parcel: Parcel) : super(parcel) {
        commentOf = readModel(parcel)
        comment = parcel.readTypedObjectCompat(Comment.CREATOR)
    }

    override fun writeToParcel(dest: Parcel, flags: Int) {
        super.writeToParcel(dest, flags)
        writeModel(dest, flags, commentOf)
        dest.writeTypedObjectCompat(comment, flags)
    }

    override fun getModelType(): Int {
        return FeedbackModelType.MODEL_COMMENT_FEEDBACK
    }

    override fun describeContents(): Int {
        return 0
    }

    fun setCommentOf(commentOf: AbsModel?): CommentFeedback {
        this.commentOf = commentOf
        return this
    }

    fun setComment(comment: Comment?): CommentFeedback {
        this.comment = comment
        return this
    }

    companion object CREATOR : Parcelable.Creator<CommentFeedback> {
        override fun createFromParcel(parcel: Parcel): CommentFeedback {
            return CommentFeedback(parcel)
        }

        override fun newArray(size: Int): Array<CommentFeedback?> {
            return arrayOfNulls(size)
        }
    }
}