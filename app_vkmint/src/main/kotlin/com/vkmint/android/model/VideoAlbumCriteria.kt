package com.vkmint.android.model

import com.vkmint.android.db.DatabaseIdRange
import com.vkmint.android.model.criteria.Criteria

class VideoAlbumCriteria(val accountId: Long, val ownerId: Long) : Criteria() {
    var range: DatabaseIdRange? = null
        private set

    fun setRange(range: DatabaseIdRange?): VideoAlbumCriteria {
        this.range = range
        return this
    }
}