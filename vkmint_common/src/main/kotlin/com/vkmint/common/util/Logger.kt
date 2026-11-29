package com.vkmint.common.util

import android.util.Log
import com.vkmint.common.Common

object Logger {
    fun i(tag: String?, message: String) {
        if (Common.isDebug) {
            Log.i(tag, message)
        }
    }

    fun d(tag: String?, message: String) {
        if (Common.isDebug) {
            Log.d(tag, message)
        }
    }

    fun e(tag: String?, message: String) {
        if (Common.isDebug) {
            Log.e(tag, message)
        }
    }

    fun wtf(tag: String?, message: String) {
        if (Common.isDebug) {
            Log.wtf(tag, message)
        }
    }
}