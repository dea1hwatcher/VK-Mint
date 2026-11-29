package com.vkmint.android.fragment.addproxy

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView

interface IAddProxyView : IMvpView, IErrorView {
    fun setAuthFieldsEnabled(enabled: Boolean)
    fun setAuthChecked(checked: Boolean)
    fun goBack()
}