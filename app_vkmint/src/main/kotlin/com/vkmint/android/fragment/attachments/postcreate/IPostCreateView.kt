package com.vkmint.android.fragment.attachments.postcreate

import android.net.Uri
import com.vkmint.android.fragment.attachments.abspostedit.IBasePostEditView
import com.vkmint.android.fragment.base.core.IToolbarView

interface IPostCreateView : IBasePostEditView, IToolbarView {
    fun goBack()
    fun displayUploadUriSizeDialog(uris: List<Uri>)
}