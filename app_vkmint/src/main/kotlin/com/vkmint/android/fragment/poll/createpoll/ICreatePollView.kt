package com.vkmint.android.fragment.poll.createpoll

import androidx.annotation.StringRes
import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IProgressView
import com.vkmint.android.model.Poll

interface ICreatePollView : IMvpView, IProgressView, IErrorView {
    fun displayQuestion(question: String?)
    fun setAnonymous(anonymous: Boolean)
    fun displayOptions(options: Array<String?>?)
    fun showQuestionError(@StringRes message: Int)
    fun showOptionError(index: Int, @StringRes message: Int)
    fun sendResultAndGoBack(poll: Poll)
    fun setMultiply(multiply: Boolean)
    fun setDisableUnvote(disableUnvote: Boolean)
    fun setBackgroundsPoll(backgroundsPollList: List<Poll.PollBackground>, selected: Int)
}