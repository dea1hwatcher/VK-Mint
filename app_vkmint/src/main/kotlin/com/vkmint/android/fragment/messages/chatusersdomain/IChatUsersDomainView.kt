package com.vkmint.android.fragment.messages.chatusersdomain

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.AppChatUser
import com.vkmint.android.model.Owner

interface IChatUsersDomainView : IMvpView, IErrorView {
    fun displayData(users: List<AppChatUser>)
    fun notifyItemRemoved(position: Int)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun openUserWall(accountId: Long, user: Owner)
    fun addDomain(accountId: Long, user: Owner)
    fun displayRefreshing(refreshing: Boolean)
}