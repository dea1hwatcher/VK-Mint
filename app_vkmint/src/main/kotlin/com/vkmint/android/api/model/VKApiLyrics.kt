package com.vkmint.android.api.model

import com.vkmint.android.api.adapters.LyricsDtoAdapter
import kotlinx.serialization.Serializable

@Serializable(with = LyricsDtoAdapter::class)
class VKApiLyrics {
    var text: String? = null
}