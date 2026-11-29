package com.vkmint.android.api.model.longpoll

import com.vkmint.android.api.model.VKApiReaction

class ReactionMessageChangeUpdate(
    @param:ReactionEventType val event_type_of_reaction: Int,
    val peerId: Long,
    val cmId: Int,
    val myReaction: Int,
    val myReactionChanged: Boolean,
    val arrayReactionList: ArrayList<VKApiReaction>
) : AbsLongpollEvent(ACTION_MESSAGE_REACTION_CHANGE)