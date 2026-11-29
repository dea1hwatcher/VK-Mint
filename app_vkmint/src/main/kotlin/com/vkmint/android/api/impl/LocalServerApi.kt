package com.vkmint.android.api.impl

import com.vkmint.android.UserAgentTool
import com.vkmint.android.api.interfaces.ILocalServerApi
import com.vkmint.android.api.interfaces.providers.ILocalServerServiceProvider
import com.vkmint.android.api.model.Items
import com.vkmint.android.api.model.VKApiAudio
import com.vkmint.android.api.model.VKApiPhoto
import com.vkmint.android.api.model.VKApiVideo
import com.vkmint.android.api.model.response.BaseResponse
import com.vkmint.android.model.FileRemote
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.Utils.firstNonEmptyString
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map

internal class LocalServerApi(private val service: ILocalServerServiceProvider) : ILocalServerApi {
    override fun getVideos(offset: Int?, count: Int?, reverse: Boolean): Flow<Items<VKApiVideo>> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.getVideos(offset, count, if (reverse) 1 else 0)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getAudios(offset: Int?, count: Int?, reverse: Boolean): Flow<Items<VKApiAudio>> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.getAudios(offset, count, if (reverse) 1 else 0)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getPhotos(offset: Int?, count: Int?, reverse: Boolean): Flow<Items<VKApiPhoto>> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.getPhotos(offset, count, if (reverse) 1 else 0)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getDiscography(
        offset: Int?,
        count: Int?,
        reverse: Boolean
    ): Flow<Items<VKApiAudio>> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.getDiscography(offset, count, if (reverse) 1 else 0)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun searchVideos(
        query: String?,
        offset: Int?,
        count: Int?,
        reverse: Boolean
    ): Flow<Items<VKApiVideo>> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.searchVideos(query, offset, count, if (reverse) 1 else 0)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun searchPhotos(
        query: String?,
        offset: Int?,
        count: Int?,
        reverse: Boolean
    ): Flow<Items<VKApiPhoto>> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.searchPhotos(query, offset, count, if (reverse) 1 else 0)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun searchAudios(
        query: String?,
        offset: Int?,
        count: Int?,
        reverse: Boolean
    ): Flow<Items<VKApiAudio>> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.searchAudios(query, offset, count, if (reverse) 1 else 0)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun searchDiscography(
        query: String?,
        offset: Int?,
        count: Int?,
        reverse: Boolean
    ): Flow<Items<VKApiAudio>> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.searchDiscography(query, offset, count, if (reverse) 1 else 0)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun updateTime(hash: String?): Flow<Int> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.updateTime(hash)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun deleteMedia(hash: String?): Flow<Int> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.deleteMedia(hash)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun getFileName(hash: String?): Flow<String> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.getFileName(hash)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun updateFileName(hash: String?, name: String?): Flow<Int> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.updateFileName(hash, name)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun powerOffPC(type: String): Flow<Int> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.powerOffPC(type)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun fsGet(dir: String?): Flow<Items<FileRemote>> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.fsGet(dir)
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun uploadAudio(hash: String?): Flow<Int> {
        return service.provideLocalServerService()
            .flatMapConcat {
                it.uploadAudio(
                    hash,
                    Settings.get().accounts().currentAccessToken,
                    UserAgentTool.USER_AGENT_CURRENT_ACCOUNT
                )
                    .map(extractResponseWithErrorHandling())
            }
    }

    companion object {
        inline fun <reified T : Any> extractResponseWithErrorHandling(): (BaseResponse<T>) -> T =
            { r ->
                r.error?.let {
                    throw Exception(
                        firstNonEmptyString(
                            r.error?.errorMsg,
                            "Error"
                        )
                    )
                }
                r.response ?: throw NullPointerException("Local Server return null response")
            }
    }
}