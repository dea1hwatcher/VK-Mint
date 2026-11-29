package com.vkmint.android.fragment.likes.likes

import android.os.Bundle
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.ActivityFeatures
import com.vkmint.android.activity.ActivityUtils.supportToolbarFor
import com.vkmint.android.fragment.absownerslist.AbsOwnersListFragment
import com.vkmint.android.fragment.absownerslist.ISimpleOwnersView

class LikesFragment : AbsOwnersListFragment<LikesPresenter, ISimpleOwnersView>() {
    override fun onResume() {
        super.onResume()
        val actionBar = supportToolbarFor(this)
        if (actionBar != null) {
            actionBar.setTitle(if ("likes" == requireArguments().getString(Extra.FILTER)) R.string.like else R.string.shared)
            actionBar.subtitle = null
        }
        ActivityFeatures.Builder()
            .begin()
            .setHideNavigationMenu(false)
            .build()
            .apply(requireActivity())
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?) = LikesPresenter(
        requireArguments().getLong(Extra.ACCOUNT_ID),
        requireArguments().getString(Extra.TYPE)!!,
        requireArguments().getLong(Extra.OWNER_ID),
        requireArguments().getInt(Extra.ITEM_ID),
        requireArguments().getString(Extra.FILTER),
        saveInstanceState
    )

    override fun hasToolbar(): Boolean {
        return true
    }

    override fun needShowCount(): Boolean {
        return false
    }

    companion object {
        fun buildArgs(
            accountId: Long,
            type: String,
            ownerId: Long,
            itemId: Int,
            filter: String?
        ): Bundle {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putString(Extra.TYPE, type)
            args.putLong(Extra.OWNER_ID, ownerId)
            args.putInt(Extra.ITEM_ID, itemId)
            args.putString(Extra.FILTER, filter)
            return args
        }

        fun newInstance(args: Bundle): LikesFragment {
            val fragment = LikesFragment()
            fragment.arguments = args
            return fragment
        }
    }
}