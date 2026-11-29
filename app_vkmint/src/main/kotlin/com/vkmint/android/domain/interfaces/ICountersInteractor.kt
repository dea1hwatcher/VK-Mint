package com.vkmint.android.domain.interfaces

import com.vkmint.android.model.SectionCounters
import kotlinx.coroutines.flow.Flow

interface ICountersInteractor {
    fun getApiCounters(accountId: Long): Flow<SectionCounters>
}