package com.vkmint.android.api.model.feedback

import com.vkmint.android.api.adapters.FeedbackUserArrayDtoAdapter
import kotlinx.serialization.Serializable

@Serializable(with = FeedbackUserArrayDtoAdapter::class)
class UserArray {
    var count = 0
    var ids: LongArray? = null
}