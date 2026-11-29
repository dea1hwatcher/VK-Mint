package com.vkmint.android.api.rest

class HttpException(val code: Int, val retryAfterSeconds: Long? = null) : RuntimeException(
    getMessage(
        code
    )
) {
    companion object {
        internal fun getMessage(code: Int): String {
            return "HTTP $code"
        }
    }
}
