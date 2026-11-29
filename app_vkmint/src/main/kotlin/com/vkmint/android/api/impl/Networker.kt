package com.vkmint.android.api.impl

import com.vkmint.android.AccountType
import com.vkmint.android.api.OtherVKRestProvider
import com.vkmint.android.api.UploadRestProvider
import com.vkmint.android.api.VKMethodHttpClientFactory
import com.vkmint.android.api.VKRestProvider
import com.vkmint.android.api.interfaces.IAccountApis
import com.vkmint.android.api.interfaces.IAuthApi
import com.vkmint.android.api.interfaces.ILocalServerApi
import com.vkmint.android.api.interfaces.ILongpollApi
import com.vkmint.android.api.interfaces.INetworker
import com.vkmint.android.api.interfaces.IUploadApi
import com.vkmint.android.api.interfaces.providers.IDirectLoginServiceProvider
import com.vkmint.android.api.interfaces.providers.ILocalServerServiceProvider
import com.vkmint.android.api.interfaces.providers.IOtherVKRestProvider
import com.vkmint.android.api.interfaces.providers.IUploadRestProvider
import com.vkmint.android.api.interfaces.providers.IVKRestProvider
import com.vkmint.android.api.services.IAuthService
import com.vkmint.android.api.services.ILocalServerService
import com.vkmint.android.settings.IProxySettings
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class Networker(settings: IProxySettings) : INetworker {
    private val otherVkRestProvider: IOtherVKRestProvider = OtherVKRestProvider(settings)
    private val vkRestProvider: IVKRestProvider =
        VKRestProvider(settings, VKMethodHttpClientFactory())
    private val uploadRestProvider: IUploadRestProvider = UploadRestProvider(settings)
    override fun vkDefault(accountId: Long): IAccountApis {
        return VKApies.get(accountId, vkRestProvider)
    }

    override fun vkManual(accountId: Long, accessToken: String): IAccountApis {
        return VKApies.create(accountId, accessToken, vkRestProvider)
    }

    override fun getVkRestProvider(): IVKRestProvider {
        return vkRestProvider
    }

    override fun getOtherRestProvider(): IOtherVKRestProvider {
        return otherVkRestProvider
    }

    override fun vkDirectAuth(@AccountType accountType: Int, customDevice: String?): IAuthApi {
        return AuthApi(object : IDirectLoginServiceProvider {
            override fun provideAuthService(): Flow<IAuthService> {
                return otherVkRestProvider.provideAuthRest(accountType, customDevice)
                    .map {
                        val ret = IAuthService()
                        ret.addon(it)
                        ret
                    }
            }
        })
    }

    override fun vkAuth(): IAuthApi {
        return AuthApi(object : IDirectLoginServiceProvider {
            override fun provideAuthService(): Flow<IAuthService> {
                return otherVkRestProvider.provideAuthServiceRest()
                    .map {
                        val ret = IAuthService()
                        ret.addon(it)
                        ret
                    }
            }
        })
    }

    override fun localServerApi(): ILocalServerApi {
        return LocalServerApi(object : ILocalServerServiceProvider {
            override fun provideLocalServerService(): Flow<ILocalServerService> {
                return otherVkRestProvider.provideLocalServerRest()
                    .map {
                        val ret = ILocalServerService()
                        ret.addon(it)
                        ret
                    }
            }
        })
    }

    override fun longpoll(): ILongpollApi {
        return LongpollApi(otherVkRestProvider)
    }

    override fun uploads(): IUploadApi {
        return UploadApi(uploadRestProvider)
    }
}