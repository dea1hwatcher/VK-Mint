package com.vkmint.android.fragment.friends.followers

import android.os.Bundle
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.DeltaOwnerActivity
import com.vkmint.android.fragment.absownerslist.AbsOwnersListFragment
import com.vkmint.android.model.DeltaOwner
import com.vkmint.android.model.Owner
import com.vkmint.android.util.Utils

class FollowersFragment : AbsOwnersListFragment<FollowersPresenter, IFollowersView>(),
    IFollowersView {
    override fun getPresenterFactory(saveInstanceState: Bundle?) = FollowersPresenter(
        requireArguments().getLong(
            Extra.ACCOUNT_ID
        ),
        requireArguments().getLong(Extra.USER_ID),
        saveInstanceState
    )

    override fun notifyRemoved(position: Int) {
        mOwnersAdapter?.notifyItemRemoved(position)
    }

    override fun onLongClick(owner: Owner): Boolean {
        if (!Utils.follower_kick_mode) {
            MaterialAlertDialogBuilder(requireActivity()).setIcon(R.drawable.report_red)
                .setTitle(R.string.select)
                .setMessage(R.string.block_or_delete)
                .setPositiveButton(R.string.block_user) { _, _ ->
                    Utils.follower_kick_mode = true
                    presenter?.removeFollower(owner)
                }
                .setCancelable(true).show()
            return true
        }

        presenter?.removeFollower(
            owner
        )
        return true
    }

    override fun showModFollowers(
        add: List<Owner>,
        remove: List<Owner>,
        accountId: Long,
        ownerId: Long
    ) {
        if (add.isEmpty() && remove.isEmpty()) {
            return
        }
        DeltaOwnerActivity.showDeltaActivity(
            requireActivity(),
            accountId,
            DeltaOwner().setOwner(ownerId).appendToList(
                requireActivity(),
                R.string.new_follower,
                add
            ).appendToList(
                requireActivity(),
                R.string.not_follower,
                remove
            )
        )
    }

    override fun hasToolbar(): Boolean {
        return false
    }

    override fun needShowCount(): Boolean {
        return true
    }

    companion object {

        fun newInstance(accountId: Long, userId: Long): FollowersFragment {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putLong(Extra.USER_ID, userId)
            val followersFragment = FollowersFragment()
            followersFragment.arguments = args
            return followersFragment
        }
    }
}