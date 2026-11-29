package com.vkmint.android.model

import com.vkmint.android.db.DatabaseIdRange
import com.vkmint.android.model.criteria.Criteria

class VideoCriteria(
    val accountId: Long,
    val ownerId: Long,
    val albumId: Int
) : Criteria() {
    var range: DatabaseIdRange? = null
        private set

    fun setRange(range: DatabaseIdRange?): VideoCriteria {
        this.range = range
        return this
    }
}