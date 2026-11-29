package com.vkmint.android.fragment.feed.feedbanned

import android.os.Bundle
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.fragment.absownerslist.AbsOwnersListFragment
import com.vkmint.android.fragment.absownerslist.ISimpleOwnersView
import com.vkmint.common.modalbottomsheetdialogfragment.ModalBottomSheetDialogFragment
import com.vkmint.common.modalbottomsheetdialogfragment.OptionRequest
import com.vkmint.android.model.Owner

class FeedBannedFragment : AbsOwnersListFragment<FeedBannedPresenter, ISimpleOwnersView>() {
    override fun getPresenterFactory(saveInstanceState: Bundle?) = FeedBannedPresenter(
        requireArguments().getLong(Extra.ACCOUNT_ID),
        saveInstanceState
    )

    override fun onLongClick(owner: Owner): Boolean {
        val menus = ModalBottomSheetDialogFragment.Builder()
        menus.add(
            OptionRequest(
                1,
                getString(R.string.delete),
                com.vkmint.common.R.drawable.ic_outline_delete,
                true
            )
        )
        menus.header(
            owner.fullName,
            R.drawable.person,
            owner.get100photoOrSmaller()
        )
        menus.columns(1)
        menus.show(
            childFragmentManager,
            "ban_options"
        ) { _, option ->
            if (option.id == 1) {
                presenter?.fireRemove(owner)
            }
        }
        return true
    }

    override fun hasToolbar(): Boolean {
        return true
    }

    override fun needShowCount(): Boolean {
        return true
    }

    companion object {
        fun newInstance(args: Bundle?): FeedBannedFragment {
            val fragment = FeedBannedFragment()
            fragment.arguments = args
            return fragment
        }

        fun buildArgs(
            accountId: Long
        ): Bundle {
            val bundle = Bundle()
            bundle.putLong(Extra.ACCOUNT_ID, accountId)
            return bundle
        }
    }
}
