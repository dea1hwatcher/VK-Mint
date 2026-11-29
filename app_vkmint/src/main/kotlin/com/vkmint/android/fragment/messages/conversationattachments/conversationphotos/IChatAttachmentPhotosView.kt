package com.vkmint.android.fragment.messages.conversationattachments.conversationphotos

import com.vkmint.android.fragment.messages.conversationattachments.abschatattachments.IBaseChatAttachmentsView
import com.vkmint.android.model.Photo
import com.vkmint.android.model.TmpSource

interface IChatAttachmentPhotosView : IBaseChatAttachmentsView<Photo> {
    fun goToTempPhotosGallery(accountId: Long, source: TmpSource, index: Int)
    fun goToTempPhotosGallery(accountId: Long, ptr: Long, index: Int)
}