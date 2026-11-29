package com.vkmint.android.fragment.proxymanager

import com.vkmint.android.fragment.base.core.IErrorView
import com.vkmint.android.fragment.base.core.IMvpView
import com.vkmint.android.model.ProxyConfig

interface IProxyManagerView : IMvpView, IErrorView {
    fun displayData(configs: MutableList<ProxyConfig>, active: ProxyConfig?)
    fun notifyItemAdded(position: Int)
    fun notifyItemRemoved(position: Int)
    fun setActiveAndNotifyDataSetChanged(config: ProxyConfig?)
    fun goToAddingScreen()
}