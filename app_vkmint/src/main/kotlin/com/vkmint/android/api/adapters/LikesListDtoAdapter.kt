package com.vkmint.android.api.adapters

import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.api.model.VKApiOwner
import com.vkmint.android.api.model.VKApiUser
import com.vkmint.android.api.model.response.LikesListResponse
import com.vkmint.android.kJson
import com.vkmint.android.orZero
import com.vkmint.android.requireNonNull
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject

class LikesListDtoAdapter : AbsDtoAdapter<LikesListResponse>("LikesListResponse") {
    @Throws(Exception::class)
    override fun deserialize(
        json: JsonElement
    ): LikesListResponse {
        if (!checkObject(json)) {
            throw Exception("$TAG error parse object")
        }
        val response = LikesListResponse()
        val root = json.jsonObject
        response.count = optInt(root, "count")
        if (hasArray(root, "items")) {
            val itemsArray = root["items"]?.jsonArray
            response.owners = ArrayList(itemsArray?.size.orZero())
            for (i in 0 until itemsArray?.size.orZero()) {
                if (!checkObject(itemsArray?.get(i))) {
                    continue
                }
                val itemRoot = itemsArray[i].jsonObject
                val type = optString(itemRoot, "type")
                var owner: VKApiOwner? = null
                if ("profile" == type || "user" == type) {
                    owner = itemRoot.let {
                        kJson.decodeFromJsonElement(VKApiUser.serializer(), it)
                    }
                } else if ("group" == type || "page" == type) {
                    owner = itemRoot.let {
                        kJson.decodeFromJsonElement(VKApiCommunity.serializer(), it)
                    }
                }
                owner.requireNonNull {
                    response.owners?.add(it)
                }
            }
        }
        return response
    }

    companion object {
        private val TAG = LikesListDtoAdapter::class.simpleName.orEmpty()
    }
}