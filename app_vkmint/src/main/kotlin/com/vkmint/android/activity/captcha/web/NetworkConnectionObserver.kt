package com.vkmint.android.activity.captcha.web

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities

internal class NetworkConnectionObserver(
    private val context: Context
) {

    fun isInternetAvailable(): Boolean {
        val connectivityManager = context.getSystemService(
            Context.CONNECTIVITY_SERVICE
        ) as? ConnectivityManager?
            ?: return false

        return connectivityManager.activeNetwork?.let {
            connectivityManager.getNetworkCapabilities(it)?.isNetworkCapabilitiesValid()
        } ?: false
    }

    private fun NetworkCapabilities.isNetworkCapabilitiesValid(): Boolean = when {
        hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
                (hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                        hasTransport(NetworkCapabilities.TRANSPORT_VPN) ||
                        hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                        hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)) -> true

        else -> false
    }
}