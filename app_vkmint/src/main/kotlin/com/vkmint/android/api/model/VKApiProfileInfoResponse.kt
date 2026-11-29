package com.vkmint.android.api.model

import com.vkmint.android.api.adapters.ProfileInfoResponseDtoAdapter
import kotlinx.serialization.Serializable

@Serializable(with = ProfileInfoResponseDtoAdapter::class)
class VKApiProfileInfoResponse {
    var status = 0
}