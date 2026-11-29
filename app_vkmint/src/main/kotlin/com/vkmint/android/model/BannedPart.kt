package com.vkmint.android.model

class BannedPart(val owners: List<Owner>) {
    fun getTotalCount(): Int {
        return owners.size
    }
}