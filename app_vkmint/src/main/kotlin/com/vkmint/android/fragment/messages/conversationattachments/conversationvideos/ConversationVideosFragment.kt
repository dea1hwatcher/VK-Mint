package com.vkmint.android.fragment.messages.conversationattachments.conversationvideos

import android.os.Bundle
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.fragment.messages.conversationattachments.abschatattachments.AbsChatAttachmentsFragment
import com.vkmint.android.fragment.videos.VideosAdapter
import com.vkmint.android.model.Video

class ConversationVideosFragment :
    AbsChatAttachmentsFragment<Video, ChatAttachmentVideoPresenter, IChatAttachmentVideoView>(),
    VideosAdapter.VideoOnClickListener, IChatAttachmentVideoView {
    override fun createLayoutManager(): RecyclerView.LayoutManager {
        val columns = resources.getInteger(R.integer.videos_column_count)
        return StaggeredGridLayoutManager(columns, StaggeredGridLayoutManager.VERTICAL)
    }

    override fun createAdapter(): RecyclerView.Adapter<*> {
        val adapter = VideosAdapter(emptyList())
        adapter.setVideoOnClickListener(this)
        return adapter
    }

    override fun onVideoClick(position: Int, video: Video) {
        presenter?.fireVideoOpen(
            video
        )
    }

    override fun onVideoLongClick(position: Int, video: Video): Boolean {
        presenter?.fireGoToMessagesLookup(
            video.msgPeerId,
            video.msgCmId
        )
        return true
    }

    override fun displayAttachments(data: MutableList<Video>) {
        val adapter = adapter as VideosAdapter?
        adapter?.setData(data)
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?): ChatAttachmentVideoPresenter {
        val accountId = requireArguments().getLong(Extra.ACCOUNT_ID)
        val peerId = requireArguments().getLong(Extra.PEER_ID)
        return ChatAttachmentVideoPresenter(peerId, accountId, saveInstanceState)
    }
}