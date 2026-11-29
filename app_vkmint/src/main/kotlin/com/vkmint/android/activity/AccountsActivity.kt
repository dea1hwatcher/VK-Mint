package com.vkmint.android.activity

import com.vkmint.common.activity.NoMainActivity

import android.graphics.Color
import android.os.Bundle
import com.vkmint.android.R
import com.vkmint.android.fragment.PreferencesFragment.Companion.newInstance
import com.vkmint.android.fragment.SecurityPreferencesFragment
import com.vkmint.android.fragment.accounts.AccountsFragment
import com.vkmint.android.fragment.shortcutsview.ShortcutsViewFragment
import com.vkmint.android.fragment.theme.ThemeFragment
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceProvider
import com.vkmint.android.util.Utils
import com.vkmint.common.util.toast.CustomSnackbars

class AccountsActivity : NoMainActivity(), PlaceProvider {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (savedInstanceState == null) {
            supportFragmentManager
                .beginTransaction()
                .replace(noMainContainerViewId, AccountsFragment())
                .addToBackStack("accounts")
                .commit()
        }

        Utils.applyEdgeToEdgeActivity(this)
    }

    override fun openPlace(place: Place) {
        when (place.type) {
            Place.PREFERENCES -> {
                supportFragmentManager
                    .beginTransaction()
                    .replace(noMainContainerViewId, newInstance(place.safeArguments()))
                    .addToBackStack("preferences")
                    .commit()
            }

            Place.SETTINGS_THEME -> {
                supportFragmentManager
                    .beginTransaction()
                    .replace(noMainContainerViewId, ThemeFragment())
                    .addToBackStack("preferences_themes")
                    .commit()
            }

            Place.SECURITY -> {
                supportFragmentManager
                    .beginTransaction()
                    .replace(noMainContainerViewId, SecurityPreferencesFragment())
                    .addToBackStack("security")
                    .commit()
            }

            Place.SHORTCUTS -> {
                supportFragmentManager
                    .beginTransaction()
                    .replace(noMainContainerViewId, ShortcutsViewFragment())
                    .addToBackStack("shortcuts")
                    .commit()
            }

            else -> {
                CustomSnackbars.createCustomSnackbars(findViewById(noMainContainerViewId))
                    ?.coloredSnack(R.string.not_available, Color.RED, false)?.show()
            }
        }
    }
}