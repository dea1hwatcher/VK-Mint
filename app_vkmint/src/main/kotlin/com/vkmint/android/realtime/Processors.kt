package com.vkmint.android.realtime

object Processors {
    val realtimeMessages: IRealtimeMessagesProcessor by lazy {
        RealtimeMessagesProcessor()
    }
}