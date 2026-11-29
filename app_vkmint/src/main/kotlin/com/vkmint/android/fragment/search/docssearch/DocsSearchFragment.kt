package com.vkmint.android.fragment.search.docssearch

import android.os.Bundle
import android.view.View
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.vkmint.android.Extra
import com.vkmint.android.fragment.docs.DocsAdapter
import com.vkmint.android.fragment.search.abssearch.AbsSearchFragment
import com.vkmint.android.fragment.search.criteria.DocumentSearchCriteria
import com.vkmint.android.getParcelableCompat
import com.vkmint.android.model.Document

class DocsSearchFragment :
    AbsSearchFragment<DocsSearchPresenter, IDocSearchView, Document, DocsAdapter>(),
    DocsAdapter.ActionListener, IDocSearchView {
    override fun setAdapterData(adapter: DocsAdapter, data: MutableList<Document>) {
        adapter.setItems(data)
    }

    override fun postCreate(root: View) {}
    override fun createAdapter(data: MutableList<Document>): DocsAdapter {
        val adapter = DocsAdapter(data)
        adapter.setActionListener(this)
        return adapter
    }

    override fun createLayoutManager(): RecyclerView.LayoutManager {
        return LinearLayoutManager(requireActivity(), RecyclerView.VERTICAL, false)
    }

    override fun onDocClick(index: Int, doc: Document) {
        presenter?.fireDocClick(
            doc
        )
    }

    override fun onDocLongClick(index: Int, doc: Document): Boolean {
        return false
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?) = DocsSearchPresenter(
        requireArguments().getLong(Extra.ACCOUNT_ID),
        requireArguments().getParcelableCompat(Extra.CRITERIA),
        saveInstanceState
    )

    companion object {

        fun newInstance(
            accountId: Long,
            initialCriteria: DocumentSearchCriteria?,
            hideToolbar: Boolean
        ): DocsSearchFragment {
            val args = Bundle()
            args.putParcelable(Extra.CRITERIA, initialCriteria)
            args.putLong(Extra.ACCOUNT_ID, accountId)
            args.putBoolean(Extra.IN_TABS_CONTAINER, hideToolbar)
            val fragment = DocsSearchFragment()
            fragment.arguments = args
            return fragment
        }
    }
}