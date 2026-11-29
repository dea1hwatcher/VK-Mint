package com.vkmint.android.fragment.attachments.repost

import com.vkmint.android.fragment.attachments.absattachmentsedit.IBaseAttachmentsEditView
import com.vkmint.android.fragment.base.core.IProgressView

interface IRepostView : IBaseAttachmentsEditView, IProgressView {
    fun goBack()
}