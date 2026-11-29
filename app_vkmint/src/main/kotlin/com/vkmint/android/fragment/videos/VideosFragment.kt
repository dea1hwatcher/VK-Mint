package com.vkmint.android.fragment.videos

import android.Manifest
import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.coordinatorlayout.widget.CoordinatorLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.ActivityFeatures
import com.vkmint.android.activity.DualTabPhotoActivity.Companion.createIntent
import com.vkmint.android.activity.MainActivity
import com.vkmint.android.activity.SendAttachmentsActivity.Companion.startForSendAttachments
import com.vkmint.android.dialog.PostShareDialog.Methods
import com.vkmint.android.fragment.base.BaseMvpFragment
import com.vkmint.android.fragment.base.MenuAdapter
import com.vkmint.android.fragment.docs.DocsUploadAdapter
import com.vkmint.common.getParcelableExtraCompat
import com.vkmint.android.listener.EndlessRecyclerOnScrollListener
import com.vkmint.android.listener.OnSectionResumeCallback
import com.vkmint.android.listener.PicassoPauseOnScrollListener
import com.vkmint.common.modalbottomsheetdialogfragment.ModalBottomSheetDialogFragment
import com.vkmint.common.modalbottomsheetdialogfragment.OptionRequest
import com.vkmint.android.model.EditingPostType
import com.vkmint.android.model.LocalVideo
import com.vkmint.android.model.Text
import com.vkmint.android.model.Video
import com.vkmint.android.model.menu.Item
import com.vkmint.android.model.selection.FileManagerSelectableSource
import com.vkmint.android.model.selection.LocalVideosSelectableSource
import com.vkmint.android.model.selection.Sources
import com.vkmint.common.nonNullNoEmpty
import com.vkmint.android.place.PlaceFactory.getAlbumsByVideoPlace
import com.vkmint.android.place.PlaceFactory.getOwnerWallPlace
import com.vkmint.android.place.PlaceFactory.getVideoPreviewPlace
import com.vkmint.android.place.PlaceUtil.goToPostCreation
import com.vkmint.android.settings.Settings
import com.vkmint.android.upload.Upload
import com.vkmint.android.util.AppPerms.requestPermissionsAbs
import com.vkmint.android.util.Utils
import com.vkmint.android.util.Utils.shareLink
import com.vkmint.android.util.Utils.singletonArrayList
import com.vkmint.android.util.ViewUtils.setupSwipeRefreshLayoutWithCurrentTheme
import com.vkmint.common.view.MySearchView
import kotlin.math.max

class VideosFragment : BaseMvpFragment<VideosListPresenter, IVideosListView>(), IVideosListView,
    DocsUploadAdapter.ActionListener, VideosAdapter.VideoOnClickListener {
    private val requestFile = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val file = result.data?.getStringExtra(Extra.PATH)
            val vid: LocalVideo? = result.data?.getParcelableExtraCompat(Extra.VIDEO)
            if (file.nonNullNoEmpty()) {
                lazyPresenter {
                    fireFileForUploadSelected(file)
                }
            } else if (vid != null) {
                lazyPresenter {
                    fireFileForUploadSelected(vid.data?.toString())
                }
            }
        }
    }
    private val requestReadPermission =
        requestPermissionsAbs(
            arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE)
        ) { lazyPresenter { fireReadPermissionResolved() } }

    /**
     * True - если фрагмент находится внутри TabLayout
     */
    private var inTabsContainer = false
    private var canCommunityUpload = false
    private var mAdapter: VideosAdapter? = null
    private var mSwipeRefreshLayout: SwipeRefreshLayout? = null
    private var mUploadAdapter: DocsUploadAdapter? = null
    private var mUploadRoot: View? = null
    private var mEmpty: TextView? = null
    override fun getPresenterFactory(saveInstanceState: Bundle?): VideosListPresenter {
        val accountId = requireArguments().getLong(Extra.ACCOUNT_ID)
        val albumId = requireArguments().getInt(Extra.ALBUM_ID)
        val ownerId = requireArguments().getLong(Extra.OWNER_ID)
        val optAlbumTitle = requireArguments().getString(EXTRA_ALBUM_TITLE)
        val action = requireArguments().getString(Extra.ACTION)
        return VideosListPresenter(
            accountId,
            ownerId,
            albumId,
            action,
            optAlbumTitle,
            requireActivity(),
            saveInstanceState
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        inTabsContainer = requireArguments().getBoolean(Extra.IN_TABS_CONTAINER)
        canCommunityUpload = requireArguments().getBoolean(Extra.CAN_COMMUNITY_UPLOAD)
    }

    override fun setToolbarTitle(title: String?) {
        if (!inTabsContainer) {
            super.setToolbarTitle(title)
        }
    }

    override fun setToolbarSubtitle(subtitle: String?) {
        if (!inTabsContainer) {
            super.setToolbarSubtitle(subtitle)
        }
    }

    override fun onResume() {
        super.onResume()
        setToolbarTitle(getString(R.string.videos))
        if (!inTabsContainer) {
            if (requireActivity() is OnSectionResumeCallback) {
                (requireActivity() as OnSectionResumeCallback).onClearSelection()
            }
            ActivityFeatures.Builder()
                .begin()
                .setHideNavigationMenu(false)
                .build()
                .apply(requireActivity())
        }
    }

    override fun requestReadExternalStoragePermission() {
        requestReadPermission.launch()
    }

    override fun startSelectUploadFileActivity(accountId: Long) {
        val sources = Sources()
            .with(LocalVideosSelectableSource())
            .with(FileManagerSelectableSource())
        val intent = createIntent(requireActivity(), 1, sources)
        requestFile.launch(intent)
    }

    override fun setUploadDataVisible(visible: Boolean) {
        mUploadRoot?.visibility = if (visible) View.VISIBLE else View.GONE
    }

    override fun displayUploads(data: List<Upload>) {
        mUploadAdapter?.setData(data)
    }

    override fun notifyUploadDataChanged() {
        mUploadAdapter?.notifyDataSetChanged()
    }

    override fun notifyUploadItemsAdded(position: Int, count: Int) {
        mUploadAdapter?.notifyItemRangeInserted(position, count)
    }

    override fun notifyUploadItemChanged(position: Int) {
        mUploadAdapter?.notifyItemChanged(position)
    }

    override fun notifyUploadItemRemoved(position: Int) {
        mUploadAdapter?.notifyItemRemoved(position)
    }

    override fun notifyUploadProgressChanged(position: Int, progress: Int, smoothly: Boolean) {
        mUploadAdapter?.changeUploadProgress(position, progress, smoothly)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_videos, container, false)
        val recyclerView: RecyclerView = root.findViewById(R.id.recycler_view)
        val toolbar: Toolbar = root.findViewById(R.id.toolbar)
        mUploadRoot = root.findViewById(R.id.uploads_root)
        val mAdd: FloatingActionButton = root.findViewById(R.id.add_button)
        if (!inTabsContainer) {
            toolbar.visibility = View.VISIBLE
            (requireActivity() as AppCompatActivity).setSupportActionBar(toolbar)

            if (requireActivity() is MainActivity) {
                ViewCompat.setOnApplyWindowInsetsListener(root) { _, windowInsets ->
                    val insets =
                        windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
                    root.findViewById<View>(R.id.toolbar)?.setPadding(0, insets.top, 0, 0)
                    WindowInsetsCompat.CONSUMED
                }
            } else {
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
                    recyclerView.setPadding(insets.left, 0, insets.right, imeFixedBottom)
                    mUploadRoot?.setPadding(insets.left, 0, insets.right, imeFixedBottom)
                    (mAdd.layoutParams as? CoordinatorLayout.LayoutParams)?.bottomMargin =
                        imeFixedBottom + Utils.dp(16f)
                    (mAdd.layoutParams as? CoordinatorLayout.LayoutParams)?.rightMargin =
                        insets.right + Utils.dp(16f)
                    WindowInsetsCompat.CONSUMED
                }
            }
        } else {
            toolbar.visibility = View.GONE
        }
        val mySearchView: MySearchView = root.findViewById(R.id.searchview)
        mySearchView.setRightButtonVisibility(false)
        mySearchView.setLeftIcon(com.vkmint.common.R.drawable.magnify)
        mySearchView.setOnQueryTextListener(object : MySearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                presenter?.fireSearchRequestChanged(
                    query
                )
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                presenter?.fireSearchRequestChanged(
                    newText
                )
                return false
            }
        })
        if (requireArguments().getLong(Extra.ACCOUNT_ID) == requireArguments().getLong(Extra.OWNER_ID) || canCommunityUpload) {
            mAdd.visibility = View.VISIBLE
            mAdd.setOnClickListener {
                presenter?.doUpload()
            }
        } else {
            mAdd.visibility = View.GONE
        }
        mSwipeRefreshLayout = root.findViewById(R.id.refresh)
        mSwipeRefreshLayout?.setOnRefreshListener {
            presenter?.fireRefresh()
        }
        setupSwipeRefreshLayoutWithCurrentTheme(requireActivity(), mSwipeRefreshLayout)
        mEmpty = root.findViewById(R.id.empty)
        val uploadRecyclerView: RecyclerView = root.findViewById(R.id.uploads_recycler_view)
        uploadRecyclerView.layoutManager =
            LinearLayoutManager(requireActivity(), LinearLayoutManager.HORIZONTAL, false)
        val columns = resources.getInteger(R.integer.videos_column_count)
        val manager =
            if (Settings.get().main().single_line_videos) Utils.getSingleElementsLayoutManager(
                requireActivity()
            ) else StaggeredGridLayoutManager(columns, StaggeredGridLayoutManager.VERTICAL)
        recyclerView.layoutManager = manager
        PicassoPauseOnScrollListener.addListener(recyclerView)
        recyclerView.addOnScrollListener(object : EndlessRecyclerOnScrollListener() {
            override fun onScrollToLastElement() {
                presenter?.fireScrollToEnd()
            }
        })
        mAdapter = VideosAdapter(emptyList())
        mAdapter?.setVideoOnClickListener(this)
        mUploadAdapter = DocsUploadAdapter(emptyList(), this)
        uploadRecyclerView.adapter = mUploadAdapter
        recyclerView.adapter = mAdapter
        resolveEmptyTextVisibility()
        return root
    }

    override fun onVideoClick(position: Int, video: Video) {
        presenter?.fireVideoClick(
            video
        )
    }

    override fun onVideoLongClick(position: Int, video: Video): Boolean {
        presenter?.fireOnVideoLongClick(
            position,
            video
        )
        return true
    }

    override fun displayData(data: List<Video>) {
        if (mAdapter != null) {
            mAdapter?.setData(data)
            resolveEmptyTextVisibility()
        }
    }

    override fun notifyDataAdded(position: Int, count: Int) {
        if (mAdapter != null) {
            mAdapter?.notifyItemRangeInserted(position, count)
            resolveEmptyTextVisibility()
        }
    }

    override fun displayLoading(loading: Boolean) {
        if (mSwipeRefreshLayout != null) {
            mSwipeRefreshLayout?.isRefreshing = loading
        }
    }

    private fun resolveEmptyTextVisibility() {
        if (mEmpty != null && mAdapter != null) {
            mEmpty?.visibility =
                if (mAdapter?.itemCount == 0) View.VISIBLE else View.GONE
        }
    }

    override fun notifyDataSetChanged() {
        if (mAdapter != null) {
            mAdapter?.notifyDataSetChanged()
            resolveEmptyTextVisibility()
        }
    }

    override fun notifyItemRemoved(position: Int) {
        mAdapter?.notifyItemRemoved(position)
    }

    override fun notifyItemChanged(position: Int) {
        mAdapter?.notifyItemChanged(position)
    }

    override fun returnSelectionToParent(video: Video) {
        val intent = Intent()
        intent.putParcelableArrayListExtra(Extra.ATTACHMENTS, singletonArrayList(video))
        requireActivity().setResult(Activity.RESULT_OK, intent)
        requireActivity().finish()
    }

    override fun showVideoPreview(accountId: Long, video: Video) {
        getVideoPreviewPlace(accountId, video).tryOpenWith(requireActivity())
    }

    override fun goPlayVideo(accountId: Long, video: Video) {
        Utils.doAutoPlayVideo(requireActivity(), customToast, video)
    }

    override fun onRemoveClick(upload: Upload) {
        presenter?.fireRemoveClick(
            upload
        )
    }

    override fun onUploaded(upload: Video) {
        val intent = Intent()
        intent.putParcelableArrayListExtra(Extra.ATTACHMENTS, singletonArrayList(upload))
        requireActivity().setResult(Activity.RESULT_OK, intent)
        requireActivity().finish()
    }

    override fun doVideoLongClick(
        accountId: Long,
        ownerId: Long,
        isMy: Boolean,
        position: Int,
        video: Video
    ) {
        val menus = ModalBottomSheetDialogFragment.Builder()
        menus.add(
            OptionRequest(
                -1,
                if (Settings.get()
                        .main().isDo_auto_play_video
                ) getString(R.string.open) else getString(R.string.play),
                if (Settings.get()
                        .main().isDo_auto_play_video
                ) com.vkmint.common.R.drawable.arrow_right_bold else com.vkmint.common.R.drawable.play,
                false
            )
        )
        if (!isMy) {
            if (video.isCanAdd) {
                menus.add(
                    OptionRequest(
                        0,
                        getString(R.string.add_to_my_videos),
                        com.vkmint.common.R.drawable.plus,
                        false
                    )
                )
            }
        } else {
            menus.add(
                OptionRequest(
                    1,
                    getString(R.string.delete),
                    com.vkmint.common.R.drawable.ic_outline_delete,
                    true
                )
            )
        }
        if (video.isCanEdit) {
            menus.add(
                OptionRequest(
                    2,
                    getString(R.string.edit),
                    R.drawable.pencil,
                    true
                )
            )
        }
        menus.add(
            OptionRequest(
                3,
                getString(R.string.copy_url),
                com.vkmint.common.R.drawable.content_copy,
                false
            )
        )
        menus.add(
            OptionRequest(
                4,
                getString(R.string.share),
                com.vkmint.common.R.drawable.share,
                true
            )
        )
        menus.add(
            OptionRequest(
                5,
                getString(R.string.author),
                R.drawable.person,
                true
            )
        )
        menus.add(
            OptionRequest(
                6,
                getString(R.string.videos_albums),
                R.drawable.album_photo,
                true
            )
        )
        menus.header(video.title, com.vkmint.common.R.drawable.video, video.image)
        menus.columns(2)
        menus.show(
            childFragmentManager,
            "video_options"
        ) { _, option ->
            when (option.id) {
                -1 -> {
                    if (Settings.get().main().isDo_auto_play_video) {
                        showVideoPreview(accountId, video)
                    } else {
                        presenter?.fireVideoPlay(video)
                    }
                }

                3 -> {
                    val clipboard =
                        requireActivity().getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager?
                    val clip = ClipData.newPlainText(
                        getString(R.string.link),
                        "https://${
                            Settings.get().main().domain
                        }/video" + video.ownerId + "_" + video.id
                    )
                    clipboard?.setPrimaryClip(clip)
                    customToast?.showToast(R.string.copied_url)
                }

                5 -> {
                    getOwnerWallPlace(accountId, video.ownerId, null).tryOpenWith(requireActivity())
                }

                6 -> {
                    getAlbumsByVideoPlace(accountId, ownerId, video.ownerId, video.id).tryOpenWith(
                        requireActivity()
                    )
                }

                1 -> {
                    MaterialAlertDialogBuilder(requireActivity())
                        .setTitle(R.string.remove_confirm)
                        .setMessage(R.string.video_remove_confirm_message)
                        .setPositiveButton(R.string.button_yes) { _, _ ->
                            presenter?.fireVideoOption(
                                1,
                                video,
                                position,
                                requireActivity()
                            )
                        }
                        .setNegativeButton(R.string.cancel, null)
                        .show()
                }

                else -> {
                    presenter?.fireVideoOption(
                        option.id,
                        video,
                        position,
                        requireActivity()
                    )
                }
            }
        }
    }

    override fun displayShareDialog(accountId: Long, video: Video, canPostToMyWall: Boolean) {
        val items: MutableList<Item> = ArrayList()
        if (!video.private) {
            items.add(Item(Methods.SHARE_LINK, Text(R.string.share_link)).setIcon(com.vkmint.common.R.drawable.web))
        }

        items.add(
            Item(
                Methods.SEND_MESSAGE,
                Text(R.string.repost_send_message)
            ).setIcon(com.vkmint.common.R.drawable.share)
        )

        if (canPostToMyWall) {
            items.add(
                Item(
                    Methods.REPOST_YOURSELF,
                    Text(R.string.repost_to_wall)
                ).setIcon(R.drawable.ic_outline_share)
            )
        }
        val mAdapter = MenuAdapter(requireActivity(), items, true)
        MaterialAlertDialogBuilder(requireActivity())
            .setTitle(R.string.repost_video_title)
            .setAdapter(mAdapter) { _, which ->
                when (items[which].key) {
                    Methods.SHARE_LINK -> shareLink(
                        requireActivity(),
                        "https://${
                            Settings.get().main().domain
                        }/video" + video.ownerId + "_" + video.id,
                        video.title
                    )

                    Methods.SEND_MESSAGE -> startForSendAttachments(
                        requireActivity(),
                        accountId,
                        video
                    )

                    Methods.REPOST_YOURSELF -> goToPostCreation(
                        requireActivity(),
                        accountId,
                        accountId,
                        EditingPostType.TEMP,
                        listOf(video)
                    )
                }
            }
            .setNegativeButton(R.string.button_cancel, null).show()
    }

    override fun showSuccessToast() {
        customToast?.setDuration(Toast.LENGTH_SHORT)
            ?.showToastSuccessBottom(R.string.success)
    }

    companion object {
        const val EXTRA_ALBUM_TITLE = "album_title"
        fun buildArgs(
            accountId: Long,
            ownerId: Long,
            albumId: Int,
            action: String?,
            albumTitle: String?,
            canCommunityUpload: Boolean
        ): Bundle {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putInt(Extra.ALBUM_ID, albumId)
            args.putLong(Extra.OWNER_ID, ownerId)
            if (albumTitle != null) {
                args.putString(EXTRA_ALBUM_TITLE, albumTitle)
            }
            args.putString(Extra.ACTION, action)
            args.putBoolean(Extra.CAN_COMMUNITY_UPLOAD, canCommunityUpload)
            return args
        }

        fun newInstance(
            accountId: Long,
            ownerId: Long,
            albumId: Int,
            action: String?,
            albumTitle: String?,
            canCommunityUpload: Boolean
        ): VideosFragment {
            return newInstance(
                buildArgs(
                    accountId,
                    ownerId,
                    albumId,
                    action,
                    albumTitle,
                    canCommunityUpload
                )
            )
        }

        fun newInstance(args: Bundle?): VideosFragment {
            val fragment = VideosFragment()
            fragment.arguments = args
            return fragment
        }
    }
}