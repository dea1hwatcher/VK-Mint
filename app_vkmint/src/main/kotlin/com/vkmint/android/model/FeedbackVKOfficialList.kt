package com.vkmint.android.model

import com.vkmint.android.api.adapters.FeedbackVKOfficialDtoAdapter
import kotlinx.serialization.Serializable

@Serializable(with = FeedbackVKOfficialDtoAdapter::class)
class FeedbackVKOfficialList {
    var items: ArrayList<FeedbackVKOfficial>? = null
}