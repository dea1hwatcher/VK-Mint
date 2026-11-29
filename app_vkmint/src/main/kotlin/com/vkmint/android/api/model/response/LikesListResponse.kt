package com.vkmint.android.api.model.response

import com.vkmint.android.api.adapters.LikesListDtoAdapter
import com.vkmint.android.api.model.VKApiOwner
import kotlinx.serialization.Serializable

@Serializable(with = LikesListDtoAdapter::class)
class LikesListResponse {
    var count = 0
    var owners: ArrayList<VKApiOwner>? = null
}