package com.vkmint.android.fragment.poll

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.Poll

interface IPollView : IMvpView, IErrorView {
    fun displayQuestion(title: String?)
    fun displayPhoto(photo_url: String?)
    fun displayType(anonymous: Boolean)
    fun displayCreationTime(unixTime: Long)
    fun displayVoteCount(count: Int)
    fun displayVotesList(
        answers: MutableList<Poll.Answer>?,
        canCheck: Boolean,
        multiply: Boolean,
        checked: MutableSet<Long>
    )

    fun displayLoading(loading: Boolean)
    fun setupButton(voted: Boolean)
    fun setupGradientBackground(background: Poll.PollBackground?)

    fun openVoters(
        accountId: Long,
        ownerId: Long,
        pollId: Int,
        board: Boolean,
        answer: Long
    )
}