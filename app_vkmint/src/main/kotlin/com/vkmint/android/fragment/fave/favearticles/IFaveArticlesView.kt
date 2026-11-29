package com.vkmint.android.fragment.fave.favearticles

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Article
import com.vkmint.android.model.Photo

interface IFaveArticlesView : IMvpView, IErrorView {
    fun displayData(articles: List<Article>)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun goToArticle(accountId: Long, article: Article)
    fun goToPhoto(accountId: Long, photo: Photo)
}