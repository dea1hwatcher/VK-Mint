package com.vkmint.android.fragment.messages.conversationattachments.conversationphotos

import android.app.Activity
import android.os.Bundle
import androidx.activity.result.contract.ActivityResultContracts
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.fragment.fave.favephotos.FavePhotosAdapter
import com.vkmint.android.fragment.fave.favephotos.FavePhotosAdapter.PhotoConversationListener
import com.vkmint.android.fragment.messages.conversationattachments.abschatattachments.AbsChatAttachmentsFragment
import com.vkmint.android.model.Photo
import com.vkmint.android.model.TmpSource
import com.vkmint.android.place.PlaceFactory.getTmpSourceGalleryPlace

class ConversationPhotosFragment :
    AbsChatAttachmentsFragment<Photo, ChatAttachmentPhotoPresenter, IChatAttachmentPhotosView>(),
    FavePhotosAdapter.PhotoSelectionListener, PhotoConversationListener, IChatAttachmentPhotosView {
    private val requestPhotoUpdate = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK && result.data != null && (result.data
                ?: return@registerForActivityResult)
                .extras != null
        ) {
            val ps = ((result.data ?: return@registerForActivityResult).extras
                ?: return@registerForActivityResult).getInt(Extra.POSITION)
            (adapter as FavePhotosAdapter?)?.updateCurrentPosition(ps)
            mRecyclerView?.scrollToPosition(ps)
        }
    }

    override fun createLayoutManager(): RecyclerView.LayoutManager {
        val columns = resources.getInteger(R.integer.photos_column_count)
        return GridLayoutManager(requireActivity(), columns)
    }

    override fun createAdapter(): RecyclerView.Adapter<*> {
        val apiPhotoFavePhotosAdapter = FavePhotosAdapter(requireActivity(), emptyList())
        apiPhotoFavePhotosAdapter.setPhotoSelectionListener(this)
        apiPhotoFavePhotosAdapter.setPhotoConversationListener(this)
        return apiPhotoFavePhotosAdapter
    }

    override fun onPhotoClicked(position: Int, photo: Photo) {
        presenter?.firePhotoClick(
            position
        )
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?): ChatAttachmentPhotoPresenter {
        val accountId = requireArguments().getLong(Extra.ACCOUNT_ID)
        val peerId = requireArguments().getLong(Extra.PEER_ID)
        return ChatAttachmentPhotoPresenter(peerId, accountId, saveInstanceState)
    }

    override fun displayAttachments(data: MutableList<Photo>) {
        val adapter = adapter as FavePhotosAdapter?
        adapter?.setData(data)
    }

    override fun goToTempPhotosGallery(accountId: Long, source: TmpSource, index: Int) {
        getTmpSourceGalleryPlace(accountId, source, index).setActivityResultLauncher(
            requestPhotoUpdate
        ).tryOpenWith(requireActivity())
    }

    override fun goToTempPhotosGallery(accountId: Long, ptr: Long, index: Int) {
        getTmpSourceGalleryPlace(
            accountId,
            ptr,
            index
        ).setActivityResultLauncher(requestPhotoUpdate).tryOpenWith(requireActivity())
    }

    override fun onGoPhotoConversation(photo: Photo) {
        presenter?.fireGoToMessagesLookup(
            photo.msgPeerId,
            photo.msgCmId
        )
    }
}