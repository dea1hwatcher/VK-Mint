package com.vkmint.android.fragment.friends.friendsbyphones

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.ContactConversation

interface IFriendsByPhonesView : IMvpView, IErrorView, IToastView {
    fun displayData(owners: List<ContactConversation>)
    fun notifyDataAdded(position: Int, count: Int)
    fun displayLoading(loading: Boolean)
    fun notifyDataSetChanged()
    fun showChat(accountId: Long, owner: ContactConversation)
}