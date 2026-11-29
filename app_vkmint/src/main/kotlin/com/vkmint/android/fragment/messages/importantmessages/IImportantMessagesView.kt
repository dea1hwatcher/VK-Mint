package com.vkmint.android.fragment.messages.importantmessages

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.messages.IBasicMessageListView
import com.vkmint.android.model.Message

interface IImportantMessagesView : IBasicMessageListView, IErrorView {
    fun showRefreshing(refreshing: Boolean)
    fun forwardMessages(accountId: Long, messages: ArrayList<Message>)
    fun goToMessagesLookup(accountId: Long, peerId: Long, cmId: Int)
}