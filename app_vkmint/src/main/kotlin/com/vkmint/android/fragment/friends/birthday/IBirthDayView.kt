package com.vkmint.android.fragment.friends.birthday

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.BirthDay
import com.vkmint.android.model.User

interface IBirthDayView : IMvpView, IErrorView {
    fun displayData(users: List<BirthDay>)
    fun notifyDataSetChanged()
    fun showRefreshing(refreshing: Boolean)
    fun goToWall(accountId: Long, user: User)
    fun moveTo(pos: Int)
}
