package com.vkmint.android.upload

import com.vkmint.android.api.PercentagePublisher
import com.vkmint.android.api.model.server.UploadServer
import kotlinx.coroutines.flow.Flow

interface IUploadable<T> {
    fun doUpload(
        upload: Upload,
        initialServer: UploadServer?,
        listener: PercentagePublisher?
    ): Flow<UploadResult<T>>
}