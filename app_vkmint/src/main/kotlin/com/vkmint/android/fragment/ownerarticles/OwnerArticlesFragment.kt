package com.vkmint.android.fragment.ownerarticles

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.ActivityFeatures
import com.vkmint.android.activity.ActivityUtils.supportToolbarFor
import com.vkmint.android.activity.SendAttachmentsActivity.Companion.startForSendAttachments
import com.vkmint.android.fragment.base.BaseMvpFragment
import com.vkmint.android.listener.EndlessRecyclerOnScrollListener
import com.vkmint.android.listener.OnSectionResumeCallback
import com.vkmint.android.listener.PicassoPauseOnScrollListener
import com.vkmint.android.model.Article
import com.vkmint.android.model.Photo
import com.vkmint.android.place.PlaceFactory.getExternalLinkPlace
import com.vkmint.android.place.PlaceFactory.getSimpleGalleryPlace
import com.vkmint.android.util.ViewUtils.setupSwipeRefreshLayoutWithCurrentTheme

class OwnerArticlesFragment : BaseMvpFragment<OwnerArticlesPresenter, IOwnerArticlesView>(),
    IOwnerArticlesView, SwipeRefreshLayout.OnRefreshListener, OwnerArticlesAdapter.ClickListener {
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private var mAdapter: OwnerArticlesAdapter? = null
    private var mEmpty: TextView? = null
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_owner_articles, container, false)
        val recyclerView: RecyclerView = root.findViewById(R.id.content_list)
        (requireActivity() as AppCompatActivity).setSupportActionBar(root.findViewById(R.id.toolbar))

        ViewCompat.setOnApplyWindowInsetsListener(root) { _, windowInsets ->
            val insets =
                windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            root.findViewById<View>(R.id.toolbar)?.setPadding(0, insets.top, 0, 0)
            WindowInsetsCompat.CONSUMED
        }

        mSwipeRefreshLayout = root.findViewById(R.id.refresh)
        mSwipeRefreshLayout?.setOnRefreshListener(this)
        setupSwipeRefreshLayoutWithCurrentTheme(requireActivity(), mSwipeRefreshLayout)
        mEmpty = root.findViewById(R.id.empty)
        recyclerView.layoutManager = LinearLayoutManager(requireActivity())
        PicassoPauseOnScrollListener.addListener(recyclerView)
        recyclerView.addOnScrollListener(object : EndlessRecyclerOnScrollListener() {
            override fun onScrollToLastElement() {
                presenter?.fireScrollToEnd()
            }
        })
        mSwipeRefreshLayout = root.findViewById(R.id.refresh)
        mSwipeRefreshLayout?.setOnRefreshListener(this)
        setupSwipeRefreshLayoutWithCurrentTheme(requireActivity(), mSwipeRefreshLayout)
        mAdapter = OwnerArticlesAdapter(emptyList())
        mAdapter?.setClickListener(this)
        recyclerView.adapter = mAdapter
        resolveEmptyTextVisibility()
        return root
    }

    override fun onRefresh() {
        presenter?.fireRefresh()
    }

    override fun displayData(articles: List<Article>) {
        if (mAdapter != null) {
            mAdapter?.setData(articles)
            resolveEmptyTextVisibility()
        }
    }

    override fun notifyDataSetChanged() {
        if (mAdapter != null) {
            mAdapter?.notifyDataSetChanged()
            resolveEmptyTextVisibility()
        }
    }

    override fun notifyDataAdded(position: Int, count: Int) {
        if (mAdapter != null) {
            mAdapter?.notifyItemRangeInserted(position, count)
            resolveEmptyTextVisibility()
        }
    }

    private fun resolveEmptyTextVisibility() {
        if (mEmpty != null && mAdapter != null) {
            mEmpty?.visibility =
                if (mAdapter?.itemCount == 0) View.VISIBLE else View.GONE
        }
    }

    override fun showRefreshing(refreshing: Boolean) {
        mSwipeRefreshLayout?.post { mSwipeRefreshLayout?.isRefreshing = refreshing }
    }

    override fun goToArticle(accountId: Long, article: Article) {
        article.uRL?.let {
            getExternalLinkPlace(
                accountId,
                it,
                article.ownerName,
                "article_" + article.ownerId + "_" + article.id
            ).tryOpenWith(requireActivity())
        }
    }

    override fun goToPhoto(accountId: Long, photo: Photo) {
        val temp = ArrayList(listOf(photo))
        getSimpleGalleryPlace(accountId, temp, 0, false).tryOpenWith(requireActivity())
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?) = OwnerArticlesPresenter(
        requireArguments().getLong(
            Extra.ACCOUNT_ID
        ), requireArguments().getLong(Extra.OWNER_ID), saveInstanceState
    )

    override fun onResume() {
        super.onResume()
        val actionBar = supportToolbarFor(this)
        if (actionBar != null) {
            actionBar.setTitle(R.string.articles)
            actionBar.subtitle = null
        }
        if (requireActivity() is OnSectionResumeCallback) {
            (requireActivity() as OnSectionResumeCallback).onClearSelection()
        }
        ActivityFeatures.Builder()
            .begin()
            .setHideNavigationMenu(false)
            .build()
            .apply(requireActivity())
    }

    override fun onArticleClick(article: Article) {
        presenter?.fireArticleClick(
            article
        )
    }

    override fun onPhotosOpen(photo: Photo) {
        presenter?.firePhotoClick(
            photo
        )
    }

    override fun onDelete(index: Int, article: Article) {
        presenter?.fireArticleDelete(
            index,
            article
        )
    }

    override fun onAdd(index: Int, article: Article) {
        presenter?.fireArticleAdd(
            index,
            article
        )
    }

    override fun onShare(article: Article) {
        startForSendAttachments(
            requireActivity(),
            requireArguments().getLong(Extra.ACCOUNT_ID),
            article
        )
    }

    companion object {
        fun newInstance(accountId: Long, ownerId: Long): OwnerArticlesFragment {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putLong(Extra.OWNER_ID, ownerId)
            val fragment = OwnerArticlesFragment()
            fragment.arguments = args
            return fragment
        }
    }
}