package com.vkmint.android.fragment.likes.reactions

import android.os.Bundle
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.ActivityFeatures
import com.vkmint.android.activity.ActivityUtils.supportToolbarFor
import com.vkmint.android.fragment.absownerslist.AbsOwnersListFragment
import com.vkmint.android.fragment.absownerslist.ISimpleOwnersView
import com.vkmint.android.readObjectInteger
import com.vkmint.android.writeObjectInteger

class ReactedPeersFragment : AbsOwnersListFragment<ReactedPeersPresenter, ISimpleOwnersView>() {
    override fun onResume() {
        super.onResume()
        val actionBar = supportToolbarFor(this)
        if (actionBar != null) {
            actionBar.setTitle(R.string.reacted_peers)
            actionBar.subtitle = null
        }
        ActivityFeatures.Builder()
            .begin()
            .setHideNavigationMenu(false)
            .build()
            .apply(requireActivity())
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?) = ReactedPeersPresenter(
        requireArguments().getLong(Extra.ACCOUNT_ID),
        requireArguments().getLong(Extra.PEER_ID),
        requireArguments().getInt(Extra.CM_ID),
        requireArguments().readObjectInteger(Extra.REACTION_ID),
        saveInstanceState
    )

    override fun hasToolbar(): Boolean {
        return true
    }

    override fun needShowCount(): Boolean {
        return true
    }

    companion object {
        fun buildArgs(
            accountId: Long,
            peerId: Long,
            cmid: Int,
            reactionId: Int?
        ): Bundle {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putLong(Extra.PEER_ID, peerId)
            args.putInt(Extra.CM_ID, cmid)
            args.writeObjectInteger(Extra.REACTION_ID, reactionId)
            return args
        }

        fun newInstance(args: Bundle): ReactedPeersFragment {
            val fragment = ReactedPeersFragment()
            fragment.arguments = args
            return fragment
        }
    }
}