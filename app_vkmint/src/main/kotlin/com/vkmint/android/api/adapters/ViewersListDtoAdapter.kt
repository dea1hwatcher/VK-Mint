package com.vkmint.android.api.adapters

import com.vkmint.android.api.model.VKApiUser
import com.vkmint.android.api.model.response.ViewersListResponse
import com.vkmint.android.kJson
import com.vkmint.android.orZero
import com.vkmint.android.requireNonNull
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.jsonArray
import kotlinx.serialization.json.jsonObject

class ViewersListDtoAdapter : AbsDtoAdapter<ViewersListResponse>("ViewersListAdapter") {
    @Throws(Exception::class)
    override fun deserialize(
        json: JsonElement
    ): ViewersListResponse {
        if (!checkObject(json)) {
            throw Exception("$TAG error parse object")
        }
        val response = ViewersListResponse()
        val root = json.jsonObject
        response.count = optInt(root, "count")
        if (hasArray(root, "items")) {
            val itemsArray = root["items"]?.jsonArray
            response.ownersWithLikes = ArrayList(itemsArray?.size.orZero())
            for (i in 0 until itemsArray?.size.orZero()) {
                if (!checkObject(itemsArray?.get(i))) {
                    continue
                }
                val itemRoot = itemsArray[i].jsonObject
                if (!hasObject(itemRoot, "user")) {
                    continue
                }
                val isLiked = optBoolean(itemRoot, "is_liked")
                val userRoot = itemRoot["user"]
                val owner = userRoot?.let {
                    kJson.decodeFromJsonElement(VKApiUser.serializer(), it)
                }
                owner.requireNonNull {
                    response.ownersWithLikes?.add(Pair(it, isLiked))
                }
            }
        }
        return response
    }

    companion object {
        private val TAG = ViewersListDtoAdapter::class.simpleName.orEmpty()
    }
}