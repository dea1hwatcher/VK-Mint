package com.vkmint.android.fragment.docs.absdocumentpreview

import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.vkmint.android.R
import com.vkmint.android.activity.BaseMvpActivity
import com.vkmint.android.activity.SendAttachmentsActivity.Companion.startForSendAttachments
import com.vkmint.android.dialog.PostShareDialog.Methods
import com.vkmint.android.fragment.base.MenuAdapter
import com.vkmint.android.model.Document
import com.vkmint.android.model.EditingPostType
import com.vkmint.android.model.Text
import com.vkmint.android.model.menu.Item
import com.vkmint.android.place.PlaceUtil.goToPostCreation
import com.vkmint.android.util.AppPerms
import com.vkmint.android.util.Utils.shareLink

abstract class AbsDocumentPreviewActivity<P : BaseDocumentPresenter<V>, V : IBasicDocumentView> :
    BaseMvpActivity<P, V>(), IBasicDocumentView {

    abstract val requestWritePermission: AppPerms.DoRequestPermissions

    override fun requestWriteExternalStoragePermission() {
        requestWritePermission.launch()
    }

    override fun shareDocument(accountId: Long, document: Document) {
        val items: MutableList<Item> = ArrayList()
        items.add(Item(Methods.SHARE_LINK, Text(R.string.share_link)).setIcon(com.vkmint.common.R.drawable.web))
        items.add(
            Item(
                Methods.SEND_MESSAGE,
                Text(R.string.repost_send_message)
            ).setIcon(com.vkmint.common.R.drawable.share)
        )
        items.add(
            Item(
                Methods.REPOST_YOURSELF,
                Text(R.string.repost_to_wall)
            ).setIcon(R.drawable.ic_outline_share)
        )

        val mAdapter = MenuAdapter(this, items, true)
        MaterialAlertDialogBuilder(this)
            .setTitle(R.string.repost_document_title)
            .setAdapter(mAdapter) { _, which ->
                when (items[which].key) {
                    Methods.SHARE_LINK -> shareLink(
                        this,
                        document.generateWebLink(),
                        document.title
                    )

                    Methods.SEND_MESSAGE -> startForSendAttachments(this, accountId, document)

                    Methods.REPOST_YOURSELF -> goToPostCreation(
                        this,
                        accountId,
                        accountId,
                        EditingPostType.TEMP,
                        listOf(document)
                    )
                }
            }
            .setNegativeButton(R.string.button_cancel, null).show()
    }
}
