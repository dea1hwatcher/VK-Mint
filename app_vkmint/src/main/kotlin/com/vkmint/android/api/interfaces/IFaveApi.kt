package com.vkmint.android.api.interfaces

import androidx.annotation.CheckResult
import com.vkmint.android.api.model.FaveLinkDto
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiArticle
import com.vkmint.android.api.model.VKApiMarket
import com.vkmint.android.api.model.VKApiPhoto
import com.vkmint.android.api.model.VKApiVideo
import com.vkmint.android.api.model.response.FavePageResponse
import com.vkmint.android.api.model.response.FavePostsResponse
import kotlinx.coroutines.flow.Flow

interface IFaveApi {
    @CheckResult
    fun getPages(
        offset: Int?,
        count: Int?,
        fields: String?,
        type: String?
    ): Flow<Items<FavePageResponse>>

    @CheckResult
    fun getPhotos(offset: Int?, count: Int?): Flow<Items<VKApiPhoto>>

    @CheckResult
    fun getVideos(offset: Int?, count: Int?): Flow<List<VKApiVideo>>

    @CheckResult
    fun getArticles(offset: Int?, count: Int?): Flow<List<VKApiArticle>>

    @CheckResult
    fun getProducts(offset: Int?, count: Int?): Flow<List<VKApiMarket>>

    @CheckResult
    fun getOwnerPublishedArticles(
        owner_id: Long?,
        offset: Int?,
        count: Int?
    ): Flow<Items<VKApiArticle>>

    @CheckResult
    fun getByLinksArticles(
        links: String?
    ): Flow<List<VKApiArticle>>

    @CheckResult
    fun getPosts(offset: Int?, count: Int?): Flow<FavePostsResponse>

    @CheckResult
    fun getLinks(offset: Int?, count: Int?): Flow<Items<FaveLinkDto>>

    @CheckResult
    fun addPage(userId: Long?, groupId: Long?): Flow<Boolean>

    @CheckResult
    fun addLink(link: String?): Flow<Boolean>

    @CheckResult
    fun removePage(userId: Long?, groupId: Long?): Flow<Boolean>

    @CheckResult
    fun removeLink(linkId: String?): Flow<Boolean>

    @CheckResult
    fun removeArticle(owner_id: Long?, article_id: Int?): Flow<Boolean>

    @CheckResult
    fun removePost(owner_id: Long?, id: Int?): Flow<Boolean>

    @CheckResult
    fun removeVideo(owner_id: Long?, id: Int?): Flow<Boolean>

    @CheckResult
    fun pushFirst(owner_id: Long): Flow<Boolean>

    @CheckResult
    fun addVideo(owner_id: Long?, id: Int?, access_key: String?): Flow<Boolean>

    @CheckResult
    fun addArticle(url: String?): Flow<Boolean>

    @CheckResult
    fun addProduct(id: Int, owner_id: Long, access_key: String?): Flow<Boolean>

    @CheckResult
    fun removeProduct(id: Int?, owner_id: Long?): Flow<Boolean>

    @CheckResult
    fun addPost(owner_id: Long?, id: Int?, access_key: String?): Flow<Boolean>
}