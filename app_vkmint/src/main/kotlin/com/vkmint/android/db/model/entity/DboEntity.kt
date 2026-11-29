package com.vkmint.android.db.model.entity

import kotlinx.serialization.Serializable

@Serializable
sealed interface DboEntity {
    fun getAttachmentKey(): String
}