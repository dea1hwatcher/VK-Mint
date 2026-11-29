package com.vkmint.android.db

import android.content.Context
import android.provider.BaseColumns
import com.vkmint.android.db.VKMintContentProvider.Companion.getGroupsContentUriFor
import com.vkmint.android.db.VKMintContentProvider.Companion.getUserContentUriFor
import com.vkmint.android.db.column.GroupsColumns
import com.vkmint.android.db.column.UsersColumns
import com.vkmint.common.getString

object OwnerHelper {
    fun loadOwnerFullName(context: Context, aid: Long, ownerId: Long): String? {
        if (ownerId == 0L) return null
        var result: String? = null
        if (ownerId > 0) {
            context.contentResolver.query(
                getUserContentUriFor(aid),
                null, BaseColumns._ID + " = ?", arrayOf(ownerId.toString()), null
            )?.use { uCursor ->
                if (uCursor.moveToNext()) {
                    result =
                        uCursor.getString(UsersColumns.FIRST_NAME) +
                                " " + uCursor.getString(UsersColumns.LAST_NAME)
                }
            }
        } else {
            context.contentResolver.query(
                getGroupsContentUriFor(aid),
                null, BaseColumns._ID + " = ?", arrayOf((-ownerId).toString()), null
            )?.use { gCursor ->
                if (gCursor.moveToNext()) {
                    result = gCursor.getString(GroupsColumns.NAME)
                }
            }
        }
        return result
    }
}