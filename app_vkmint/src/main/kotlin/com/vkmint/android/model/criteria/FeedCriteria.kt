package com.vkmint.android.model.criteria

import com.vkmint.android.db.DatabaseIdRange

class FeedCriteria(val accountId: Long) : Criteria() {
    var range: DatabaseIdRange? = null
        private set

    fun setRange(range: DatabaseIdRange?): FeedCriteria {
        this.range = range
        return this
    }
}