package com.vkmint.android.fragment.logs

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.LogEventType
import com.vkmint.android.model.LogEventWrapper

interface ILogsView : IMvpView, IErrorView {
    fun displayTypes(types: MutableList<LogEventType>)
    fun displayData(events: MutableList<LogEventWrapper>)
    fun showRefreshing(refreshing: Boolean)
    fun notifyEventDataChanged()
    fun notifyTypesDataChanged()
    fun setEmptyTextVisible(visible: Boolean)
}