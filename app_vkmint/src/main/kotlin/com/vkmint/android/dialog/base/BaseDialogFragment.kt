package com.vkmint.android.dialog.base

import androidx.fragment.app.DialogFragment
import com.vkmint.android.util.ViewUtils.keyboardHide

abstract class BaseDialogFragment : DialogFragment() {
    override fun onDestroy() {
        super.onDestroy()
        keyboardHide(requireActivity())
    }
}