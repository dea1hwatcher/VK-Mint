package com.vkmint.android.dialog.directauth

import androidx.annotation.StringRes
import com.vkmint.android.api.auth.VkIdSession
import com.vkmint.android.api.model.ecosystem.EcosystemGetVerificationMethods
import com.vkmint.android.api.model.ecosystem.EcosystemProfile
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView

interface IDirectAuthIdVKView : IMvpView, IErrorView {
    fun setNextFlowButtonParams(enabled: Boolean, @StringRes text: Int)
    fun setSavePasswordVisible(visible: Boolean)
    fun displayLoading(loading: Boolean)
    fun hideKeyboard()
    fun setCodeRootVisible(visible: Boolean)
    fun setUserNameRootVisible(visible: Boolean)
    fun setValidationMethods(
        visible: Boolean,
        methods: List<EcosystemGetVerificationMethods.Method>?
    )

    fun setPasswordRootVisible(visible: Boolean)
    fun updateAuthProfile(authProfile: EcosystemProfile?)
    fun onSetInfoOrErrorMessage(currentInfoMessage: String?, currentInfoIsError: Boolean)
    fun openVKIdCaptcha(request: VkIdSession.Request, redirectUri: String?, domain: String?)
    fun openImageCaptcha(request: VkIdSession.Request, image: String)
    fun returnSuccessToParent(
        userId: Long,
        accessToken: String?,
        login: String?,
        password: String?,
        twoFA: String?,
        isSave: Boolean
    )

    fun returnSuccessValidation(
        url: String?,
        login: String?,
        password: String?,
        twoFA: String?,
        isSave: Boolean
    )

    fun cleanCode()
    fun cancelAuth()
}
