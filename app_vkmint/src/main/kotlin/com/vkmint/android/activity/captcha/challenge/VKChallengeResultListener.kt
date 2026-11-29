package com.vkmint.android.activity.captcha.challenge

import com.vkmint.android.activity.captcha.VKCaptchaResult

interface VKChallengeResultListener {

    fun onResult(result: VKCaptchaResult)

    fun onUserCancel()
}