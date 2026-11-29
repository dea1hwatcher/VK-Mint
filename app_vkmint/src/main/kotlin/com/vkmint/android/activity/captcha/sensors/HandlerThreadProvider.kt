package com.vkmint.android.activity.captcha.sensors

import android.os.HandlerThread
import java.util.concurrent.atomic.AtomicInteger

internal class HandlerThreadProvider(val name: String) {

    @Volatile
    private var handlerThread: HandlerThread? = null

    private var subscribersCount = AtomicInteger()

    @Suppress("ReturnCount")
    fun provide(): HandlerThread {
        handlerThread?.let {
            subscribersCount.incrementAndGet()
            return it
        }
        synchronized(this) {
            handlerThread?.let {
                subscribersCount.incrementAndGet()
                return it
            }
            return HandlerThread(name).apply { start() }.also {
                handlerThread = it
                subscribersCount.incrementAndGet()
            }
        }
    }

    fun release() {
        handlerThread ?: run {
            subscribersCount.set(0)
            return
        }
        synchronized(this) {
            handlerThread ?: run {
                subscribersCount.set(0)
                return
            }
            if (subscribersCount.decrementAndGet() <= 0) {
                subscribersCount.set(0)
                handlerThread?.quitSafely()
                handlerThread = null
            }
        }
    }
}
