package com.vkmint.android.fragment.communities.communitycontrol

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.tabs.TabLayoutMediator
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.ActivityFeatures
import com.vkmint.android.activity.ActivityUtils.setToolbarSubtitle
import com.vkmint.android.activity.ActivityUtils.setToolbarTitle
import com.vkmint.android.fragment.communities.communitycontrol.communityblacklist.CommunityBlacklistFragment.Companion.newInstance
import com.vkmint.android.fragment.communities.communitycontrol.communitylinks.CommunityLinksFragment
import com.vkmint.android.fragment.communities.communitycontrol.communitymanagers.CommunityManagersFragment.Companion.newInstance
import com.vkmint.android.fragment.communities.communitycontrol.communityoptions.CommunityOptionsFragment
import com.vkmint.android.getParcelableCompat
import com.vkmint.android.listener.OnSectionResumeCallback
import com.vkmint.android.model.Community
import com.vkmint.android.model.GroupSettings
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.Utils.createPageTransform
import kotlin.math.max

class CommunityControlFragment : Fragment() {
    private lateinit var mCommunity: Community

    private var mSettings: GroupSettings? = null
    private var mAccountId = 0L
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mSettings = requireArguments().getParcelableCompat(Extra.SETTINGS)
        mAccountId = requireArguments().getLong(Extra.ACCOUNT_ID)
        mCommunity = (requireArguments().getParcelableCompat(Extra.OWNER) ?: return)
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val root = inflater.inflate(R.layout.fragment_community_control, container, false)
        (requireActivity() as AppCompatActivity).setSupportActionBar(root.findViewById(R.id.toolbar))

        ViewCompat.setOnApplyWindowInsetsListener(root) { _, windowInsets ->
            val insets =
                windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            root.findViewById<View>(R.id.toolbar)?.setPadding(0, insets.top, 0, 0)
            if (!Settings.get().main().is_side_navigation) {
                val imeFixedBottom =
                    if (windowInsets.isVisible(WindowInsetsCompat.Type.ime())) max(
                        windowInsets.getInsets(
                            WindowInsetsCompat.Type.ime()
                        ).bottom, insets.bottom
                    ) else insets.bottom
                root.setPadding(0, 0, 0, imeFixedBottom)
            }
            WindowInsetsCompat.CONSUMED
        }

        val pager: ViewPager2 = root.findViewById(R.id.view_pager)
        pager.setPageTransformer(
            createPageTransform(
                Settings.get().main().viewpager_page_transform
            )
        )
        val tabs: MutableList<ITab> = ArrayList()
        if (mCommunity.adminLevel > 0) tabs.add(
            Tab(
                getString(R.string.community_blacklist_tab_title),
                object : IFragmentCreator {
                    override fun create(): Fragment {
                        return newInstance(mAccountId, mCommunity.id)
                    }
                })
        )
        tabs.add(
            Tab(
                getString(R.string.community_links_tab_title),
                object : IFragmentCreator {
                    override fun create(): Fragment {
                        return CommunityLinksFragment.newInstance(
                            mAccountId,
                            mCommunity.id
                        )
                    }
                })
        )
        tabs.add(
            Tab(
                if (mCommunity.adminLevel == 0) getString(R.string.community_managers_contacts) else getString(
                    R.string.community_managers_tab_title
                ), object : IFragmentCreator {
                    override fun create(): Fragment {
                        return newInstance(mAccountId, mCommunity)
                    }
                })
        )
        if (mSettings != null) {
            tabs.add(
                Tab(
                    getString(R.string.settings),
                    object : IFragmentCreator {
                        override fun create(): Fragment {
                            return CommunityOptionsFragment.newInstance(
                                mAccountId,
                                mCommunity,
                                mSettings!!
                            )
                        }
                    })
            )
        }
        val tab_set = Adapter(tabs, this)
        pager.adapter = tab_set
        TabLayoutMediator(
            root.findViewById(R.id.tablayout),
            pager
        ) { tab, position ->
            tab.text = tab_set.tabs[position].tabTitle
        }.attach()
        return root
    }

    override fun onResume() {
        super.onResume()
        setToolbarTitle(this, R.string.community_control)
        setToolbarSubtitle(this, mCommunity.fullName)
        if (requireActivity() is OnSectionResumeCallback) {
            (requireActivity() as OnSectionResumeCallback).onClearSelection()
        }
        ActivityFeatures.Builder()
            .begin()
            .setHideNavigationMenu(true)
            .build()
            .apply(requireActivity())
    }

    private interface ITab {
        val tabTitle: String?
        val fragmentCreator: IFragmentCreator
    }

    private interface IFragmentCreator {
        fun create(): Fragment
    }

    private class Tab(val title: String, override val fragmentCreator: IFragmentCreator) : ITab {
        override val tabTitle: String
            get() = title
    }

    private class Adapter(val tabs: List<ITab>, fragmentActivity: Fragment) :
        FragmentStateAdapter(fragmentActivity) {
        override fun createFragment(position: Int): Fragment {
            return tabs[position].fragmentCreator.create()
        }

        override fun getItemCount(): Int {
            return tabs.size
        }
    }

    companion object {
        fun newInstance(
            accountId: Long,
            community: Community?,
            settings: GroupSettings?
        ): CommunityControlFragment {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putParcelable(Extra.SETTINGS, settings)
            args.putParcelable(Extra.OWNER, community)
            val fragment = CommunityControlFragment()
            fragment.arguments = args
            return fragment
        }
    }
}