package com.vkmint.android.api.validation

import com.vkmint.android.api.exceptions.OutOfDateException

interface IVKIdCaptchaProvider {
    fun requestCaptcha(redirectUri: String, domain: String)
    fun cancel(redirectUri: String)

    @Throws(OutOfDateException::class)
    fun lookupSuccessToken(redirectUri: String): String?

    fun enterState(redirectUri: String, successToken: String?)
}