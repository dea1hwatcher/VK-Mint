package com.vkmint.android.activity

import com.vkmint.common.activity.NoMainActivity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.fragment.audio.AudioSelectTabsFragment
import com.vkmint.android.fragment.audio.audios.AudiosFragment
import com.vkmint.android.fragment.search.SearchFragmentFactory
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceProvider
import com.vkmint.android.util.Utils

class AudioSelectActivity : NoMainActivity(), PlaceProvider {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        savedInstanceState ?: run {
            val accountId = (intent.extras ?: return@run).getLong(Extra.ACCOUNT_ID)
            attachInitialFragment(accountId)
        }

        Utils.applyEdgeToEdgeActivity(this)
    }

    private fun attachInitialFragment(accountId: Long) {
        val fragment = AudioSelectTabsFragment.newInstance(accountId)
        supportFragmentManager
            .beginTransaction()
            .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
            .replace(noMainContainerViewId, fragment)
            .addToBackStack("audio-select")
            .commit()
    }

    override fun openPlace(place: Place) {
        if (place.type == Place.SINGLE_SEARCH) {
            val singleTabSearchFragment = SearchFragmentFactory.create(place.safeArguments())
            supportFragmentManager
                .beginTransaction()
                .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
                .replace(noMainContainerViewId, singleTabSearchFragment)
                .addToBackStack("audio-search-select")
                .commit()
        } else if (place.type == Place.AUDIOS_IN_ALBUM) {
            supportFragmentManager
                .beginTransaction()
                .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
                .replace(
                    noMainContainerViewId,
                    AudiosFragment.newInstance(place.safeArguments(), true)
                )
                .addToBackStack("audio-in_playlist-select")
                .commit()
        }
    }

    companion object {
        /**
         * @param accountId От чьего имени получать
         */

        fun createIntent(context: Context, accountId: Long): Intent {
            return Intent(context, AudioSelectActivity::class.java)
                .putExtra(Extra.ACCOUNT_ID, accountId)
        }
    }
}