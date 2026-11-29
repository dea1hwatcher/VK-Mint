package com.vkmint.android.model.feedback

import android.os.Parcel
import android.os.Parcelable
import com.vkmint.android.model.AbsModel
import com.vkmint.android.model.Comment
import com.vkmint.android.model.ParcelableModelWrapper.Companion.readModel
import com.vkmint.android.model.ParcelableModelWrapper.Companion.writeModel
import com.vkmint.android.readTypedObjectCompat
import com.vkmint.android.writeTypedObjectCompat

class MentionCommentFeedback : Feedback {
    var where: Comment? = null
        private set
    var commentOf: AbsModel? = null
        private set

    // one of FeedbackType.MENTION_COMMENT_POST, FeedbackType.MENTION_COMMENT_PHOTO, FeedbackType.MENTION_COMMENT_VIDEO
    constructor(@FeedbackType type: Int) : super(type)
    internal constructor(parcel: Parcel) : super(parcel) {
        where = parcel.readTypedObjectCompat(Comment.CREATOR)
        commentOf = readModel(parcel)
    }

    override fun getModelType(): Int {
        return FeedbackModelType.MODEL_MENTIONCOMMENT_FEEDBACK
    }

    override fun writeToParcel(dest: Parcel, flags: Int) {
        super.writeToParcel(dest, flags)
        dest.writeTypedObjectCompat(where, flags)
        writeModel(dest, flags, commentOf)
    }

    override fun describeContents(): Int {
        return 0
    }

    fun setCommentOf(commentOf: AbsModel?): MentionCommentFeedback {
        this.commentOf = commentOf
        return this
    }

    fun setWhere(where: Comment?): MentionCommentFeedback {
        this.where = where
        return this
    }

    companion object CREATOR : Parcelable.Creator<MentionCommentFeedback> {
        override fun createFromParcel(parcel: Parcel): MentionCommentFeedback {
            return MentionCommentFeedback(parcel)
        }

        override fun newArray(size: Int): Array<MentionCommentFeedback?> {
            return arrayOfNulls(size)
        }
    }
}