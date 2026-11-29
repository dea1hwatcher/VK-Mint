package com.vkmint.android.view.media

import android.content.Context
import android.util.AttributeSet
import android.view.View
import androidx.appcompat.widget.AppCompatImageButton
import com.vkmint.android.R
import com.vkmint.android.media.music.MusicPlaybackController
import com.vkmint.android.media.music.MusicPlaybackService

class ShuffleButton(context: Context, attrs: AttributeSet?) : AppCompatImageButton(
    context, attrs
), View.OnClickListener {
    override fun onClick(v: View) {
        MusicPlaybackController.cycleShuffle()
        updateShuffleState()
    }

    fun updateShuffleState() {
        when (MusicPlaybackController.shuffleMode) {
            MusicPlaybackService.SHUFFLE -> setImageResource(com.vkmint.common.R.drawable.shuffle)
            MusicPlaybackService.SHUFFLE_NONE -> setImageResource(com.vkmint.common.R.drawable.shuffle_disabled)
            else -> {}
        }
    }

    init {
        setOnClickListener(this)
    }
}
