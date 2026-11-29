package com.vkmint.android.api.interfaces

import androidx.annotation.CheckResult
import com.vkmint.android.api.model.response.NotificationsResponse
import com.vkmint.android.model.FeedbackVKOfficial
import kotlinx.coroutines.flow.Flow

interface INotificationsApi {
    @CheckResult
    fun markAsViewed(): Flow<Int>

    @CheckResult
    fun get(
        count: Int?, startFrom: String?, filters: String?
    ): Flow<NotificationsResponse>

    @CheckResult
    fun getOfficial(
        count: Int?,
        startFrom: Int?
    ): Flow<List<FeedbackVKOfficial>>

    @CheckResult
    fun hide(query: String?): Flow<Int>
}