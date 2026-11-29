package com.vkmint.android.push

import android.content.Context
import android.graphics.Bitmap
import com.vkmint.android.R
import com.vkmint.android.domain.FetchMode
import com.vkmint.android.domain.Repository.owners
import com.vkmint.android.model.Community
import com.vkmint.android.model.Owner
import com.vkmint.android.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map

class OwnerInfo private constructor(val owner: Owner, val avatar: Bitmap?) {
    val user: User
        get() = owner as User
    val community: Community
        get() = owner as Community

    companion object {
        fun getRx(context: Context, accountId: Long, ownerId: Long): Flow<OwnerInfo> {
            val app = context.applicationContext
            val interactor = owners
            return interactor.getBaseOwnerInfo(accountId, ownerId, FetchMode.ANY)
                .flatMapConcat { owner ->
                    flow {
                        emit(
                            NotificationUtils.loadRoundedImage(
                                app,
                                owner.get100photoOrSmaller(),
                                R.drawable.ic_avatar_unknown
                            )
                        )
                    }.catch {
                        emit(null)
                    }.map { OwnerInfo(owner, it) }
                }
        }
    }
}