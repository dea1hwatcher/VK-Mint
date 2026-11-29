package com.vkmint.android.fragment.videos.localvideos

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.fragment.base.BaseMvpFragment
import com.vkmint.android.fragment.photos.localphotos.LocalPhotosAdapter
import com.vkmint.android.listener.PicassoPauseOnScrollListener
import com.vkmint.android.model.InternalVideoSize
import com.vkmint.android.model.LocalVideo
import com.vkmint.android.model.Video
import com.vkmint.android.place.PlaceFactory.getVkInternalPlayerPlace
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.Utils
import com.vkmint.android.util.ViewUtils.setupSwipeRefreshLayoutWithCurrentTheme
import com.vkmint.common.view.MySearchView

class LocalVideosFragment : BaseMvpFragment<LocalVideosPresenter, ILocalVideosView>(),
    ILocalVideosView, LocalVideosAdapter.ClickListener, SwipeRefreshLayout.OnRefreshListener {
    private var mRecyclerView: RecyclerView? = null
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private var mAdapter: LocalVideosAdapter? = null
    private var mEmptyTextView: TextView? = null
    private var fabAttach: FloatingActionButton? = null
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_video_gallery, container, false)
        view.findViewById<View>(R.id.toolbar).visibility = View.GONE
        val mySearchView: MySearchView = view.findViewById(R.id.searchview)
        mySearchView.setRightButtonVisibility(false)
        mySearchView.setLeftIcon(com.vkmint.common.R.drawable.magnify)
        mySearchView.setOnQueryTextListener(object : MySearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                presenter?.fireSearchRequestChanged(
                    query,
                    false
                )
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                presenter?.fireSearchRequestChanged(
                    newText,
                    false
                )
                return false
            }
        })
        mSwipeRefreshLayout = view.findViewById(R.id.refresh)
        mSwipeRefreshLayout?.setOnRefreshListener(this)
        setupSwipeRefreshLayoutWithCurrentTheme(requireActivity(), mSwipeRefreshLayout)
        val columnCount = resources.getInteger(R.integer.local_gallery_column_count)
        val manager =
            if (Settings.get().main().single_line_videos) Utils.getSingleElementsLayoutManager(
                requireActivity()
            ) else GridLayoutManager(requireActivity(), columnCount)
        mRecyclerView = view.findViewById(R.id.list)
        mRecyclerView?.layoutManager = manager
        PicassoPauseOnScrollListener.addListener(mRecyclerView, LocalPhotosAdapter.TAG)
        mEmptyTextView = view.findViewById(R.id.empty)
        fabAttach = view.findViewById(R.id.fr_video_gallery_attach)
        fabAttach?.setOnClickListener {
            presenter?.fireFabClick()
        }
        return view
    }

    override fun onVideoClick(holder: LocalVideosAdapter.ViewHolder, video: LocalVideo) {
        presenter?.fireVideoClick(
            video
        )
    }

    override fun onVideoLongClick(holder: LocalVideosAdapter.ViewHolder, video: LocalVideo) {
        val target = Video().setOwnerId(Settings.get().accounts().current).setId(
            video.id.toInt()
        ).setMp4link1080(video.data?.toString()).setTitle(video.title)
        getVkInternalPlayerPlace(target, InternalVideoSize.SIZE_1080, true).tryOpenWith(
            requireActivity()
        )
    }

    override fun onRefresh() {
        presenter?.fireRefresh()
    }

    override fun displayData(data: List<LocalVideo>) {
        mAdapter = LocalVideosAdapter(data)
        mAdapter?.setClickListener(this)
        mRecyclerView?.adapter = mAdapter
    }

    override fun setEmptyTextVisible(visible: Boolean) {
        mEmptyTextView?.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayProgress(loading: Boolean) {
        mSwipeRefreshLayout?.post { mSwipeRefreshLayout?.isRefreshing = loading }
    }

    override fun returnResultToParent(videos: ArrayList<LocalVideo>) {
        val intent = Intent()
        intent.putExtra(Extra.VIDEO, videos[0])
        requireActivity().setResult(Activity.RESULT_OK, intent)
        requireActivity().finish()
    }

    override fun updateSelectionAndIndexes() {
        mAdapter?.updateHoldersSelectionAndIndexes()
    }

    override fun setFabVisible(visible: Boolean, anim: Boolean) {
        if (visible && fabAttach?.isShown == false) {
            fabAttach?.show()
        }
        if (!visible && fabAttach?.isShown == true) {
            fabAttach?.hide()
        }
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?) =
        LocalVideosPresenter(saveInstanceState)

    companion object {
        fun newInstance(): LocalVideosFragment {
            return LocalVideosFragment()
        }
    }
}