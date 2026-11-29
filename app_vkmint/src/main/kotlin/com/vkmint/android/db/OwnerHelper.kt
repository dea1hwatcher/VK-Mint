package com.vkmint.android.db

import android.content.Context
import android.provider.BaseColumns
import com.vkmint.android.db.VKMintContentProvider.Companion.getGroupsContentUriFor
import com.vkmint.android.db.VKMintContentProvider.Companion.getUserContentUriFor
import com.vkmint.android.db.column.GroupsColumns
import com.vkmint.android.db.column.UsersColumns
import com.vkmint.android.getString

object OwnerHelper {
    fun loadOwnerFullName(context: Context, aid: Long, ownerId: Long): String? {
        if (ownerId == 0L) return null
        var result: String? = null
        if (ownerId > 0) {
            val uCursor = context.contentResolver.query(
                getUserContentUriFor(aid),
                null, BaseColumns._ID + " = ?", arrayOf(ownerId.toString()), null
            )
            if (uCursor != null) {
                if (uCursor.moveToNext()) {
                    result =
                        uCursor.getString(UsersColumns.FIRST_NAME) +
                                " " + uCursor.getString(UsersColumns.LAST_NAME)
                }
                uCursor.close()
            }
        } else {
            val gCursor = context.contentResolver.query(
                getGroupsContentUriFor(aid),
                null, BaseColumns._ID + " = ?", arrayOf((-ownerId).toString()), null
            )
            if (gCursor != null) {
                if (gCursor.moveToNext()) {
                    result = gCursor.getString(GroupsColumns.NAME)
                }
                gCursor.close()
            }
        }
        return result
    }
}