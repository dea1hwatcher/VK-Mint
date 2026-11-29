package com.vkmint.android.db.interfaces

import com.vkmint.android.db.model.entity.CountryDboEntity
import kotlinx.coroutines.flow.Flow

interface IDatabaseStore {
    fun storeCountries(accountId: Long, dbos: List<CountryDboEntity>): Flow<Boolean>
    fun getCountries(accountId: Long): Flow<List<CountryDboEntity>>
}