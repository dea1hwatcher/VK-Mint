package com.vkmint.android.api.model.response

import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.api.model.VKApiPost
import com.vkmint.android.api.model.VKApiUser
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
class NewsfeedSearchResponse {
    @SerialName("items")
    var items: List<VKApiPost>? = null

    @SerialName("profiles")
    var profiles: List<VKApiUser>? = null

    @SerialName("groups")
    var groups: List<VKApiCommunity>? = null

    @SerialName("next_from")
    var nextFrom: String? = null //@SerialName("count")
    //public Integer count;
    //@SerialName("total_count")
    //public Integer totalCount;
}