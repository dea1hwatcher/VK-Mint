package com.vkmint.android.model.criteria

import com.vkmint.android.db.DatabaseIdRange

class FavePhotosCriteria(val accountId: Long) : Criteria() {
    var range: DatabaseIdRange? = null
        private set

    fun setRange(range: DatabaseIdRange?): FavePhotosCriteria {
        this.range = range
        return this
    }
}