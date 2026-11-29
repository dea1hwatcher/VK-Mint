package com.vkmint.android.fragment.communities.communitycontrol.communityban

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IProgressView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.IdOption
import com.vkmint.android.model.Owner

interface ICommunityBanEditView : IMvpView, IErrorView, IProgressView,
    IToastView {
    fun displayUserInfo(user: Owner)
    fun displayBanStatus(adminId: Long, adminName: String?, endDate: Long)
    fun displayBlockFor(blockFor: String?)
    fun displayReason(reason: String?)
    fun diplayComment(comment: String?)
    fun setShowCommentChecked(checked: Boolean)
    fun goBack()
    fun displaySelectOptionDialog(requestCode: Int, options: List<IdOption>)
    fun openProfile(accountId: Long, owner: Owner)
}