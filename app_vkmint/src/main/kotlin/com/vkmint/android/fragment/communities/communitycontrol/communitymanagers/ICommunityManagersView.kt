package com.vkmint.android.fragment.communities.communitycontrol.communitymanagers

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.Manager
import com.vkmint.android.model.User

interface ICommunityManagersView : IErrorView, IMvpView, IToastView {
    fun notifyDataSetChanged()
    fun displayRefreshing(loadingNow: Boolean)
    fun displayData(managers: List<Manager>)
    fun goToManagerEditing(accountId: Long, groupId: Long, manager: Manager)
    fun showUserProfile(accountId: Long, user: User)
    fun startSelectProfilesActivity(accountId: Long, groupId: Long)
    fun startAddingUsersToManagers(accountId: Long, groupId: Long, users: ArrayList<User>)
    fun notifyItemRemoved(index: Int)
    fun notifyItemChanged(index: Int)
    fun notifyItemAdded(index: Int)
}