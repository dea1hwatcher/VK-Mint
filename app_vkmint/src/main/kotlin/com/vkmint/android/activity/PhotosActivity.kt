package com.vkmint.android.activity

import com.vkmint.common.activity.NoMainActivity

import android.os.Bundle
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.fragment.photos.localimagealbums.LocalImageAlbumsFragment
import com.vkmint.android.fragment.photos.localphotos.LocalPhotosFragment
import com.vkmint.common.getParcelableCompat
import com.vkmint.android.model.LocalImageAlbum
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceProvider
import com.vkmint.android.util.Utils

class PhotosActivity : NoMainActivity(), PlaceProvider {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            attachAlbumsFragment()
        }

        Utils.applyEdgeToEdgeActivity(this)
    }

    private fun attachAlbumsFragment() {
        val ignoredFragment = LocalImageAlbumsFragment()
        ignoredFragment.arguments = intent.extras
        supportFragmentManager
            .beginTransaction()
            .setCustomAnimations(R.anim.fragment_enter, R.anim.fragment_exit)
            .replace(noMainContainerViewId, ignoredFragment)
            .addToBackStack(null)
            .commit()
    }

    override fun openPlace(place: Place) {
        if (place.type == Place.LOCAL_IMAGE_ALBUM) {
            val maxSelectionCount = intent.getIntExtra(EXTRA_MAX_SELECTION_COUNT, 10)
            val album: LocalImageAlbum? = place.safeArguments().getParcelableCompat(Extra.ALBUM)
            val localPhotosFragment =
                LocalPhotosFragment.newInstance(maxSelectionCount, album, false)
            supportFragmentManager
                .beginTransaction()
                .setCustomAnimations(R.anim.fragment_enter_pop, R.anim.fragment_exit_pop)
                .replace(noMainContainerViewId, localPhotosFragment)
                .addToBackStack("photos")
                .commit()
        } else if (place.type == Place.SINGLE_PHOTO) {
            place.launchActivityForResult(
                this,
                SinglePhotoActivity.newInstance(this, place.safeArguments())
            )
        }
    }

    companion object {
        const val EXTRA_MAX_SELECTION_COUNT = "max_selection_count"
    }
}