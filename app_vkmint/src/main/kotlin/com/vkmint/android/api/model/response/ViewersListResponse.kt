package com.vkmint.android.api.model.response

import com.vkmint.android.api.adapters.ViewersListDtoAdapter
import com.vkmint.android.api.model.VKApiOwner
import kotlinx.serialization.Serializable

@Serializable(with = ViewersListDtoAdapter::class)
class ViewersListResponse {
    var count = 0
    var ownersWithLikes: ArrayList<Pair<VKApiOwner, Boolean>>? = null
}