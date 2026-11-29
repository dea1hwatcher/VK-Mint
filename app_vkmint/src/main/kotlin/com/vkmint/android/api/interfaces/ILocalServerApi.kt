package com.vkmint.android.api.interfaces

import androidx.annotation.CheckResult
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiAudio
import com.vkmint.android.api.model.VKApiPhoto
import com.vkmint.android.api.model.VKApiVideo
import com.vkmint.android.model.FileRemote
import kotlinx.coroutines.flow.Flow

interface ILocalServerApi {
    @CheckResult
    fun getVideos(offset: Int?, count: Int?, reverse: Boolean): Flow<Items<VKApiVideo>>

    @CheckResult
    fun getAudios(offset: Int?, count: Int?, reverse: Boolean): Flow<Items<VKApiAudio>>

    @CheckResult
    fun getDiscography(offset: Int?, count: Int?, reverse: Boolean): Flow<Items<VKApiAudio>>

    @CheckResult
    fun getPhotos(offset: Int?, count: Int?, reverse: Boolean): Flow<Items<VKApiPhoto>>

    @CheckResult
    fun searchVideos(
        query: String?,
        offset: Int?,
        count: Int?,
        reverse: Boolean
    ): Flow<Items<VKApiVideo>>

    @CheckResult
    fun searchAudios(
        query: String?,
        offset: Int?,
        count: Int?,
        reverse: Boolean
    ): Flow<Items<VKApiAudio>>

    @CheckResult
    fun searchDiscography(
        query: String?,
        offset: Int?,
        count: Int?,
        reverse: Boolean
    ): Flow<Items<VKApiAudio>>

    @CheckResult
    fun searchPhotos(
        query: String?,
        offset: Int?,
        count: Int?,
        reverse: Boolean
    ): Flow<Items<VKApiPhoto>>

    @CheckResult
    fun updateTime(hash: String?): Flow<Int>

    @CheckResult
    fun deleteMedia(hash: String?): Flow<Int>

    @CheckResult
    fun getFileName(hash: String?): Flow<String>

    @CheckResult
    fun updateFileName(hash: String?, name: String?): Flow<Int>

    @CheckResult
    fun powerOffPC(type: String): Flow<Int>

    @CheckResult
    fun fsGet(dir: String?): Flow<Items<FileRemote>>

    @CheckResult
    fun uploadAudio(hash: String?): Flow<Int>
}