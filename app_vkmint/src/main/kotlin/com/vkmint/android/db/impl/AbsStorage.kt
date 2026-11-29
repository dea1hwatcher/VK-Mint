package com.vkmint.android.db.impl

import android.content.ContentProviderResult
import android.content.ContentResolver
import android.content.Context
import android.net.Uri
import com.vkmint.android.db.DBHelper
import com.vkmint.android.db.interfaces.IStorage
import com.vkmint.android.db.interfaces.IStorages
import com.vkmint.android.exception.DatabaseException

open class AbsStorage(private val mRepositoryContext: AppStorages) : IStorage {
    override val stores: IStorages
        get() = mRepositoryContext

    val context: Context
        get() = mRepositoryContext.applicationContext

    fun helper(accountId: Long): DBHelper {
        return DBHelper.getInstance(context, accountId)
    }

    protected val contentResolver: ContentResolver
        get() = mRepositoryContext.contentResolver

    companion object {
        fun extractId(result: ContentProviderResult): Int {
            return result.uri?.lastPathSegment?.toIntOrNull() ?: throw DatabaseException(
                "Result URI is null"
            )
        }

        fun extractId(result: Uri?): Int {
            return result?.lastPathSegment?.toIntOrNull()
                ?: throw DatabaseException("Result URI is null")
        }

        fun <T> addToListAndReturnIndex(target: MutableList<T>, item: T): Int {
            target.add(item)
            return target.size - 1
        }
    }
}