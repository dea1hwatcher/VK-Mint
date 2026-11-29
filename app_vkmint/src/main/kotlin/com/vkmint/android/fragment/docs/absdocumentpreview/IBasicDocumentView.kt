package com.vkmint.android.fragment.docs.absdocumentpreview

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.Document

interface IBasicDocumentView : IMvpView, IToastView, IErrorView {
    fun shareDocument(accountId: Long, document: Document)
    fun requestWriteExternalStoragePermission()
}