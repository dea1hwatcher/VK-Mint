package com.vkmint.android.fragment.photos.localphotos

import android.Manifest
import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.fragment.base.BaseMvpFragment
import com.vkmint.android.getParcelableCompat
import com.vkmint.android.listener.PicassoPauseOnScrollListener
import com.vkmint.android.model.LocalImageAlbum
import com.vkmint.android.model.LocalPhoto
import com.vkmint.android.place.PlaceFactory.getSingleURLPhotoPlace
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.AppPerms.requestPermissionsAbs
import com.vkmint.android.util.Utils
import com.vkmint.android.util.ViewUtils.setupSwipeRefreshLayoutWithCurrentTheme
import kotlin.math.max

class LocalPhotosFragment : BaseMvpFragment<LocalPhotosPresenter, ILocalPhotosView>(),
    ILocalPhotosView, LocalPhotosAdapter.ClickListener, SwipeRefreshLayout.OnRefreshListener {
    private val requestReadPermission =
        requestPermissionsAbs(
            arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
        ) {
            lazyPresenter {
                fireReadExternalStoregePermissionResolved()
            }
        }
    private var mRecyclerView: RecyclerView? = null
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private var mAdapter: LocalPhotosAdapter? = null
    private var mEmptyTextView: TextView? = null
    private var fabAttach: FloatingActionButton? = null
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_photo_gallery, container, false)
        val toolbar: Toolbar = root.findViewById(R.id.toolbar)
        fabAttach = root.findViewById(R.id.fr_photo_gallery_attach)
        fabAttach?.setOnClickListener {
            presenter?.fireFabClick()
        }
        if (!hasHideToolbarExtra()) {
            (requireActivity() as AppCompatActivity).setSupportActionBar(toolbar)

            ViewCompat.setOnApplyWindowInsetsListener(root) { _, windowInsets ->
                val insets =
                    windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
                val imeFixedBottom =
                    if (windowInsets.isVisible(WindowInsetsCompat.Type.ime())) max(
                        windowInsets.getInsets(
                            WindowInsetsCompat.Type.ime()
                        ).bottom, insets.bottom
                    ) else insets.bottom
                root.findViewById<View>(R.id.actionbar)
                    ?.setPadding(insets.left, 0, insets.right, 0)
                root.findViewById<View>(R.id.toolbar)
                    ?.setPadding(0, insets.top, 0, 0)
                mRecyclerView?.setPadding(insets.left, 0, insets.right, imeFixedBottom)
                (fabAttach?.layoutParams as? CoordinatorLayout.LayoutParams)?.bottomMargin =
                    imeFixedBottom + Utils.dp(16f)
                (fabAttach?.layoutParams as? CoordinatorLayout.LayoutParams)?.rightMargin =
                    insets.right + Utils.dp(16f)
                WindowInsetsCompat.CONSUMED
            }
        } else {
            toolbar.visibility = View.GONE
        }
        mSwipeRefreshLayout = root.findViewById(R.id.refresh)
        mSwipeRefreshLayout?.setOnRefreshListener(this)
        setupSwipeRefreshLayoutWithCurrentTheme(requireActivity(), mSwipeRefreshLayout)
        val columnCount = resources.getInteger(R.integer.local_gallery_column_count)
        val manager =
            if (Settings.get().main().single_line_photos) Utils.getSingleElementsLayoutManager(
                requireActivity()
            ) else GridLayoutManager(requireActivity(), columnCount)
        mRecyclerView = root.findViewById(R.id.list)
        mRecyclerView?.layoutManager = manager
        PicassoPauseOnScrollListener.addListener(mRecyclerView, LocalPhotosAdapter.TAG)
        mEmptyTextView = root.findViewById(R.id.empty)
        return root
    }

    override fun onPhotoClick(holder: LocalPhotosAdapter.ViewHolder, photo: LocalPhoto) {
        presenter?.firePhotoClick(
            photo
        )
    }

    override fun onLongPhotoClick(holder: LocalPhotosAdapter.ViewHolder, photo: LocalPhoto) {
        getSingleURLPhotoPlace(
            photo.fullImageUri?.toString(),
            "Preview",
            "Temp"
        ).tryOpenWith(
            requireActivity()
        )
    }

    override fun onRefresh() {
        presenter?.fireRefresh()
    }

    override fun displayData(data: List<LocalPhoto>) {
        mAdapter = LocalPhotosAdapter(data)
        mAdapter?.setClickListener(this)
        mRecyclerView?.adapter = mAdapter
    }

    override fun setEmptyTextVisible(visible: Boolean) {
        mEmptyTextView?.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayProgress(loading: Boolean) {
        mSwipeRefreshLayout?.post { mSwipeRefreshLayout?.isRefreshing = loading }
    }

    override fun returnResultToParent(photos: ArrayList<LocalPhoto>) {
        photos.sort()
        val intent = Intent()
        intent.putParcelableArrayListExtra(Extra.PHOTOS, photos)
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

    override fun requestReadExternalStoragePermission() {
        requestReadPermission.launch()
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?): LocalPhotosPresenter {
        val maxSelectionItemCount =
            requireArguments().getInt(EXTRA_MAX_SELECTION_COUNT, 10)
        val album: LocalImageAlbum? = requireArguments().getParcelableCompat(Extra.ALBUM)
        return LocalPhotosPresenter(album, maxSelectionItemCount, saveInstanceState)
    }

    companion object {
        const val EXTRA_MAX_SELECTION_COUNT = "max_selection_count"
        fun newInstance(
            maxSelectionItemCount: Int,
            album: LocalImageAlbum?,
            hide_toolbar: Boolean
        ): LocalPhotosFragment {
            val args = Bundle()
            args.putInt(EXTRA_MAX_SELECTION_COUNT, maxSelectionItemCount)
            args.putParcelable(Extra.ALBUM, album)
            if (hide_toolbar) args.putBoolean(EXTRA_HIDE_TOOLBAR, true)
            val fragment = LocalPhotosFragment()
            fragment.arguments = args
            return fragment
        }
    }
}