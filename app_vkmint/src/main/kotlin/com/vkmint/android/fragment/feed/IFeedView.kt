package com.vkmint.android.fragment.feed

import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.FeedSource
import com.vkmint.android.model.LoadMoreState
import com.vkmint.android.model.News

interface IFeedView : IAttachmentsPlacesView, IMvpView, IErrorView, IToastView {
    fun displayFeedSources(sources: MutableList<FeedSource>)
    fun notifyFeedSourcesChanged()
    fun notifyFeedSourcesAdded(position: Int, count: Int)
    fun notifyFeedSourcesRemoved(position: Int, count: Int)
    fun displayFeed(data: MutableList<News>, rawScrollState: String?)
    fun notifyFeedDataChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun notifyDataRemoved(position: Int, count: Int)
    fun notifyItemChanged(position: Int)
    fun setupLoadMoreFooter(@LoadMoreState state: Int)
    fun showRefreshing(refreshing: Boolean)
    fun scrollFeedSourcesToPosition(position: Int)
    fun scrollTo(pos: Int)
    override fun goToLikes(accountId: Long, type: String, ownerId: Long, id: Int)
    override fun goToReposts(accountId: Long, type: String, ownerId: Long, id: Int)
    fun goToPostComments(accountId: Long, postId: Int, ownerId: Long)
    fun showSuccessToast()
    fun askToReload()
}