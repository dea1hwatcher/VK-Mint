package com.vkmint.android.model.criteria

import com.vkmint.android.db.DatabaseIdRange

class FaveVideosCriteria(val accountId: Long) : Criteria() {
    var range: DatabaseIdRange? = null
        private set

    fun setRange(range: DatabaseIdRange?): FaveVideosCriteria {
        this.range = range
        return this
    }
}