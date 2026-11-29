package com.vkmint.android.fragment.audio.catalog_v2.sections

import android.Manifest
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.ActivityFeatures
import com.vkmint.android.activity.ActivityUtils.supportToolbarFor
import com.vkmint.android.fragment.base.BaseMvpFragment
import com.vkmint.android.listener.EndlessRecyclerOnScrollListener
import com.vkmint.android.listener.OnSectionResumeCallback
import com.vkmint.android.listener.PicassoPauseOnScrollListener
import com.vkmint.android.media.music.MusicPlaybackController
import com.vkmint.android.model.AbsModel
import com.vkmint.android.model.AudioPlaylist
import com.vkmint.android.model.LoadMoreState
import com.vkmint.common.orZero
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceFactory
import com.vkmint.android.settings.Settings
import com.vkmint.common.trimmedNonNullNoEmpty
import com.vkmint.android.util.AppPerms.DoRequestPermissions
import com.vkmint.android.util.AppPerms.requestPermissionsAbs
import com.vkmint.android.util.ViewUtils.setupSwipeRefreshLayoutWithCurrentTheme
import com.vkmint.android.view.LoadMoreFooterHelper
import com.vkmint.common.view.MySearchView
import com.vkmint.android.view.navigation.AbsNavigationView

class CatalogV2SectionFragment :
    BaseMvpFragment<CatalogV2SectionPresenter, ICatalogV2SectionView>(),
    ICatalogV2SectionView, CatalogV2SectionAdapter.ClickListener {
    private val requestWritePermission: DoRequestPermissions = requestPermissionsAbs(
        arrayOf(
            Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.READ_EXTERNAL_STORAGE
        )
    ) { customToast?.showToast(R.string.permission_all_granted_text) }
    private var mEmpty: TextView? = null
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private var mAdapter: CatalogV2SectionAdapter? = null
    private var mLoadMoreFooterHelper: LoadMoreFooterHelper? = null
    private var recyclerView: RecyclerView? = null
    private var mySearchView: MySearchView? = null
    private var inTabsContainer = false
    private var supportSearch = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        inTabsContainer = requireArguments().getBoolean(Extra.IN_TABS_CONTAINER)
        supportSearch = requireArguments().getBoolean(EXTRA_SEARCH)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(
            if (supportSearch) R.layout.fragment_catalog_v2_section_with_search else R.layout.fragment_catalog_v2_section,
            container,
            false
        )
        val toolbar: Toolbar = root.findViewById(R.id.toolbar)
        if (!inTabsContainer) {
            toolbar.visibility = View.VISIBLE
            (requireActivity() as AppCompatActivity).setSupportActionBar(toolbar)
            ViewCompat.setOnApplyWindowInsetsListener(root) { _, windowInsets ->
                val insets =
                    windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
                root.findViewById<View>(R.id.toolbar)?.setPadding(0, insets.top, 0, 0)
                WindowInsetsCompat.CONSUMED
            }
        } else {
            toolbar.visibility = View.GONE
        }
        mEmpty = root.findViewById(R.id.fragment_audio_catalog_empty_text)
        recyclerView = root.findViewById(R.id.recycleView)
        recyclerView?.layoutManager = LinearLayoutManager(requireActivity())
        //recyclerView.setRecycledViewPool(CatalogV2SectionAdapter.poolCatalogV2Section)
        PicassoPauseOnScrollListener.addListener(recyclerView)
        recyclerView?.addOnScrollListener(object : EndlessRecyclerOnScrollListener(4, 1000, false) {
            override fun onScrollToLastElement() {
                presenter?.onNext()
            }
        })
        mSwipeRefreshLayout = root.findViewById(R.id.refresh)
        mSwipeRefreshLayout?.setOnRefreshListener {
            presenter?.fireRefresh()
        }
        setupSwipeRefreshLayoutWithCurrentTheme(requireActivity(), mSwipeRefreshLayout)
        mAdapter = CatalogV2SectionAdapter(
            data = mutableListOf(),
            accountId = requireArguments().getLong(Extra.ACCOUNT_ID),
            context = requireActivity()
        )
        mAdapter?.setClickListener(this)
        val footerView =
            inflater.inflate(R.layout.footer_load_more, recyclerView, false) as ViewGroup
        mLoadMoreFooterHelper =
            LoadMoreFooterHelper.createFrom(footerView, object : LoadMoreFooterHelper.Callback {
                override fun onLoadMoreClick() {
                    presenter?.onNext()
                }
            })
        mAdapter?.addFooter(footerView)
        recyclerView?.adapter = mAdapter
        resolveEmptyText()
        val gotoButton: FloatingActionButton = root.findViewById(R.id.goto_button)

        gotoButton.setOnLongClickListener {
            val curr = MusicPlaybackController.currentAudio
            if (curr != null) {
                PlaceFactory.getPlayerPlace(requireArguments().getLong(Extra.ACCOUNT_ID))
                    .tryOpenWith(requireActivity())
            } else {
                customToast?.showToastError(R.string.null_audio)
            }
            true
        }

        gotoButton.setOnClickListener {
            val curr = MusicPlaybackController.currentAudio
            if (curr != null) {
                val index =
                    presenter?.getAudioPos(null, curr) ?: -1
                if (index >= 0) {
                    recyclerView?.scrollToPosition(
                        index + mAdapter?.headersCount.orZero()
                    )
                } else customToast?.showToast(R.string.audio_not_found)
            } else customToast?.showToastError(R.string.null_audio)
        }
        if (supportSearch) {
            mySearchView = root.findViewById(R.id.searchview)
            mySearchView?.setRightButtonVisibility(false)
            mySearchView?.setLeftIcon(com.vkmint.common.R.drawable.magnify)
            mySearchView?.setOnBackButtonClickListener(object :
                MySearchView.OnBackButtonClickListener {
                override fun onBackButtonClick() {
                    if (mySearchView?.text.trimmedNonNullNoEmpty()) {
                        presenter?.fireSearchRequestSubmitted(
                            mySearchView?.text?.toString()?.trim()
                        )
                    }
                }
            })
            mySearchView?.setOnQueryTextListener(object : MySearchView.OnQueryTextListener {
                override fun onQueryTextSubmit(query: String?): Boolean {
                    presenter?.fireSearchRequestSubmitted(
                        query
                    )
                    return false
                }

                override fun onQueryTextChange(newText: String?): Boolean {
                    return false
                }
            })
        }
        return root
    }

    override fun search(accountId: Long, q: String) {
        PlaceFactory.getCatalogV2AudioCatalogPlace(accountId, accountId, null, q, null)
            .tryOpenWith(requireActivity())
    }

    override fun updateLayoutManager(type: String) {
        mAdapter?.updateContentType(type)
        recyclerView?.let {
            it.layoutManager = when (type) {
                "links" -> {
                    mLoadMoreFooterHelper?.updateLoadMoreButton(true)
                    val columnCount = resources.getInteger(R.integer.catalog_2_link_column_count)
                    GridLayoutManager(requireActivity(), columnCount)
                }

                "music_recommended_playlists" -> {
                    mLoadMoreFooterHelper?.updateLoadMoreButton(true)
                    val columnCount =
                        resources.getInteger(R.integer.catalog_2_recommended_playlists_column_count)
                    GridLayoutManager(requireActivity(), columnCount)
                }

                "music_playlists" -> {
                    mLoadMoreFooterHelper?.updateLoadMoreButton(true)
                    val columnCount =
                        resources.getInteger(R.integer.catalog_2_music_playlists_column_count)
                    GridLayoutManager(requireActivity(), columnCount)
                }

                "videos", "artist_videos" -> {
                    mLoadMoreFooterHelper?.updateLoadMoreButton(true)
                    val columnCount = resources.getInteger(R.integer.catalog_2_videos_column_count)
                    GridLayoutManager(requireActivity(), columnCount)
                }

                else -> {
                    mLoadMoreFooterHelper?.updateLoadMoreButton(false)
                    LinearLayoutManager(requireActivity())
                }
            }
            mAdapter?.setLayoutManager(it.layoutManager)
        }
    }

    override fun setupLoadMoreFooter(@LoadMoreState state: Int) {
        mLoadMoreFooterHelper?.switchToState(state)
    }

    private fun resolveEmptyText() {
        if (mEmpty != null && mAdapter != null) {
            mEmpty?.visibility =
                if (mAdapter?.itemCount == 0) View.VISIBLE else View.GONE
        }
    }

    override fun onResume() {
        super.onResume()
        if (!inTabsContainer) {
            Settings.get().ui().notifyPlaceResumed(Place.AUDIOS)
            val actionBar = supportToolbarFor(this)
            if (actionBar != null) {
                actionBar.setTitle(R.string.audio_catalog)
                actionBar.subtitle = null
            }
            if (requireActivity() is OnSectionResumeCallback) {
                (requireActivity() as OnSectionResumeCallback).onSectionResume(AbsNavigationView.SECTION_ITEM_AUDIOS)
            }
            ActivityFeatures.Builder()
                .begin()
                .setHideNavigationMenu(false)
                .build()
                .apply(requireActivity())
        }
    }

    override fun displayData(pages: MutableList<AbsModel>) {
        if (mAdapter != null) {
            mAdapter?.setItems(pages)
            resolveEmptyText()
        }
    }

    override fun notifyDataSetChanged() {
        if (mAdapter != null) {
            mAdapter?.notifyDataSetChanged()
            resolveEmptyText()
        }
    }

    override fun notifyDataAdded(position: Int, count: Int) {
        if (mAdapter != null) {
            mAdapter?.notifyItemBindableRangeInserted(position, count)
            resolveEmptyText()
        }
    }

    override fun notifyDataChanged(position: Int, count: Int) {
        if (mAdapter != null) {
            mAdapter?.notifyItemBindableRangeChanged(position, count)
            resolveEmptyText()
        }
    }

    override fun showRefreshing(refreshing: Boolean) {
        mSwipeRefreshLayout?.isRefreshing = refreshing
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?) = CatalogV2SectionPresenter(
        requireArguments().getLong(Extra.ACCOUNT_ID),
        requireArguments().getString(Extra.SECTION_ID)!!,
        saveInstanceState
    )

    override fun onAddPlayList(index: Int, album: AudioPlaylist) {
        presenter?.onAdd(
            album
        )
    }

    override fun onRequestWritePermissions() {
        requestWritePermission.launch()
    }

    override fun onNext(loading: Boolean) {
        presenter?.changeActualBlockLoading(loading)
    }

    override fun onError(throwable: Throwable) {
        showThrowable(throwable)
        presenter?.changeActualBlockLoading(false)
    }

    companion object {
        const val EXTRA_SEARCH = "search_mode"
        fun newInstance(
            accountId: Long,
            sectionId: String,
            isHideToolbar: Boolean,
            supportSearch: Boolean
        ): CatalogV2SectionFragment {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putString(Extra.SECTION_ID, sectionId)
            args.putBoolean(Extra.IN_TABS_CONTAINER, isHideToolbar)
            args.putBoolean(EXTRA_SEARCH, supportSearch)
            val fragment = CatalogV2SectionFragment()
            fragment.arguments = args
            return fragment
        }

        fun buildArgs(accountId: Long, sectionId: String): Bundle {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putString(Extra.SECTION_ID, sectionId)
            args.putBoolean(Extra.IN_TABS_CONTAINER, false)
            args.putBoolean(EXTRA_SEARCH, false)
            return args
        }

        fun newInstance(args: Bundle?): CatalogV2SectionFragment {
            val fragment = CatalogV2SectionFragment()
            fragment.arguments = args
            return fragment
        }
    }
}