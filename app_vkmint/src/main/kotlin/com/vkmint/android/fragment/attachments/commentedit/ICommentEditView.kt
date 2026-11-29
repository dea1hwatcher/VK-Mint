package com.vkmint.android.fragment.attachments.commentedit

import com.vkmint.android.fragment.attachments.absattachmentsedit.IBaseAttachmentsEditView
import com.vkmint.android.fragment.base.core.IProgressView
import com.vkmint.android.model.Comment

interface ICommentEditView : IBaseAttachmentsEditView, IProgressView {
    fun goBackWithResult(comment: Comment?)
    fun showConfirmWithoutSavingDialog()
    fun goBack()
}