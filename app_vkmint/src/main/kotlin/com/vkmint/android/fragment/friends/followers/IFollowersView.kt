package com.vkmint.android.fragment.friends.followers

import com.vkmint.android.fragment.absownerslist.ISimpleOwnersView
import com.vkmint.android.model.Owner

interface IFollowersView : ISimpleOwnersView {
    fun notifyRemoved(position: Int)
    fun showModFollowers(add: List<Owner>, remove: List<Owner>, accountId: Long, ownerId: Long)
}