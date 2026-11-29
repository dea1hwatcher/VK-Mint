package com.vkmint.android.fragment.friends.recommendationsfriends

import android.os.Bundle
import com.vkmint.android.Extra
import com.vkmint.android.fragment.absownerslist.AbsOwnersListFragment
import com.vkmint.android.fragment.absownerslist.ISimpleOwnersView

class RecommendationsFriendsFragment :
    AbsOwnersListFragment<RecommendationsFriendsPresenter, ISimpleOwnersView>() {
    override fun getPresenterFactory(saveInstanceState: Bundle?) = RecommendationsFriendsPresenter(
        requireArguments().getLong(Extra.USER_ID),
        saveInstanceState
    )

    override fun hasToolbar(): Boolean {
        return false
    }

    override fun needShowCount(): Boolean {
        return false
    }

    companion object {
        fun newInstance(accountId: Long, userId: Long): RecommendationsFriendsFragment {
            val bundle = Bundle()
            bundle.putLong(Extra.USER_ID, userId)
            bundle.putLong(Extra.ACCOUNT_ID, accountId)
            val friendsFragment = RecommendationsFriendsFragment()
            friendsFragment.arguments = bundle
            return friendsFragment
        }
    }
}