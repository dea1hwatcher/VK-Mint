package com.vkmint.android.api.interfaces.providers

import com.vkmint.android.api.services.IAuthService
import kotlinx.coroutines.flow.Flow

interface IDirectLoginServiceProvider {
    fun provideAuthService(): Flow<IAuthService>
}