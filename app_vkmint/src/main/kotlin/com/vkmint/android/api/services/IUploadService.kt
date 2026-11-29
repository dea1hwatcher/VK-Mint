package com.vkmint.android.api.services

import com.vkmint.android.api.model.VKApiJsonString
import com.vkmint.android.api.model.response.BaseResponse
import com.vkmint.android.api.model.response.CustomResponse
import com.vkmint.android.api.model.upload.UploadAudioDto
import com.vkmint.android.api.model.upload.UploadChatPhotoDto
import com.vkmint.android.api.model.upload.UploadDocDto
import com.vkmint.android.api.model.upload.UploadStoryDto
import com.vkmint.android.api.model.upload.UploadVideoDto
import com.vkmint.android.api.rest.IServiceRest
import kotlinx.coroutines.flow.Flow
import okhttp3.MultipartBody

class IUploadService : IServiceRest() {
    fun uploadDocumentRx(server: String, file: MultipartBody.Part): Flow<UploadDocDto> {
        return rest.doMultipartFormFullUrl(server, file, UploadDocDto.serializer())
    }

    fun uploadAudioMessageRx(server: String, file: MultipartBody.Part): Flow<VKApiJsonString> {
        return rest.doMultipartFormFullUrl(server, file, VKApiJsonString.serializer())
    }

    fun uploadAudioRx(server: String, file: MultipartBody.Part): Flow<UploadAudioDto> {
        return rest.doMultipartFormFullUrl(server, file, UploadAudioDto.serializer())
    }

    fun remotePlayAudioRx(
        server: String,
        file: MultipartBody.Part
    ): Flow<BaseResponse<Int>> {
        return rest.doMultipartFormFullUrl(server, file, baseInt)
    }

    fun uploadStoryPhotoRx(
        server: String,
        file: MultipartBody.Part
    ): Flow<VKApiJsonString> {
        return rest.doMultipartFormFullUrl(
            server,
            file,
            VKApiJsonString.serializer()
        )
    }

    fun uploadStoryVideoRx(
        server: String,
        file: MultipartBody.Part
    ): Flow<CustomResponse<UploadStoryDto>> {
        return rest.doMultipartFormFullUrl(
            server,
            file,
            CustomResponse.serializer(UploadStoryDto.serializer())
        )
    }

    fun uploadVideoRx(server: String, file: MultipartBody.Part): Flow<UploadVideoDto> {
        return rest.doMultipartFormFullUrl(server, file, UploadVideoDto.serializer())
    }

    fun uploadOwnerPhotoRx(
        server: String,
        photo: MultipartBody.Part
    ): Flow<VKApiJsonString> {
        return rest.doMultipartFormFullUrl(server, photo, VKApiJsonString.serializer())
    }

    fun uploadChatPhotoRx(
        server: String,
        photo: MultipartBody.Part
    ): Flow<UploadChatPhotoDto> {
        return rest.doMultipartFormFullUrl(server, photo, UploadChatPhotoDto.serializer())
    }

    fun uploadPhotoToWallRx(
        server: String,
        photo: MultipartBody.Part
    ): Flow<VKApiJsonString> {
        return rest.doMultipartFormFullUrl(server, photo, VKApiJsonString.serializer())
    }

    fun uploadPhotoToMessageRx(
        server: String,
        photo: MultipartBody.Part
    ): Flow<VKApiJsonString> {
        return rest.doMultipartFormFullUrl(server, photo, VKApiJsonString.serializer())
    }

    fun uploadPhotoToAlbumRx(
        server: String,
        photo: MultipartBody.Part
    ): Flow<VKApiJsonString> {
        return rest.doMultipartFormFullUrl(server, photo, VKApiJsonString.serializer())
    }
}
