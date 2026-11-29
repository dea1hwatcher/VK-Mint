package com.vkmint.android.api.interfaces.providers

import com.vkmint.android.AccountType
import com.vkmint.android.model.ProxyConfig
import okhttp3.OkHttpClient

interface IVKMethodHttpClientFactory {
    fun createDefaultVkHttpClient(accountId: Long, config: ProxyConfig?): OkHttpClient.Builder
    fun createCustomVkHttpClient(
        accountId: Long,
        token: String,
        config: ProxyConfig?
    ): OkHttpClient.Builder

    fun createRawVkApiOkHttpClient(
        @AccountType type: Int,
        customDeviceName: String?,
        config: ProxyConfig?
    ): OkHttpClient.Builder
}