package com.vkmint.android.api.adapters

import com.vkmint.android.api.model.VKApiArticle
import com.vkmint.android.api.model.VKApiPhoto
import com.vkmint.android.kJson
import kotlinx.serialization.json.JsonElement

import kotlinx.serialization.json.jsonObject

class ArticleDtoAdapter : AbsDtoAdapter<VKApiArticle>("VKApiArticle") {
    @Throws(Exception::class)
    override fun deserialize(
        json: JsonElement
    ): VKApiArticle {
        if (!checkObject(json)) {
            throw Exception("$TAG error parse object")
        }
        val article = VKApiArticle()
        val root = json.jsonObject
        article.id = optInt(root, "id")
        article.owner_id = optLong(root, "owner_id")
        article.owner_name = optString(root, "owner_name")
        article.title = optString(root, "title")
        article.subtitle = optString(root, "subtitle")
        article.access_key = optString(root, "access_key")
        article.is_favorite = optBoolean(root, "is_favorite")
        if (hasObject(root, "photo")) {
            article.photo = root["photo"]?.let {
                kJson.decodeFromJsonElement(VKApiPhoto.serializer(), it)
            }
        }
        if (root.containsKey("view_url")) {
            article.url = optString(root, "view_url")
        } else if (root.containsKey("url")) {
            article.url = optString(root, "url")
        }
        return article
    }

    companion object {
        private val TAG = ArticleDtoAdapter::class.simpleName.orEmpty()
    }
}