package com.vkmint.android.fragment.attachments.postedit

import com.vkmint.android.fragment.attachments.abspostedit.IBasePostEditView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.fragment.base.core.IToolbarView

interface IPostEditView : IBasePostEditView, IToastView, IToolbarView {
    fun closeAsSuccess()
    fun showConfirmExitDialog()
}