package com.vkmint.android.fragment.absownerslist

import android.os.Bundle
import com.vkmint.android.fragment.base.AccountDependencyPresenter
import com.vkmint.android.model.Owner

abstract class SimpleOwnersPresenter<V : ISimpleOwnersView>(
    accountId: Long,
    savedInstanceState: Bundle?
) : AccountDependencyPresenter<V>(accountId, savedInstanceState) {
    val data: MutableList<Owner> = ArrayList()
    override fun onGuiCreated(viewHost: V) {
        super.onGuiCreated(viewHost)
        viewHost.displayOwnerList(data)
    }

    fun fireRefresh() {
        onUserRefreshed()
    }

    protected open fun onUserRefreshed() {}
    fun fireScrollToEnd() {
        onUserScrolledToEnd()
    }

    protected open fun onUserScrolledToEnd() {}

    fun fireOwnerClick(owner: Owner) {
        view?.showOwnerWall(accountId, owner)
    }
}