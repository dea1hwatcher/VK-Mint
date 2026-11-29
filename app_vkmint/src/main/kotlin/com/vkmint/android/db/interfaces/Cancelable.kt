package com.vkmint.android.db.interfaces

interface Cancelable {
    suspend fun canceled(): Boolean
}