package com.vkmint.android.api.model.response

import com.vkmint.android.api.adapters.LoginResponseDtoAdapter
import com.vkmint.android.api.model.Error
import kotlinx.serialization.Serializable

@Serializable(with = LoginResponseDtoAdapter::class)
class LoginResponse {
    // {"error":"need_captcha","captcha_sid":"665120559674","captcha_img":"https:\/\/api.vk.ru\/captcha.php?sid=665120559674"}
    var access_token: String? = null
    var user_id = 0L
    var error: String? = null
    var errorBasic: Error? = null
    var errorDescription: String? = null
    var validationType // 2fa_sms or 2fa_app
            : String? = null
    var redirect_uri: String? = null
    var phoneMask: String? = null
    var validation_sid: String? = null
    var expired_at: Long = 0
}