package com.vkmint.android.model.criteria

import com.vkmint.android.db.DatabaseIdRange
import com.vkmint.android.model.Commented

class CommentsCriteria(val accountId: Long, val commented: Commented) {
    var range: DatabaseIdRange? = null
    fun setRange(range: DatabaseIdRange?): CommentsCriteria {
        this.range = range
        return this
    }
}