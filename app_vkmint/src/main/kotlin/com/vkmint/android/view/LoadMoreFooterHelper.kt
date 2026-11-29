package com.vkmint.android.view

import android.view.View
import com.google.android.material.button.MaterialButton
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.loadingindicator.LoadingIndicator
import com.vkmint.android.R
import com.vkmint.android.model.LoadMoreState
import com.vkmint.android.settings.CurrentTheme
import com.vkmint.android.settings.Settings
import com.vkmint.common.view.natives.animation.ThorVGLottieView

abstract class AbsLoadMoreFooterHelper {
    var state = LoadMoreState.INVISIBLE

    protected abstract val rootContainer: View?
    protected abstract val progressView: LoadingIndicator?
    protected abstract val loadMoreActionView: View?
    protected abstract val endOfListView: View?

    protected open fun onShowEndOfList() {}
    protected open fun onHideEndOfList() {}

    fun switchToState(@LoadMoreState state: Int, force: Boolean = false) {
        if (!force && this.state == state) {
            return
        }
        this.state = state
        rootContainer?.visibility =
            if (state == LoadMoreState.INVISIBLE) View.GONE else View.VISIBLE
        when (state) {
            LoadMoreState.LOADING -> {
                onHideEndOfList()
                endOfListView?.visibility = View.INVISIBLE
                loadMoreActionView?.visibility = View.INVISIBLE
                progressView?.visibility = View.VISIBLE
            }

            LoadMoreState.END_OF_LIST -> {
                endOfListView?.visibility = View.VISIBLE
                onShowEndOfList()
                loadMoreActionView?.visibility = View.INVISIBLE
                progressView?.visibility = View.INVISIBLE
            }

            LoadMoreState.CAN_LOAD_MORE -> {
                onHideEndOfList()
                endOfListView?.visibility = View.INVISIBLE
                loadMoreActionView?.visibility = View.VISIBLE
                progressView?.visibility = View.INVISIBLE
            }

            LoadMoreState.INVISIBLE -> {}
        }
    }
}

class LoadMoreFooterHelper : AbsLoadMoreFooterHelper() {
    private var callback: Callback? = null
    private var holder: Holder? = null
    private var animation_id = 0

    override val rootContainer: View?
        get() = holder?.container
    override val progressView: LoadingIndicator?
        get() = holder?.progress
    override val loadMoreActionView: View?
        get() = holder?.currentLoadMore
    override val endOfListView: View?
        get() = holder?.tvEndOfList

    override fun onHideEndOfList() {
        holder?.tvEndOfList?.setImageDrawable(null)
    }

    override fun onShowEndOfList() {
        val lottie = holder?.tvEndOfList ?: return
        lottie.setRepeat(false)
        when (animation_id) {
            0 -> {
                lottie.setRepeat(false)
                lottie.fromRes(
                    com.vkmint.common.R.raw.end_list_succes,
                    intArrayOf(
                        0xffffff, CurrentTheme.getColorControlNormal(
                            holder?.currentLoadMore?.context
                        )
                    )
                )
            }

            1 -> {
                lottie.setRepeat(false)
                lottie.fromRes(
                    com.vkmint.common.R.raw.end_list_balls,
                    intArrayOf(
                        0xffffff, CurrentTheme.getColorControlNormal(
                            holder?.currentLoadMore?.context
                        )
                    )
                )
            }

            else -> {
                lottie.setRepeat(true)
                lottie.fromRes(
                    com.vkmint.common.R.raw.end_list_wave,
                    intArrayOf(
                        0x777777, CurrentTheme.getColorPrimary(
                            holder?.currentLoadMore?.context
                        ), 0x333333, CurrentTheme.getColorSecondary(
                            holder?.currentLoadMore?.context
                        )
                    )
                )
            }
        }
        lottie.startAnimation()
    }

    fun updateLoadMoreButton(isFab: Boolean) {
        holder?.updateLoadMoreButton(isFab)
        switchToState(state, true)
    }

    interface Callback {
        fun onLoadMoreClick()
    }

    class Holder(root: View) {
        val container: View = root.findViewById(R.id.footer_load_more_root)
        val progress: LoadingIndicator = root.findViewById(R.id.footer_load_more_progress)
        val bLoadMoreButton: MaterialButton = root.findViewById(R.id.footer_load_more_run)
        val bLoadMoreFab: FloatingActionButton = root.findViewById(R.id.footer_load_more_run_fab)
        val tvEndOfList: ThorVGLottieView = root.findViewById(R.id.footer_load_more_end_of_list)

        var currentLoadMore: View = bLoadMoreButton

        fun updateLoadMoreButton(isFab: Boolean) {
            if (isFab) {
                currentLoadMore = bLoadMoreFab
                bLoadMoreButton.visibility = View.GONE
            } else {
                currentLoadMore = bLoadMoreButton
                bLoadMoreFab.visibility = View.GONE
            }
        }
    }

    companion object {
        fun createFrom(view: View?, callback: Callback?): LoadMoreFooterHelper? {
            view ?: return null
            val helper = LoadMoreFooterHelper()
            helper.animation_id = Settings.get().main().endListAnimation
            helper.holder = Holder(view)
            helper.callback = callback
            helper.holder?.bLoadMoreButton?.setOnClickListener { callback?.onLoadMoreClick() }
            helper.holder?.bLoadMoreFab?.setOnClickListener { callback?.onLoadMoreClick() }

            helper.switchToState(LoadMoreState.INVISIBLE, true)
            return helper
        }
    }
}