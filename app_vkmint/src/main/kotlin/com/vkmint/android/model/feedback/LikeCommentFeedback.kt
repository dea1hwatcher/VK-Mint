package com.vkmint.android.model.feedback

import android.os.Parcel
import android.os.Parcelable
import com.vkmint.android.model.AbsModel
import com.vkmint.android.model.Comment
import com.vkmint.android.model.Owner
import com.vkmint.android.model.ParcelableModelWrapper.Companion.readModel
import com.vkmint.android.model.ParcelableModelWrapper.Companion.writeModel
import com.vkmint.android.model.ParcelableOwnerWrapper.Companion.readOwners
import com.vkmint.android.model.ParcelableOwnerWrapper.Companion.writeOwners
import com.vkmint.android.readTypedObjectCompat
import com.vkmint.android.writeTypedObjectCompat

class LikeCommentFeedback : Feedback {
    var liked: Comment? = null
        private set
    var commented: AbsModel? = null
        private set
    var owners: List<Owner>? = null
        private set

    // one of FeedbackType.LIKE_COMMENT, FeedbackType.LIKE_COMMENT_PHOTO, FeedbackType.LIKE_COMMENT_TOPIC, FeedbackType.LIKE_COMMENT_VIDEO
    constructor(@FeedbackType type: Int) : super(type)
    internal constructor(parcel: Parcel) : super(parcel) {
        liked = parcel.readTypedObjectCompat(Comment.CREATOR)
        commented = readModel(parcel)
        owners = readOwners(parcel)
    }

    override fun getModelType(): Int {
        return FeedbackModelType.MODEL_LIKECOMMENT_FEEDBACK
    }

    override fun writeToParcel(dest: Parcel, flags: Int) {
        super.writeToParcel(dest, flags)
        dest.writeTypedObjectCompat(liked, flags)
        writeModel(dest, flags, commented)
        writeOwners(dest, flags, owners)
    }

    override fun describeContents(): Int {
        return 0
    }

    fun setCommented(commented: AbsModel?): LikeCommentFeedback {
        this.commented = commented
        return this
    }

    fun setLiked(liked: Comment?): LikeCommentFeedback {
        this.liked = liked
        return this
    }

    fun setOwners(owners: List<Owner>?): LikeCommentFeedback {
        this.owners = owners
        return this
    }

    companion object CREATOR : Parcelable.Creator<LikeCommentFeedback> {
        override fun createFromParcel(parcel: Parcel): LikeCommentFeedback {
            return LikeCommentFeedback(parcel)
        }

        override fun newArray(size: Int): Array<LikeCommentFeedback?> {
            return arrayOfNulls(size)
        }
    }
}