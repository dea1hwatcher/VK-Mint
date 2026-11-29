package com.vkmint.android.activity

import com.vkmint.common.activity.NoMainActivity

import android.os.Bundle
import com.vkmint.android.R
import com.vkmint.android.fragment.addproxy.AddProxyFragment
import com.vkmint.android.fragment.proxymanager.ProxyManagerFrgament
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceProvider
import com.vkmint.android.util.Utils

class ProxyManagerActivity : NoMainActivity(), PlaceProvider {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
                .replace(noMainContainerViewId, ProxyManagerFrgament.newInstance())
                .addToBackStack("proxy-manager")
                .commit()
        }
        Utils.applyEdgeToEdgeActivity(this)
    }

    override fun openPlace(place: Place) {
        if (place.type == Place.PROXY_ADD) {
            supportFragmentManager
                .beginTransaction()
                .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
                .replace(noMainContainerViewId, AddProxyFragment.newInstance())
                .addToBackStack("proxy-add")
                .commit()
        }
    }
}