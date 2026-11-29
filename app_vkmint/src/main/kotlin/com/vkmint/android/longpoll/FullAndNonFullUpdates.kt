package com.vkmint.android.longpoll

import com.vkmint.android.api.model.longpoll.AddMessageUpdate
import com.vkmint.android.nonNullNoEmpty
import com.vkmint.android.orZero

class FullAndNonFullUpdates {
    var fullMessages: MutableList<AddMessageUpdate>? = null
        private set
    var nonFull: MutableList<AddMessageUpdate>? = null
        private set

    fun prepareFull(): MutableList<AddMessageUpdate> {
        if (fullMessages == null) {
            fullMessages = ArrayList(1)
        }
        return fullMessages!!
    }

    fun prepareNonFull(): MutableList<AddMessageUpdate> {
        if (nonFull == null) {
            nonFull = ArrayList(1)
        }
        return nonFull!!
    }

    fun hasFullMessages(): Boolean {
        return fullMessages.nonNullNoEmpty()
    }

    fun hasNonFullMessages(): Boolean {
        return nonFull.nonNullNoEmpty()
    }

    override fun toString(): String {
        return "FullAndNonFullUpdates[" +
                "full=" + (fullMessages?.size.orZero()) +
                ", nonFull=" + (nonFull?.size.orZero()) + ']'
    }
}