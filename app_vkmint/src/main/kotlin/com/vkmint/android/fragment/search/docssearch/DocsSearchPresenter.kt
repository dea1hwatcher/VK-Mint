package com.vkmint.android.fragment.search.docssearch

import android.os.Bundle
import com.vkmint.android.domain.InteractorFactory
import com.vkmint.android.domain.interfaces.IDocsInteractor
import com.vkmint.android.fragment.search.abssearch.AbsSearchPresenter
import com.vkmint.android.fragment.search.criteria.DocumentSearchCriteria
import com.vkmint.android.fragment.search.nextfrom.IntNextFrom
import com.vkmint.android.getParcelableCompat
import com.vkmint.android.model.Document
import com.vkmint.android.trimmedNonNullNoEmpty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class DocsSearchPresenter(
    accountId: Long,
    criteria: DocumentSearchCriteria?,
    savedInstanceState: Bundle?
) : AbsSearchPresenter<IDocSearchView, DocumentSearchCriteria, Document, IntNextFrom>(
    accountId,
    criteria,
    savedInstanceState
) {
    private val docsInteractor: IDocsInteractor = InteractorFactory.doc
    override val initialNextFrom: IntNextFrom
        get() = IntNextFrom(0)

    override fun readParcelSaved(savedInstanceState: Bundle, key: String): DocumentSearchCriteria? {
        return savedInstanceState.getParcelableCompat(key)
    }

    override fun isAtLast(startFrom: IntNextFrom): Boolean {
        return startFrom.offset == 0
    }

    override fun doSearch(
        accountId: Long,
        criteria: DocumentSearchCriteria,
        startFrom: IntNextFrom
    ): Flow<Pair<List<Document>, IntNextFrom>> {
        val offset = startFrom.offset
        val nextFrom = IntNextFrom(50 + offset)
        return docsInteractor.search(accountId, criteria, 50, offset)
            .map { documents -> Pair(documents, nextFrom) }
    }

    override fun instantiateEmptyCriteria(): DocumentSearchCriteria {
        return DocumentSearchCriteria("")
    }

    override fun canSearch(criteria: DocumentSearchCriteria?): Boolean {
        return criteria?.query.trimmedNonNullNoEmpty()
    }

}