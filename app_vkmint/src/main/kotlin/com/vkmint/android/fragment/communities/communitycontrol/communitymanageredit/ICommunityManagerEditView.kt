package com.vkmint.android.fragment.communities.communitycontrol.communitymanageredit

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IProgressView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.User

interface ICommunityManagerEditView : IMvpView, IErrorView, IProgressView,
    IToastView {
    fun displayUserInfo(user: User)
    fun showUserProfile(accountId: Long, user: User)
    fun checkModerator()
    fun checkEditor()
    fun checkAdmin()
    fun setShowAsContactCheched(cheched: Boolean)
    fun setContactInfoVisible(visible: Boolean)
    fun displayPosition(position: String?)
    fun displayEmail(email: String?)
    fun displayPhone(phone: String?)
    fun configRadioButtons(isCreator: Boolean)
    fun goBack()
    fun setDeleteOptionVisible(visible: Boolean)
}