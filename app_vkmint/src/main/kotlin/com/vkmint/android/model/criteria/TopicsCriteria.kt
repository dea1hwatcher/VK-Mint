package com.vkmint.android.model.criteria

import com.vkmint.android.db.DatabaseIdRange

class TopicsCriteria(val accountId: Long, val ownerId: Long) : Criteria() {
    var range: DatabaseIdRange? = null
        private set

    fun setRange(range: DatabaseIdRange?): TopicsCriteria {
        this.range = range
        return this
    }
}