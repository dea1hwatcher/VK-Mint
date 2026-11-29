package com.vkmint.android.fragment.docs

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.DocFilter
import com.vkmint.android.model.Document
import com.vkmint.android.upload.Upload

interface IDocListView : IMvpView, IErrorView, IToastView {
    fun displayData(documents: MutableList<Document>, asImages: Boolean)
    fun showRefreshing(refreshing: Boolean)
    fun notifyDataSetChanged()
    fun notifyDataAdd(position: Int, count: Int)
    fun notifyDataRemoved(position: Int)
    fun openDocument(accountId: Long, document: Document)
    fun returnSelection(docs: ArrayList<Document>)
    fun goToGifPlayer(accountId: Long, gifs: ArrayList<Document>, selected: Int)
    fun requestReadExternalStoragePermission()
    fun startSelectUploadFileActivity(accountId: Long)
    fun setUploadDataVisible(visible: Boolean)
    fun displayUploads(data: List<Upload>)
    fun notifyUploadItemsAdded(position: Int, count: Int)
    fun notifyUploadItemChanged(position: Int)
    fun notifyUploadItemRemoved(position: Int)
    fun notifyUploadProgressChanged(position: Int, progress: Int, smoothly: Boolean)
    fun displayFilterData(filters: MutableList<DocFilter>)
    fun notifyFiltersChanged()
    fun setAdapterType(imagesOnly: Boolean)
    fun onMenuClick(index: Int, doc: Document, isMy: Boolean)
    fun onShareDocument(accountId: Long, document: Document)
    fun onOpenDocumentOwnerWall(accountId: Long, ownerId: Long)
}