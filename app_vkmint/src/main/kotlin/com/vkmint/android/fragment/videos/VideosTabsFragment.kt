package com.vkmint.android.fragment.videos

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.MenuProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.ActivityFeatures
import com.vkmint.android.activity.ActivityUtils.supportToolbarFor
import com.vkmint.android.activity.MainActivity
import com.vkmint.android.db.OwnerHelper
import com.vkmint.android.fragment.base.BaseFragment
import com.vkmint.android.fragment.localserver.videoslocalserver.VideosLocalServerFragment
import com.vkmint.android.fragment.search.SearchContentType
import com.vkmint.android.fragment.search.criteria.VideoSearchCriteria
import com.vkmint.android.fragment.videos.videoalbums.VideoAlbumsFragment
import com.vkmint.android.listener.OnSectionResumeCallback
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceFactory.getSingleTabSearchPlace
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.Utils.createPageTransform
import com.vkmint.android.view.navigation.AbsNavigationView
import kotlin.math.max

class VideosTabsFragment : BaseFragment(), MenuProvider {
    private var accountId = 0L
    private var ownerId = 0L
    private var action: String? = null
    private var canCommunityUpload = false
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        accountId = requireArguments().getLong(Extra.ACCOUNT_ID)
        ownerId = requireArguments().getLong(Extra.OWNER_ID)
        action = requireArguments().getString(Extra.ACTION)
        canCommunityUpload = requireArguments().getBoolean(Extra.CAN_COMMUNITY_UPLOAD)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val root = inflater.inflate(R.layout.fragment_videos_tabs, container, false) as ViewGroup
        (requireActivity() as AppCompatActivity).setSupportActionBar(root.findViewById(R.id.toolbar))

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
                root.findViewById<View>(R.id.toolbar)
                    ?.setPadding(0, insets.top, 0, 0)
                root.setPadding(insets.left, 0, insets.right, imeFixedBottom)
                WindowInsetsCompat.CONSUMED
            }
        }
        return root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        requireActivity().addMenuProvider(this, viewLifecycleOwner)
        val viewPager: ViewPager2 = view.findViewById(R.id.fragment_videos_pager)
        viewPager.setPageTransformer(
            createPageTransform(
                Settings.get().main().viewpager_page_transform
            )
        )
        val adapter = Adapter(this)
        viewPager.adapter = adapter
        adapter.addFragment(VIDEOS)
        adapter.addFragment(ALBUMS)
        if (accountId == ownerId && Settings.get()
                .main().localServer.enabled && !IVideosListView.ACTION_SELECT.equals(
                action,
                ignoreCase = true
            )
        ) {
            adapter.addFragment(LOCAL_SERVER)
        }
        TabLayoutMediator(
            view.findViewById(R.id.fragment_videos_tabs),
            viewPager
        ) { tab, position ->
            when (adapter.pFragments[position]) {
                LOCAL_SERVER -> tab.setText(R.string.on_server)
                VIDEOS -> tab.setText(R.string.videos_my)
                ALBUMS -> tab.setText(R.string.videos_albums)
            }
        }.attach()
    }

    private val isMy: Boolean
        get() = accountId == ownerId

    override fun onResume() {
        super.onResume()
        Settings.get().ui().notifyPlaceResumed(Place.VIDEOS)
        val actionBar = supportToolbarFor(this)
        if (actionBar != null) {
            actionBar.setTitle(R.string.videos)
            actionBar.subtitle =
                if (isMy) null else OwnerHelper.loadOwnerFullName(
                    requireActivity(),
                    accountId,
                    ownerId
                )
        }
        if (requireActivity() is OnSectionResumeCallback) {
            if (isMy) {
                (requireActivity() as OnSectionResumeCallback).onSectionResume(AbsNavigationView.SECTION_ITEM_VIDEOS)
            } else {
                (requireActivity() as OnSectionResumeCallback).onClearSelection()
            }
        }
        ActivityFeatures.Builder()
            .begin()
            .setHideNavigationMenu(false)
            .build()
            .apply(requireActivity())
    }

    override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
        if (menuItem.itemId == R.id.action_search) {
            val criteria = VideoSearchCriteria("", true, action)
            getSingleTabSearchPlace(accountId, SearchContentType.VIDEOS, criteria).tryOpenWith(
                requireActivity()
            )
            return true
        }
        return false
    }

    internal fun createVideosFragment(optionMenu: Int): Fragment {
        when (optionMenu) {
            LOCAL_SERVER -> return VideosLocalServerFragment.newInstance(
                accountId
            )

            VIDEOS -> {
                val fragment = VideosFragment.newInstance(
                    accountId,
                    ownerId,
                    0,
                    action,
                    null,
                    canCommunityUpload
                )
                fragment.requireArguments().putBoolean(Extra.IN_TABS_CONTAINER, true)
                return fragment
            }

            ALBUMS -> return VideoAlbumsFragment.newInstance(
                accountId,
                ownerId,
                action,
                canCommunityUpload
            )
        }
        throw UnsupportedOperationException()
    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menuInflater.inflate(R.menu.menu_video_main, menu)
    }

    internal inner class Adapter(fm: Fragment) : FragmentStateAdapter(fm) {
        val pFragments: MutableList<Int> = ArrayList()
        fun addFragment(fragment: Int) {
            pFragments.add(fragment)
        }

        override fun createFragment(position: Int): Fragment {
            return createVideosFragment(pFragments[position])
        }

        override fun getItemCount(): Int {
            return pFragments.size
        }
    }

    companion object {
        const val LOCAL_SERVER = -1
        const val VIDEOS = 0
        const val ALBUMS = 1
        fun buildArgs(
            accountId: Long,
            ownerId: Long,
            action: String?,
            canCommunityUpload: Boolean
        ): Bundle {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putLong(Extra.OWNER_ID, ownerId)
            args.putString(Extra.ACTION, action)
            args.putBoolean(Extra.CAN_COMMUNITY_UPLOAD, canCommunityUpload)
            return args
        }

        fun newInstance(accountId: Long, ownerId: Long, action: String?): VideosTabsFragment {
            return newInstance(buildArgs(accountId, ownerId, action, false))
        }

        fun newInstance(args: Bundle?): VideosTabsFragment {
            val fragment = VideosTabsFragment()
            fragment.arguments = args
            return fragment
        }
    }
}