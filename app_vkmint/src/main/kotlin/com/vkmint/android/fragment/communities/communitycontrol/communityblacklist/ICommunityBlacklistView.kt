package com.vkmint.android.fragment.communities.communitycontrol.communityblacklist

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.Banned
import com.vkmint.android.model.User

interface ICommunityBlacklistView : IErrorView, IMvpView, IToastView {
    fun displayRefreshing(loadingNow: Boolean)
    fun notifyDataSetChanged()
    fun diplayData(data: List<Banned>)
    fun notifyItemRemoved(index: Int)
    fun openBanEditor(accountId: Long, groupId: Long, banned: Banned)
    fun startSelectProfilesActivity(accountId: Long, groupId: Long)
    fun addUsersToBan(accountId: Long, groupId: Long, users: ArrayList<User>)
    fun notifyItemsAdded(position: Int, size: Int)
}