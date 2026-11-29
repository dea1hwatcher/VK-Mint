package com.vkmint.android.model.criteria

import com.vkmint.android.db.DatabaseIdRange

class FaveArticlesCriteria(val accountId: Long) : Criteria() {
    var range: DatabaseIdRange? = null
        private set

    fun setRange(range: DatabaseIdRange?): FaveArticlesCriteria {
        this.range = range
        return this
    }
}