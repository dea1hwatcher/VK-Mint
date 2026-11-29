package com.vkmint.android.activity

import com.vkmint.common.activity.NoMainActivity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.fragment.search.SearchFragmentFactory
import com.vkmint.android.fragment.videos.IVideosListView
import com.vkmint.android.fragment.videos.VideosFragment
import com.vkmint.android.fragment.videos.VideosTabsFragment
import com.vkmint.common.getParcelableCompat
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceProvider
import com.vkmint.android.util.Utils

class VideoSelectActivity : NoMainActivity(), PlaceProvider {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            val accountId = (intent.extras ?: return).getLong(Extra.ACCOUNT_ID)
            val ownerId = (intent.extras ?: return).getLong(Extra.OWNER_ID)
            attachInitialFragment(accountId, ownerId)
        }
        Utils.applyEdgeToEdgeActivity(this)
    }

    private fun attachInitialFragment(accountId: Long, ownerId: Long) {
        val fragment =
            VideosTabsFragment.newInstance(accountId, ownerId, IVideosListView.ACTION_SELECT)
        supportFragmentManager
            .beginTransaction()
            .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
            .replace(noMainContainerViewId, fragment)
            .addToBackStack("video-tabs")
            .commit()
    }

    override fun openPlace(place: Place) {
        when (place.type) {
            Place.VIDEO_ALBUM -> {
                val fragment: Fragment = VideosFragment.newInstance(place.safeArguments())
                supportFragmentManager
                    .beginTransaction()
                    .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
                    .replace(noMainContainerViewId, fragment)
                    .addToBackStack("video-album")
                    .commit()
            }

            Place.SINGLE_SEARCH -> {
                val singleTabSearchFragment =
                    SearchFragmentFactory.create(place.safeArguments())
                supportFragmentManager
                    .beginTransaction()
                    .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
                    .replace(noMainContainerViewId, singleTabSearchFragment)
                    .addToBackStack("video-search")
                    .commit()
            }

            Place.VIDEO_PREVIEW -> {
                setResult(
                    RESULT_OK, Intent().putParcelableArrayListExtra(
                        Extra.ATTACHMENTS, Utils.singletonArrayList(
                            place.safeArguments().getParcelableCompat(
                                Extra.VIDEO
                            )
                        )
                    )
                )
                finish()
            }
        }
    }

    companion object {
        /**
         * @param accountId От чьего имени получать
         * @param ownerId   Чьи получать
         */

        fun createIntent(context: Context, accountId: Long, ownerId: Long): Intent {
            return Intent(context, VideoSelectActivity::class.java)
                .putExtra(Extra.ACCOUNT_ID, accountId)
                .putExtra(Extra.OWNER_ID, ownerId)
        }
    }
}