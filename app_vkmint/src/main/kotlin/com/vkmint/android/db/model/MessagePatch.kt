package com.vkmint.android.db.model

import com.vkmint.android.db.model.entity.ReactionEntity

class MessagePatch(val cmId: Int, val peerId: Long) {
    var deletion: Deletion? = null
    var important: Important? = null
    var reaction: ReactionUpdate? = null

    class Deletion(val deleted: Boolean, val deletedForAll: Boolean)

    class Important(val important: Boolean)

    class ReactionUpdate(
        val keepMyReaction: Boolean,
        val reactionId: Int,
        val reactions: List<ReactionEntity>
    )
}