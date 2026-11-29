package com.vkmint.android.fragment.messages.localjsontochat

import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Message
import com.vkmint.android.model.Peer

interface ILocalJsonToChatView : IMvpView, IErrorView,
    IAttachmentsPlacesView {
    fun displayData(posts: ArrayList<Message>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun setToolbarTitle(title: String?)
    fun setToolbarSubtitle(subtitle: String?)
    fun scroll_pos(pos: Int)
    fun displayToolbarAvatar(peer: Peer)
    fun attachments_mode(accountId: Long, last_selected: Int)
    fun resolveEmptyText(visible: Boolean)

    fun refetchReactionCache(accountId: Long)
}