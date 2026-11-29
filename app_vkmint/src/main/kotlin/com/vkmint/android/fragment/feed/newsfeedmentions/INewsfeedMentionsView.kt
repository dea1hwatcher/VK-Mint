package com.vkmint.android.fragment.feed.newsfeedmentions

import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.NewsfeedComment

interface INewsfeedMentionsView : IAttachmentsPlacesView, IMvpView,
    IErrorView {
    fun displayData(data: List<NewsfeedComment>)
    fun notifyDataAdded(position: Int, count: Int)
    fun notifyDataSetChanged()
    fun showLoading(loading: Boolean)
}