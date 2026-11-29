package com.vkmint.common.util.coroutines

import com.vkmint.common.Common
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

object CommonCoroutines {
    private val exceptionHandler = CoroutineExceptionHandler { _, throwable ->
        if (Common.isDebug) {
            throwable.printStackTrace()
        }
    }

    @PublishedApi
    internal val mainScope = CoroutineScope(SupervisorJob() + Dispatchers.Main + exceptionHandler)

    suspend inline fun isActive(): Boolean = currentCoroutineContext().isActive

    inline fun <reified T> Flow<T>.fromIOToMain(
        crossinline onSuccess: suspend CoroutineScope.(result: T) -> Unit,
        crossinline onError: suspend CoroutineScope.(exception: Throwable) -> Unit
    ): Job {
        return mainScope.launch {
            try {
                this@fromIOToMain.flowOn(Dispatchers.IO)
                    .catch { t ->
                        if (t is CancellationException) throw t
                        if (Common.isDebug) {
                            t.printStackTrace()
                        }
                        onError(t)
                    }
                    .collect { value ->
                        onSuccess(value)
                    }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                if (Common.isDebug) {
                    e.printStackTrace()
                }
                onError(e)
            }
        }
    }

    inline fun <reified T> Flow<T>.fromIOToMain(
        crossinline onSuccess: suspend CoroutineScope.(result: T) -> Unit
    ): Job {
        return mainScope.launch {
            try {
                this@fromIOToMain.flowOn(Dispatchers.IO)
                    .catch { t ->
                        if (t is CancellationException) throw t
                        if (Common.isDebug) {
                            t.printStackTrace()
                        }
                    }
                    .collect { value ->
                        onSuccess(value)
                    }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Throwable) {
                if (Common.isDebug) {
                    e.printStackTrace()
                }
            }
        }
    }
}
