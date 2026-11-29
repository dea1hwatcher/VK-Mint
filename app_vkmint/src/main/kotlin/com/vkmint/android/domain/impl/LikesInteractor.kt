package com.vkmint.android.domain.impl

import com.vkmint.android.api.Fields
import com.vkmint.android.api.interfaces.INetworker
import com.vkmint.android.domain.interfaces.ILikesInteractor
import com.vkmint.android.domain.mappers.Dto2Model.transformOwner
import com.vkmint.android.model.Owner
import com.vkmint.android.util.Utils.listEmptyIfNull
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LikesInteractor(private val networker: INetworker) : ILikesInteractor {
    override fun getLikes(
        accountId: Long,
        type: String?,
        ownerId: Long,
        itemId: Int,
        filter: String?,
        count: Int,
        offset: Int
    ): Flow<List<Owner>> {
        return networker.vkDefault(accountId)
            .likes()
            .getList(
                type,
                ownerId,
                itemId,
                null,
                filter,
                null,
                offset,
                count,
                null,
                Fields.FIELDS_BASE_OWNER
            )
            .map { response ->
                val dtos = listEmptyIfNull(response.owners)
                val owners: MutableList<Owner> = ArrayList(dtos.size)
                for (dto in dtos) {
                    transformOwner(dto)?.let { owners.add(it) }
                }
                owners
            }
    }
}