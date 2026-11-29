package com.vkmint.android.fragment.friends.mutualfriends

import android.os.Bundle
import com.vkmint.android.Extra
import com.vkmint.android.fragment.absownerslist.AbsOwnersListFragment
import com.vkmint.android.fragment.absownerslist.ISimpleOwnersView

class MutualFriendsFragment : AbsOwnersListFragment<MutualFriendsPresenter, ISimpleOwnersView>() {
    override fun getPresenterFactory(saveInstanceState: Bundle?) = MutualFriendsPresenter(
        requireArguments().getLong(Extra.ACCOUNT_ID),
        requireArguments().getLong(EXTRA_TARGET_ID),
        saveInstanceState
    )

    override fun hasToolbar(): Boolean {
        return false
    }

    override fun needShowCount(): Boolean {
        return false
    }

    companion object {
        private const val EXTRA_TARGET_ID = "targetId"
        fun newInstance(accountId: Long, targetId: Long): MutualFriendsFragment {
            val bundle = Bundle()
            bundle.putLong(EXTRA_TARGET_ID, targetId)
            bundle.putLong(Extra.ACCOUNT_ID, accountId)
            val friendsFragment = MutualFriendsFragment()
            friendsFragment.arguments = bundle
            return friendsFragment
        }
    }
}