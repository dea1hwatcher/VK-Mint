package com.vkmint.android.activity.captcha

data class VKCaptchaResult(
    val token: String?,
    val error: VKCaptchaError?,
    val domain: String? = null,
)
