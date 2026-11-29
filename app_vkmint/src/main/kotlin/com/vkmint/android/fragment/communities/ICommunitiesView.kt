package com.vkmint.android.fragment.communities

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Community
import com.vkmint.android.model.DataWrapper
import com.vkmint.android.model.Owner

interface ICommunitiesView : IMvpView, IErrorView {
    fun displayData(
        own: DataWrapper<Community>,
        filtered: DataWrapper<Community>,
        search: DataWrapper<Community>
    )

    fun notifyDataSetChanged()
    fun notifyOwnDataAdded(position: Int, count: Int)
    fun displayRefreshing(refreshing: Boolean)
    fun showCommunityWall(accountId: Long, community: Community)
    fun notifySearchDataAdded(position: Int, count: Int)
    fun showCommunityMenu(community: Community)
    fun showModCommunities(add: List<Owner>, remove: List<Owner>, accountId: Long, ownerId: Long)
}