package com.vkmint.android.fragment.requestexecute

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IProgressView
import com.vkmint.android.fragment.base.core.IToastView

interface IRequestExecuteView : IMvpView, IErrorView, IProgressView,
    IToastView {
    fun displayBody(body: String?)
    fun hideKeyboard()
    fun requestWriteExternalStoragePermission()
}