package com.vkmint.android.fragment.messages.messageslook

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.messages.IBasicMessageListView
import com.vkmint.android.model.LoadMoreState
import com.vkmint.android.model.Message
import com.vkmint.android.model.Peer

interface IMessagesLookView : IBasicMessageListView, IErrorView {
    fun focusTo(index: Int)
    fun setupHeaders(@LoadMoreState upHeaderState: Int, @LoadMoreState downHeaderState: Int)
    fun forwardMessages(accountId: Long, messages: ArrayList<Message>)
    fun displayToolbarAvatar(accountId: Long, peer: Peer)
}