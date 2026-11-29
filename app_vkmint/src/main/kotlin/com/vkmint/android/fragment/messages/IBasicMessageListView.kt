package com.vkmint.android.fragment.messages

import com.vkmint.android.fragment.base.IAttachmentsPlacesView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.fragment.base.core.IToastView
import com.vkmint.android.model.LastReadId
import com.vkmint.android.model.Message

interface IBasicMessageListView : IMvpView, IAttachmentsPlacesView,
    IToastView {
    fun notifyItemsAdded(position: Int, count: Int)
    fun notifyItemsRemoved(position: Int, count: Int)
    fun notifyItemsChanged(index: Int, count: Int)
    fun notifyDataChanged()
    fun configNowVoiceMessagePlaying(
        id: Int,
        progress: Float,
        duration: Long,
        paused: Boolean,
        amin: Boolean,
        speed: Boolean
    )

    fun bindVoiceHolderById(
        holderId: Int,
        play: Boolean,
        paused: Boolean,
        progress: Float,
        duration: Long,
        amin: Boolean,
        speed: Boolean
    )

    fun disableVoicePlaying()
    fun showActionMode(
        title: String,
        canEdit: Boolean,
        canPin: Boolean,
        canStar: Boolean,
        doStar: Boolean,
        canSpam: Boolean,
        canViewMessageViewed: Boolean
    )

    fun finishActionMode()
    fun displayMessages(accountId: Long, messages: MutableList<Message>, lastReadId: LastReadId)

    fun showPopupOptions(
        position: Int,
        x: Int,
        y: Int,
        canEdit: Boolean,
        canPin: Boolean,
        canStar: Boolean,
        doStar: Boolean,
        canSpam: Boolean,
        canViewMessageViewed: Boolean
    )

    fun refetchReactionCache(accountId: Long)

    fun showMessageReadPeers(accountId: Long, peerId: Long, cmId: Int)
}