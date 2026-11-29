package com.vkmint.android.api.impl

import com.vkmint.android.api.interfaces.ILongpollApi
import com.vkmint.android.api.interfaces.providers.IOtherVKRestProvider
import com.vkmint.android.api.model.longpoll.VKApiLongpollUpdates
import com.vkmint.android.api.services.ILongpollUpdatesService
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat

class LongpollApi internal constructor(private val provider: IOtherVKRestProvider) :
    ILongpollApi {
    override fun getUpdates(
        server: String,
        key: String?,
        ts: Long,
        wait: Long,
        mode: Int,
        version: Int
    ): Flow<VKApiLongpollUpdates> {
        return provider.provideLongpollRest()
            .flatMapConcat {
                val ret = ILongpollUpdatesService()
                ret.addon(it)
                ret.getUpdates(server, "a_check", key, ts, wait, mode, version)
            }
    }
}