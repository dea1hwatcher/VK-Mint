package com.vkmint.android.fragment.messages.conversationattachments.conversationposts

import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.vkmint.android.Extra
import com.vkmint.android.fragment.messages.conversationattachments.abschatattachments.AbsChatAttachmentsFragment
import com.vkmint.android.fragment.wall.wallattachments.wallmultiattachments.LinksAdapter
import com.vkmint.android.model.Link

class ConversationPostsFragment :
    AbsChatAttachmentsFragment<Link, ChatAttachmentPostsPresenter, IChatAttachmentPostsView>(),
    LinksAdapter.ActionListener, LinksAdapter.LinkConversationListener, IChatAttachmentPostsView {
    override fun createLayoutManager(): RecyclerView.LayoutManager {
        return LinearLayoutManager(requireActivity(), RecyclerView.VERTICAL, false)
    }

    override fun createAdapter(): RecyclerView.Adapter<*> {
        val simpleDocRecycleAdapter = LinksAdapter(mutableListOf())
        simpleDocRecycleAdapter.setActionListener(this)
        return simpleDocRecycleAdapter
    }

    override fun displayAttachments(data: MutableList<Link>) {
        if (adapter is LinksAdapter) {
            (adapter as LinksAdapter).setItems(data)
        }
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?) = ChatAttachmentPostsPresenter(
        requireArguments().getLong(Extra.PEER_ID),
        requireArguments().getLong(Extra.ACCOUNT_ID),
        saveInstanceState
    )

    override fun onLinkClick(index: Int, doc: Link) {
        presenter?.fireLinkClick(
            doc
        )
    }

    override fun onGoLinkConversation(doc: Link) {
        presenter?.fireGoToMessagesLookup(
            doc.msgPeerId,
            doc.msgCmId
        )
    }
}