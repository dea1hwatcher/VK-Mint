package com.vkmint.android.activity

import com.vkmint.common.activity.NoMainActivity

import android.content.Context
import android.content.Intent
import android.os.Bundle
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.fragment.DualTabPhotosFragment
import com.vkmint.android.fragment.photos.localphotos.LocalPhotosFragment
import com.vkmint.android.fragment.photos.vkphotos.IVKPhotosView
import com.vkmint.android.fragment.photos.vkphotos.VKPhotosFragment
import com.vkmint.common.getParcelableCompat
import com.vkmint.common.getParcelableExtraCompat
import com.vkmint.android.model.LocalImageAlbum
import com.vkmint.android.model.selection.Sources
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceProvider
import com.vkmint.android.util.Utils

class DualTabPhotoActivity : NoMainActivity(), PlaceProvider {
    private var mMaxSelectionCount = 0
    private var mSources: Sources? = null
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            mMaxSelectionCount = intent.getIntExtra(Extra.MAX_COUNT, 10)
            mSources = intent.getParcelableExtraCompat(Extra.SOURCES)
            attachStartFragment()
        } else {
            mMaxSelectionCount = savedInstanceState.getInt("mMaxSelectionCount")
            mSources = savedInstanceState.getParcelableCompat("mSources")
        }
        Utils.applyEdgeToEdgeActivity(this)
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("mMaxSelectionCount", mMaxSelectionCount)
        outState.putParcelable("mSources", mSources)
    }

    private fun attachStartFragment() {
        val fragment = DualTabPhotosFragment.newInstance(mSources)
        supportFragmentManager
            .beginTransaction()
            .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
            .replace(noMainContainerViewId, fragment)
            .addToBackStack("dual-tab-photos")
            .commit()
    }

    override fun openPlace(place: Place) {
        val args = place.safeArguments()
        when (place.type) {
            Place.VK_PHOTO_ALBUM -> {
                val albumId = args.getInt(Extra.ALBUM_ID)
                val accountId = args.getLong(Extra.ACCOUNT_ID)
                val ownerId = args.getLong(Extra.OWNER_ID)
                val fragment = VKPhotosFragment.newInstance(
                    accountId,
                    ownerId,
                    albumId,
                    IVKPhotosView.ACTION_SELECT_PHOTOS
                )
                supportFragmentManager
                    .beginTransaction()
                    .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
                    .replace(noMainContainerViewId, fragment)
                    .addToBackStack("vk-album-photos")
                    .commit()
            }

            Place.VK_INTERNAL_PLAYER -> {
                val videoActivity = VideoPlayerActivity.newInstance(this, args)
                place.launchActivityForResult(
                    this,
                    videoActivity
                )
            }

            Place.SINGLE_PHOTO -> {
                place.launchActivityForResult(this, SinglePhotoActivity.newInstance(this, args))
            }

            Place.LOCAL_IMAGE_ALBUM -> {
                val album: LocalImageAlbum? = args.getParcelableCompat(Extra.ALBUM)
                val localPhotosFragment =
                    LocalPhotosFragment.newInstance(mMaxSelectionCount, album, false)
                supportFragmentManager
                    .beginTransaction()
                    .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
                    .replace(noMainContainerViewId, localPhotosFragment)
                    .addToBackStack("local-album-photos")
                    .commit()
            }
        }
    }

    companion object {

        fun createIntent(context: Context, maxSelectionCount: Int, sources: Sources): Intent {
            return Intent(context, DualTabPhotoActivity::class.java)
                .putExtra(Extra.MAX_COUNT, maxSelectionCount)
                .putExtra(Extra.SOURCES, sources)
        }
    }
}