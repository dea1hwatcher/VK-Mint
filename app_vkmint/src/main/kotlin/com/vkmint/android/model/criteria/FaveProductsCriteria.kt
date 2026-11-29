package com.vkmint.android.model.criteria

import com.vkmint.android.db.DatabaseIdRange

class FaveProductsCriteria(val accountId: Long) : Criteria() {
    var range: DatabaseIdRange? = null
        private set

    fun setRange(range: DatabaseIdRange?): FaveProductsCriteria {
        this.range = range
        return this
    }
}