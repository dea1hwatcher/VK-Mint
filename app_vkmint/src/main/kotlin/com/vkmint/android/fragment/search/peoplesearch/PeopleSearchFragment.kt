package com.vkmint.android.fragment.search.peoplesearch

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.vkmint.android.Extra
import com.vkmint.android.fragment.search.abssearch.AbsSearchFragment
import com.vkmint.android.fragment.search.criteria.PeopleSearchCriteria
import com.vkmint.android.getParcelableCompat
import com.vkmint.android.model.Owner
import com.vkmint.android.model.User
import com.vkmint.android.place.PlaceFactory.getOwnerWallPlace

class PeopleSearchFragment :
    AbsSearchFragment<PeopleSearchPresenter, IPeopleSearchView, User, PeopleAdapter>(),
    PeopleAdapter.ClickListener, IPeopleSearchView {
    override fun setAdapterData(adapter: PeopleAdapter, data: MutableList<User>) {
        adapter.setItems(data)
    }

    override fun postCreate(root: View) {}
    override fun createAdapter(data: MutableList<User>): PeopleAdapter {
        val adapter = PeopleAdapter(data)
        adapter.setClickListener(this)
        return adapter
    }

    override fun createLayoutManager(): RecyclerView.LayoutManager {
        return LinearLayoutManager(requireActivity(), LinearLayoutManager.VERTICAL, false)
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?) = PeopleSearchPresenter(
        requireArguments().getLong(Extra.ACCOUNT_ID),
        requireArguments().getParcelableCompat(Extra.CRITERIA),
        saveInstanceState
    )

    override fun onOwnerClick(owner: Owner) {
        presenter?.fireUserClick(
            (owner as User)
        )
    }

    override fun openUserWall(accountId: Long, user: User) {
        getOwnerWallPlace(accountId, user).tryOpenWith(requireActivity())
    }

    companion object {

        fun newInstance(
            accountId: Long,
            initialCriteria: PeopleSearchCriteria?,
            hideToolbar: Boolean
        ): PeopleSearchFragment {
            val args = Bundle()
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putParcelable(Extra.CRITERIA, initialCriteria)
            args.putBoolean(Extra.IN_TABS_CONTAINER, hideToolbar)
            val fragment = PeopleSearchFragment()
            fragment.arguments = args
            return fragment
        }
    }
}