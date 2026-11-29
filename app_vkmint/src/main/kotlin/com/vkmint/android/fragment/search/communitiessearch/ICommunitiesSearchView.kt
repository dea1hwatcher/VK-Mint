package com.vkmint.android.fragment.search.communitiessearch

import com.vkmint.android.fragment.search.abssearch.IBaseSearchView
import com.vkmint.android.model.Community

interface ICommunitiesSearchView : IBaseSearchView<Community> {
    fun openCommunityWall(accountId: Long, community: Community)
}