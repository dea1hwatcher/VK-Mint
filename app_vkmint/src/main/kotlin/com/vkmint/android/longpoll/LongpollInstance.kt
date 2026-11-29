package com.vkmint.android.longpoll

import com.vkmint.android.Includes.networkInterfaces
import com.vkmint.android.realtime.Processors.realtimeMessages

object LongpollInstance {
    val longpollManager: ILongpollManager by lazy {
        AndroidLongpollManager(networkInterfaces, realtimeMessages)
    }
}