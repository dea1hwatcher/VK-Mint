package com.vkmint.android.api.interfaces

import com.vkmint.android.AccountType
import com.vkmint.android.Constants
import com.vkmint.android.api.interfaces.providers.IOtherVKRestProvider
import com.vkmint.android.api.interfaces.providers.IVKRestProvider

interface INetworker {
    fun getVkRestProvider(): IVKRestProvider
    fun getOtherRestProvider(): IOtherVKRestProvider
    fun vkDefault(accountId: Long): IAccountApis
    fun vkManual(accountId: Long, accessToken: String): IAccountApis
    fun vkDirectAuth(
        @AccountType accountType: Int = Constants.DEFAULT_ACCOUNT_TYPE,
        customDevice: String? = null
    ): IAuthApi

    fun vkAuth(): IAuthApi
    fun localServerApi(): ILocalServerApi
    fun longpoll(): ILongpollApi
    fun uploads(): IUploadApi
}