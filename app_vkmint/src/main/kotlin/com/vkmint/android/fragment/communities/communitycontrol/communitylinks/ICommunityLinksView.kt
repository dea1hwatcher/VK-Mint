package com.vkmint.android.fragment.communities.communitycontrol.communitylinks

import com.vkmint.android.api.model.VKApiCommunity
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView

interface ICommunityLinksView : IErrorView, IMvpView {
    fun displayRefreshing(loadingNow: Boolean)
    fun notifyDataSetChanged()
    fun displayData(links: List<VKApiCommunity.Link>)
    fun openLink(link: String?)
}