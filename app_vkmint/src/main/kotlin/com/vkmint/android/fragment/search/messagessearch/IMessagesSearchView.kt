package com.vkmint.android.fragment.search.messagessearch

import com.vkmint.android.fragment.search.abssearch.IBaseSearchView
import com.vkmint.android.model.Message
import com.vkmint.android.model.Peer

interface IMessagesSearchView : IBaseSearchView<Message> {
    fun goToMessagesLookup(accountId: Long, peerId: Long, cmId: Int)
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

    fun goToPeerLookup(accountId: Long, peer: Peer)
    fun disableVoicePlaying()

    fun refetchReactionCache(accountId: Long)
}