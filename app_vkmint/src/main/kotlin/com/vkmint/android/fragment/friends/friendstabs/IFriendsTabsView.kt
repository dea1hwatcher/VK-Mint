package com.vkmint.android.fragment.friends.friendstabs

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.FriendsCounters

interface IFriendsTabsView : IMvpView, IErrorView {
    fun displayCounters(counters: FriendsCounters)
    fun configTabs(accountId: Long, userId: Long, isNotMyPage: Boolean)
    fun displayUserNameAtToolbar(userName: String?)
    fun setDrawerFriendsSectionSelected(selected: Boolean)
    fun onFriendsBirthday(accountId: Long, ownerId: Long)
}