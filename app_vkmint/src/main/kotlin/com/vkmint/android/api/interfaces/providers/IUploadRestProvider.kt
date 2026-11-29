package com.vkmint.android.api.interfaces.providers

import com.vkmint.android.api.rest.SimplePostHttp
import kotlinx.coroutines.flow.Flow

interface IUploadRestProvider {
    fun provideUploadRest(): Flow<SimplePostHttp>
}