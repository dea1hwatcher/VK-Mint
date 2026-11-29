package com.vkmint.android.fragment.communities.groupchats

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.GroupChats
import com.vkmint.android.model.LoadMoreState

interface IGroupChatsView : IMvpView, IErrorView {
    fun displayData(chats: MutableList<GroupChats>)
    fun notifyDataSetChanged()
    fun notifyDataAdd(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun setupLoadMore(@LoadMoreState state: Int)
    fun goToChat(accountId: Long, chat_id: Long)
}