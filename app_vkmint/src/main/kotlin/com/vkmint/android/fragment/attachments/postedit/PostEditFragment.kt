package com.vkmint.android.fragment.attachments.postedit

import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.MenuProvider
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.ActivityFeatures
import com.vkmint.android.fragment.attachments.abspostedit.AbsPostEditFragment
import com.vkmint.android.getParcelableCompat
import com.vkmint.android.model.Post
import com.vkmint.android.model.WallEditorAttrs
import com.vkmint.android.settings.Settings
import kotlin.math.max

class PostEditFragment : AbsPostEditFragment<PostEditPresenter, IPostEditView>(), IPostEditView,
    MenuProvider {
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val root = super.onCreateView(inflater, container, savedInstanceState)
        ViewCompat.setOnApplyWindowInsetsListener(root) { _, windowInsets ->
            val insets =
                windowInsets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.displayCutout())
            root.findViewById<View>(R.id.toolbar)?.setPadding(0, insets.top, 0, 0)
            if (!Settings.get().main().is_side_navigation) {
                val imeFixedBottom =
                    if (windowInsets.isVisible(WindowInsetsCompat.Type.ime())) max(
                        windowInsets.getInsets(
                            WindowInsetsCompat.Type.ime()
                        ).bottom, insets.bottom
                    ) else insets.bottom
                root.setPadding(0, 0, 0, imeFixedBottom)
            }
            WindowInsetsCompat.CONSUMED
        }
        return root
    }

    override fun getPresenterFactory(saveInstanceState: Bundle?): PostEditPresenter {
        val post: Post = requireArguments().getParcelableCompat(Extra.POST)!!
        val accountId = requireArguments().getLong(Extra.ACCOUNT_ID)
        val attrs: WallEditorAttrs = requireArguments().getParcelableCompat(Extra.ATTRS)!!
        return PostEditPresenter(accountId, post, attrs, saveInstanceState)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        requireActivity().addMenuProvider(this, viewLifecycleOwner)
    }

    override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
        menuInflater.inflate(R.menu.menu_attchments, menu)
    }

    override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
        if (menuItem.itemId == R.id.ready) {
            presenter?.fireReadyClick()
            return true
        }
        return false
    }

    override fun onResult() {
        presenter?.fireReadyClick()
    }

    override fun onResume() {
        super.onResume()
        ActivityFeatures.Builder()
            .begin()
            .setHideNavigationMenu(true)
            .build()
            .apply(requireActivity())
    }

    override fun closeAsSuccess() {
        requireActivity().onBackPressedDispatcher.onBackPressed()
    }

    override fun showConfirmExitDialog() {
        MaterialAlertDialogBuilder(requireActivity())
            .setTitle(R.string.confirmation)
            .setMessage(R.string.save_changes_question)
            .setPositiveButton(R.string.button_yes) { _, _ ->
                presenter?.fireExitWithSavingConfirmed()
            }
            .setNegativeButton(R.string.button_no) { _, _ ->
                presenter?.fireExitWithoutSavingClick()
            }
            .setNeutralButton(R.string.button_cancel, null)
            .show()
    }

    override fun onBackPressed(): Boolean {
        return presenter?.onBackPressed() == true
    }

    companion object {
        fun newInstance(args: Bundle?): PostEditFragment {
            val fragment = PostEditFragment()
            fragment.arguments = args
            return fragment
        }

        fun buildArgs(accountId: Long, post: Post, attrs: WallEditorAttrs): Bundle {
            val args = Bundle()
            args.putParcelable(Extra.POST, post)
            args.putParcelable(Extra.ATTRS, attrs)
            args.putLong(Extra.ACCOUNT_ID, accountId)
            return args
        }
    }
}