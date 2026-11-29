package com.vkmint.android.api.interfaces.providers

import com.vkmint.android.api.services.ILocalServerService
import kotlinx.coroutines.flow.Flow

interface ILocalServerServiceProvider {
    fun provideLocalServerService(): Flow<ILocalServerService>
}