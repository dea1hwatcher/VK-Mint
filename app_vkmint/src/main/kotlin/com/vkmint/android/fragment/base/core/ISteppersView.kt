package com.vkmint.android.fragment.base.core

import com.vkmint.android.view.steppers.base.AbsStepsHost

interface ISteppersView<H : AbsStepsHost<*>> : IMvpView {
    fun updateStepView(step: Int)
    fun moveSteppers(from: Int, to: Int)
    fun goBack()
    fun hideKeyboard()
    fun updateStepButtonsAvailability(step: Int)
    fun attachSteppersHost(mHost: H)
}