package com.vkmint.android.api.interfaces.providers

import com.vkmint.android.AccountType
import com.vkmint.android.api.rest.SimplePostHttp
import kotlinx.coroutines.flow.Flow

interface IOtherVKRestProvider {
    fun provideAuthRest(
        @AccountType accountType: Int,
        customDevice: String?
    ): Flow<SimplePostHttp>

    fun provideAuthServiceRest(): Flow<SimplePostHttp>
    fun provideLongpollRest(): Flow<SimplePostHttp>
    fun provideLocalServerRest(): Flow<SimplePostHttp>
}