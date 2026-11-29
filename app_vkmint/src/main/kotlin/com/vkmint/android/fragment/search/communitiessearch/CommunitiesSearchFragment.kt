package com.vkmint.android.fragment.search.communitiessearch

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.vkmint.android.Extra
import com.vkmint.android.fragment.search.abssearch.AbsSearchFragment
import com.vkmint.android.fragment.search.criteria.GroupSearchCriteria
import com.vkmint.android.fragment.search.peoplesearch.PeopleAdapter
import com.vkmint.android.getParcelableCompat
import com.vkmint.android.model.Community
import com.vkmint.android.model.Owner
import com.vkmint.android.place.PlaceFactory.getOwnerWallPlace

class CommunitiesSearchFragment :
    AbsSearchFragment<CommunitiesSearchPresenter, ICommunitiesSearchView, Community, PeopleAdapter>(),
    ICommunitiesSearchView, PeopleAdapter.ClickListener {
    override fun setAdapterData(adapter: PeopleAdapter, data: MutableList<Community>) {
        adapter.setItems(data)
    }

    override fun postCreate(root: View) {}
    override fun createAdapter(data: MutableList<Community>): PeopleAdapter {
        val adapter = PeopleAdapter(data)
        adapter.setClickListener(this)
        return adapter
    }

    override fun createLayoutManager(): RecyclerView.LayoutManager {
        return LinearLayoutManager(requireActivity(), LinearLayoutManager.VERTICAL, false)
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?) = CommunitiesSearchPresenter(
        requireArguments().getLong(Extra.ACCOUNT_ID),
        requireArguments().getParcelableCompat(Extra.CRITERIA),
        saveInstanceState
    )

    override fun onOwnerClick(owner: Owner) {
        presenter?.fireCommunityClick(
            owner as Community
        )
    }

    override fun openCommunityWall(accountId: Long, community: Community) {
        getOwnerWallPlace(accountId, community).tryOpenWith(requireActivity())
    }

    companion object {

        fun newInstance(
            accountId: Long,
            initialCriteria: GroupSearchCriteria?,
            hideToolbar: Boolean
        ): CommunitiesSearchFragment {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putParcelable(Extra.CRITERIA, initialCriteria)
            args.putBoolean(Extra.IN_TABS_CONTAINER, hideToolbar)
            val fragment = CommunitiesSearchFragment()
            fragment.arguments = args
            return fragment
        }
    }
}
