package com.vkmint.android.fragment.search.peoplesearch

import com.vkmint.android.fragment.search.abssearch.IBaseSearchView
import com.vkmint.android.model.User

interface IPeopleSearchView : IBaseSearchView<User> {
    fun openUserWall(accountId: Long, user: User)
}