package com.vkmint.android.api.model.feedback

import com.vkmint.android.api.adapters.FeedbackDtoAdapter
import com.vkmint.android.api.model.VKApiComment
import kotlinx.serialization.Serializable

@Serializable(with = FeedbackDtoAdapter::class)
abstract class VKApiBaseFeedback {
    var type: String? = null
    var date: Long = 0
    var reply: VKApiComment? = null
}