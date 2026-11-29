package com.vkmint.android.activity.captcha

interface VKCaptchaResultListener {
    fun onResult(result: VKCaptchaResult)
    fun onUserCancel()
}
