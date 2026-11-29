package com.vkmint.android.fragment.messages.dialogs

import androidx.annotation.StringRes
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.Dialog
import com.vkmint.android.model.Owner
import com.vkmint.android.model.User

interface IDialogsView : IMvpView, IErrorView, IToastView {
    fun displayData(data: List<Dialog>, accountId: Long)
    fun notifyDataSetChanged()
    fun notifyDataAdded(position: Int, count: Int)
    fun showRefreshing(refreshing: Boolean)
    fun goToChat(
        accountId: Long,
        messagesOwnerId: Long,
        peerId: Long,
        title: String?,
        ava_url: String?
    )

    fun goToSearch(accountId: Long)
    fun goToImportant(accountId: Long)
    fun showSnackbar(@StringRes res: Int, isLong: Boolean)
    fun askToReload()
    fun askToScrollToEnd()
    fun showEnterNewGroupChatTitle(users: List<User>)
    fun goToOwnerWall(accountId: Long, ownerId: Long, owner: Owner?)
    fun setCreateGroupChatButtonVisible(visible: Boolean)
    fun notifyHasAttachments(has: Boolean)
    fun updateAccountIdNoRefresh(accountId: Long)
    fun showDialogSendHelper()

    interface IContextView {
        fun setCanDelete(can: Boolean)
        fun setCanAddToHomeScreen(can: Boolean)
        fun setCanConfigNotifications(can: Boolean)
        fun setCanAddToShortcuts(can: Boolean)
        fun setIsHidden(can: Boolean)
        fun setCanRead(can: Boolean)
        fun setPinned(pinned: Boolean)
    }

    interface IOptionView {
        fun setCanSearch(can: Boolean)
    }
}