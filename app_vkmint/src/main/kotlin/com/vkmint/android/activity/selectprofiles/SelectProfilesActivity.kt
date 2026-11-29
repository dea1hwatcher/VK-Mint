package com.vkmint.android.activity.selectprofiles

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.annotation.LayoutRes
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.MainActivity
import com.vkmint.android.activity.ProfileSelectable
import com.vkmint.android.fragment.fave.FaveTabsFragment
import com.vkmint.android.fragment.friends.friendstabs.FriendsTabsFragment
import com.vkmint.android.getParcelableArrayListCompat
import com.vkmint.android.getParcelableExtraCompat
import com.vkmint.android.model.Owner
import com.vkmint.android.model.SelectProfileCriteria
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceFactory
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.Logger
import com.vkmint.android.util.MainActivityTransforms
import com.vkmint.android.util.Utils
import kotlin.math.max

class SelectProfilesActivity : MainActivity(), SelectedProfilesAdapter.ActionListener,
    ProfileSelectable {
    override var acceptableCriteria: SelectProfileCriteria? = null
    private var mSelectedOwners: ArrayList<Owner>? = null
    private var mRecyclerView: RecyclerView? = null
    private var mProfilesAdapter: SelectedProfilesAdapter? = null

    @get:MainActivityTransforms
    override val mainActivityTransform: Int
        get() = MainActivityTransforms.PROFILES

    @get:LayoutRes
    override val mainContentView: Int
        get() = if (Settings.get().main().is_side_navigation) {
            R.layout.activity_main_with_profiles_selection_side
        } else {
            R.layout.activity_main_with_profiles_selection
        }

    override fun createInsetListener() {
        val rootView = findViewById<View>(R.id.main_root)
        if (!Settings.get().main().is_side_navigation) {
            ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, windowInsets ->
                val insets =
                    windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
                val imeFixedBottom =
                    if (windowInsets.isVisible(WindowInsetsCompat.Type.ime())) max(
                        windowInsets.getInsets(
                            WindowInsetsCompat.Type.ime()
                        ).bottom, insets.bottom
                    ) else insets.bottom
                v.setPadding(
                    insets.left, insets.top,
                    insets.right,
                    imeFixedBottom
                )
                WindowInsetsCompat.CONSUMED
            }
        } else {
            ViewCompat.setOnApplyWindowInsetsListener(rootView) { v, windowInsets ->
                val insets =
                    windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
                val imeFixedBottom =
                    if (windowInsets.isVisible(WindowInsetsCompat.Type.ime())) max(
                        windowInsets.getInsets(
                            WindowInsetsCompat.Type.ime()
                        ).bottom, insets.bottom
                    ) else insets.bottom
                v.setPadding(
                    insets.left, insets.top,
                    insets.right,
                    imeFixedBottom
                )
                navigationView?.setPadding(
                    insets.left, insets.top,
                    insets.right,
                    imeFixedBottom
                )
                WindowInsetsCompat.CONSUMED
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        mLastBackPressedTime = Long.MAX_VALUE - DOUBLE_BACK_PRESSED_TIMEOUT
        acceptableCriteria = intent.getParcelableExtraCompat(Extra.CRITERIA)
        if (savedInstanceState != null) {
            mSelectedOwners = savedInstanceState.getParcelableArrayListCompat(SAVE_SELECTED_OWNERS)
        }
        if (mSelectedOwners == null) {
            mSelectedOwners = ArrayList()
        }
        val manager: RecyclerView.LayoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        mProfilesAdapter = SelectedProfilesAdapter(mSelectedOwners ?: return)
        mProfilesAdapter?.setActionListener(this)
        mRecyclerView = findViewById(R.id.recycleView)
        checkNotNull(mRecyclerView) { "Invalid view" }
        mRecyclerView?.layoutManager = manager
        mRecyclerView?.adapter = mProfilesAdapter
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putParcelableArrayList(SAVE_SELECTED_OWNERS, mSelectedOwners)
    }

    override fun onClick(adapterPosition: Int, owner: Owner) {
        mProfilesAdapter?.toDataPosition(adapterPosition)?.let { mSelectedOwners?.removeAt(it) }
        mProfilesAdapter?.notifyItemRemoved(adapterPosition)
        mProfilesAdapter?.notifyHeaderChange()
    }

    override fun onCheckClick() {
        val intent = Intent()
        intent.putParcelableArrayListExtra(Extra.OWNERS, mSelectedOwners)
        setResult(RESULT_OK, intent)
        finish()
    }

    override fun select(owner: Owner) {
        Logger.d(TAG, "Select, owner: $owner")
        val index = Utils.indexOfOwner(mSelectedOwners, owner)
        if (index != -1) {
            mSelectedOwners?.removeAt(index)
            mProfilesAdapter?.toAdapterPosition(index)
                ?.let { mProfilesAdapter?.notifyItemRemoved(it) }
        }
        mSelectedOwners?.add(0, owner)
        mProfilesAdapter?.toAdapterPosition(0)?.let { mProfilesAdapter?.notifyItemInserted(it) }
        mProfilesAdapter?.notifyHeaderChange()
        mRecyclerView?.smoothScrollToPosition(0)
    }

    companion object {
        private val TAG = SelectProfilesActivity::class.simpleName.orEmpty()
        private const val SAVE_SELECTED_OWNERS = "save_selected_owners"

        fun createIntent(
            context: Context,
            initialPlace: Place,
            criteria: SelectProfileCriteria
        ): Intent {
            return Intent(context, SelectProfilesActivity::class.java)
                .setAction(ACTION_OPEN_PLACE)
                .putExtra(Extra.PLACE, initialPlace)
                .putExtra(Extra.CRITERIA, criteria)
        }

        fun startFriendsSelection(context: Context): Intent {
            val aid = Settings.get()
                .accounts()
                .current
            val place = PlaceFactory.getFriendsFollowersPlace(
                aid,
                aid,
                FriendsTabsFragment.TAB_ALL_FRIENDS,
                null
            )
            val criteria =
                SelectProfileCriteria().setOwnerType(SelectProfileCriteria.OwnerType.ONLY_FRIENDS)
            val intent = Intent(context, SelectProfilesActivity::class.java)
            intent.action = ACTION_OPEN_PLACE
            intent.putExtra(Extra.PLACE, place)
            intent.putExtra(Extra.CRITERIA, criteria)
            return intent
        }

        fun startFaveSelection(context: Context): Intent {
            val aid = Settings.get()
                .accounts()
                .current
            val place = PlaceFactory.getBookmarksPlace(aid, FaveTabsFragment.TAB_PAGES)
            val criteria =
                SelectProfileCriteria().setOwnerType(SelectProfileCriteria.OwnerType.OWNERS)
            val intent = Intent(context, SelectProfilesActivity::class.java)
            intent.action = ACTION_OPEN_PLACE
            intent.putExtra(Extra.PLACE, place)
            intent.putExtra(Extra.CRITERIA, criteria)
            return intent
        }
    }
}