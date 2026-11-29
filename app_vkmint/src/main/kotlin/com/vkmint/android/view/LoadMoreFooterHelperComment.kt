package com.vkmint.android.view

import android.view.View
import android.widget.TextView
import androidx.annotation.StringRes
import com.google.android.material.loadingindicator.LoadingIndicator
import com.vkmint.android.R
import com.vkmint.android.model.LoadMoreState

class LoadMoreFooterHelperComment : AbsLoadMoreFooterHelper() {
    var callback: Callback? = null
    var holder: Holder? = null

    override val rootContainer: View?
        get() = holder?.container
    override val progressView: LoadingIndicator?
        get() = holder?.progress
    override val loadMoreActionView: View?
        get() = holder?.bLoadMore
    override val endOfListView: View?
        get() = holder?.tvEndOfList

    fun setEndOfListTextRes(@StringRes res: Int) {
        holder?.tvEndOfList?.setText(res)
    }

    fun setEndOfListText(text: String?) {
        holder?.tvEndOfList?.text = text
    }

    interface Callback {
        fun onLoadMoreClick()
    }

    class Holder(root: View) {
        val container: View = root.findViewById(R.id.footer_load_more_root)
        val progress: LoadingIndicator = root.findViewById(R.id.footer_load_more_progress)
        val bLoadMore: View = root.findViewById(R.id.footer_load_more_run)
        val tvEndOfList: TextView = root.findViewById(R.id.footer_load_more_end_of_list)
    }

    companion object {
        fun createFrom(view: View, callback: Callback?): LoadMoreFooterHelperComment {
            val helper = LoadMoreFooterHelperComment()
            helper.holder = Holder(view)
            helper.callback = callback
            helper.holder?.bLoadMore?.setOnClickListener { callback?.onLoadMoreClick() }

            helper.switchToState(LoadMoreState.INVISIBLE, true)
            return helper
        }
    }
}