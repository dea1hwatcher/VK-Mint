package com.vkmint.android.fragment.communities.communitycontrol.communitymembers

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Owner

interface ICommunityMembersView : IMvpView, IErrorView {
    fun displayData(users: List<Owner>)
    fun notifyItemRemoved(position: Int)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun openUserWall(accountId: Long, user: Owner)
    fun showRefreshing(refreshing: Boolean)
    fun onSearch(accountId: Long, groupId: Long)
    fun onOptions(filter: String?)
    fun showModMembers(add: List<Owner>, remove: List<Owner>, accountId: Long, ownerId: Long)
}