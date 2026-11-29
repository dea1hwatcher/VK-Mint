package com.vkmint.android.longpoll

import com.vkmint.android.Constants
import com.vkmint.android.api.interfaces.INetworker
import com.vkmint.android.api.model.VKApiLongpollServer
import com.vkmint.android.api.model.longpoll.VKApiLongpollUpdates
import com.vkmint.android.nonNullNoEmpty
import com.vkmint.android.util.Logger.d
import com.vkmint.android.util.PersistentLogger.logThrowable
import com.vkmint.android.util.coroutines.CompositeJob
import com.vkmint.android.util.coroutines.CoroutinesUtils.fromIOToMain
import com.vkmint.android.util.coroutines.CoroutinesUtils.isActive
import com.vkmint.android.util.coroutines.CoroutinesUtils.toMain
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.time.Duration.Companion.milliseconds

internal class UserLongpoll(
    private val networker: INetworker,
    override val accountId: Long,
    private val callback: Callback
) : ILongpoll {
    private val delayedObservable: Flow<Boolean> = flow {
        while (isActive()) {
            delay(DELAY_ON_ERROR.milliseconds)
            emit(true)
        }
    }
    private val compositeJob = CompositeJob()
    private var key: String? = null
    private var server: String? = null
    private var ts: Long? = null

    private fun resetServerAttrs() {
        server = null
        key = null
        ts = null
    }

    override fun shutdown() {
        d(TAG, "shutdown, aid: $accountId")
        compositeJob.cancel()
    }

    override fun connect() {
        d(TAG, "connect, aid: $accountId")
        if (!isListeningNow) {
            get()
        }
    }

    private val isListeningNow: Boolean
        get() = compositeJob.size() > 0

    private fun onServerInfoReceived(info: VKApiLongpollServer) {
        d(TAG, "onResponse, info: $info")
        ts = info.ts
        key = info.key
        server = info.server
        get()
    }

    private fun onServerGetError(throwable: Throwable) {
        logThrowable("Longpoll, ServerGet", throwable)
        withDelay
    }

    private fun get() {
        compositeJob.clear()
        val serverIsValid = server.nonNullNoEmpty() && key.nonNullNoEmpty() && ts != null
        if (!serverIsValid) {
            compositeJob.add(
                networker.vkDefault(accountId)
                    .messages()
                    .getLongpollServer(true, V)
                    .fromIOToMain({ onServerInfoReceived(it) }) {
                        onServerGetError(
                            it
                        )
                    })
            return
        }
        compositeJob.add(
            networker.longpoll()
                .getUpdates(
                    "https://$server",
                    key,
                    ts ?: return,
                    Constants.LONGPOLL_WAIT,
                    MODE,
                    V
                )
                .fromIOToMain({ onUpdates(it) }) {
                    onUpdatesGetError(
                        it
                    )
                })
    }

    private fun onUpdates(updates: VKApiLongpollUpdates) {
        d(TAG, "onUpdates, updates: $updates")
        if (updates.failed > 0) {
            resetServerAttrs()
            withDelay
        } else {
            ts = updates.ts
            if (updates.updatesCount > 0) {
                fixUpdates(updates)
                callback.onUpdates(accountId, updates)
            }
            get()
        }
    }

    private fun fixUpdates(updates: VKApiLongpollUpdates) {
        updates.addMessageUpdates.nonNullNoEmpty {
            for (update in it) {
                if (update.peerId == accountId) {
                    update.isOut = true
                }
                if (update.isOut) {
                    update.from = accountId
                }
            }
        }
    }

    private fun onUpdatesGetError(throwable: Throwable) {
        logThrowable("Longpoll, UpdatesGet", throwable)
        withDelay
    }

    private val withDelay: Unit
        get() {
            compositeJob.add(delayedObservable.toMain { get() })
        }

    interface Callback {
        fun onUpdates(aid: Long, updates: VKApiLongpollUpdates)
    }

    companion object {
        private const val TAG = "Longpoll_TAG"
        private const val DELAY_ON_ERROR = 10 * 1000
        private const val V = 21
        private const val MODE = (1 shl 1) or  //получать вложения;
                (1 shl 3) or // возвращать расширенный набор событий;
                (1 shl 7) //возвращать с сообщением параметр random_id (random_id может быть передан при отправке сообщения методом messages.send).
    }
}
