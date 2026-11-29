package com.vkmint.android.api

import com.vkmint.android.Includes.networkInterfaces
import com.vkmint.android.api.interfaces.INetworker

object Apis {
    fun get(): INetworker {
        return networkInterfaces
    }
}