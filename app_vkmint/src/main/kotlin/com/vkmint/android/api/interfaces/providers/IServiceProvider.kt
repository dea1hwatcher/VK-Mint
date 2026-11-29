package com.vkmint.android.api.interfaces.providers

import com.vkmint.android.api.TokenType
import com.vkmint.android.api.rest.IServiceRest
import kotlinx.coroutines.flow.Flow

interface IServiceProvider {
    fun <T : IServiceRest> provideService(
        accountId: Long,
        serviceClass: T,
        @TokenType vararg tokenTypes: Int
    ): Flow<T>
}