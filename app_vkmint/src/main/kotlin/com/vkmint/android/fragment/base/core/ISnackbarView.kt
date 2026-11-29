package com.vkmint.android.fragment.base.core

import androidx.annotation.StringRes

interface ISnackbarView {
    fun showSnackbar(@StringRes res: Int, isLong: Boolean)
}