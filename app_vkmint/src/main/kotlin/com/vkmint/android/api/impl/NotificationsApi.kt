package com.vkmint.android.api.impl

import com.vkmint.android.api.Fields.FIELDS_BASE_OWNER
import com.vkmint.android.api.TokenType
import com.vkmint.android.api.interfaces.INotificationsApi
import com.vkmint.android.api.interfaces.providers.IServiceProvider
import com.vkmint.android.api.model.feedback.VKApiBaseFeedback
import com.vkmint.android.api.model.response.NotificationsResponse
import com.vkmint.android.api.services.INotificationsService
import com.vkmint.android.model.FeedbackVKOfficial
import com.vkmint.android.requireNonNull
import com.vkmint.android.util.Utils.listEmptyIfNull
import com.vkmint.android.util.Utils.safeCountOf
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapConcat
import kotlinx.coroutines.flow.map

internal class NotificationsApi(accountId: Long, provider: IServiceProvider) :
    AbsApi(accountId, provider), INotificationsApi {
    override fun markAsViewed(): Flow<Int> {
        return provideService(INotificationsService(), TokenType.USER)
            .flatMapConcat {
                it.markAsViewed
                    .map(extractResponseWithErrorHandling())
            }
    }

    override fun get(
        count: Int?,
        startFrom: String?,
        filters: String?
    ): Flow<NotificationsResponse> {
        return provideService(INotificationsService(), TokenType.USER)
            .flatMapConcat { s ->
                s.get(count, startFrom, filters)
                    .map(extractResponseWithErrorHandling())
                    .map { response ->
                        val realList: MutableList<VKApiBaseFeedback> =
                            ArrayList(safeCountOf(response.notifications))
                        response.notifications.requireNonNull {
                            for (n in it) {
                                n.reply.requireNonNull { r ->
                                    // fix В ответе нет этого параметра
                                    r.from_id = accountId
                                }
                                realList.add(n)
                            }
                        }
                        response.notifications = realList //without unsupported items
                        response
                    }
            }
    }

    override fun getOfficial(
        count: Int?,
        startFrom: Int?
    ): Flow<List<FeedbackVKOfficial>> {
        return provideService(INotificationsService(), TokenType.USER)
            .flatMapConcat {
                it.getOfficial(
                    count,
                    startFrom,
                    FIELDS_BASE_OWNER
                ).map(extractResponseWithErrorHandling())
                    .map { dto ->
                        listEmptyIfNull(dto.items)
                    }
            }
    }

    override fun hide(query: String?): Flow<Int> {
        return provideService(INotificationsService(), TokenType.USER)
            .flatMapConcat {
                it.hide(query)
                    .map(extractResponseWithErrorHandling())
            }
    }
}