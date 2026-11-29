package com.vkmint.android.api.model

import com.vkmint.android.api.adapters.JsonStringDtoAdapter
import kotlinx.serialization.Serializable

@Serializable(with = JsonStringDtoAdapter::class)
class VKApiJsonString {
    var json_data: String? = null
}