package com.vkmint.android.fragment.attachments.commentcreate

import com.vkmint.android.fragment.attachments.absattachmentsedit.IBaseAttachmentsEditView

interface ICreateCommentView : IBaseAttachmentsEditView {
    fun returnDataToParent(textBody: String?)
    fun goBack()
}