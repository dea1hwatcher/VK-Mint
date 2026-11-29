package com.vkmint.android.media.music

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import com.vkmint.android.activity.MainActivity
import com.vkmint.android.util.Utils

object NotificationHelper {
    fun getAudioPlayerPendingIntent(context: Context): PendingIntent {
        val intent = Intent(context, MainActivity::class.java)
        intent.action = MainActivity.ACTION_OPEN_AUDIO_PLAYER
        return PendingIntent.getActivity(
            context,
            0,
            intent,
            Utils.makeImmutablePendingIntent(PendingIntent.FLAG_CANCEL_CURRENT)
        )
    }

    const val VKMINT_MUSIC_SERVICE = 1
}
