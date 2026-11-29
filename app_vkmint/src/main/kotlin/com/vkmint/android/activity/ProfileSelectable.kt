package com.vkmint.android.activity

import com.vkmint.android.model.Owner
import com.vkmint.android.model.SelectProfileCriteria

interface ProfileSelectable {
    fun select(owner: Owner)
    val acceptableCriteria: SelectProfileCriteria?
}