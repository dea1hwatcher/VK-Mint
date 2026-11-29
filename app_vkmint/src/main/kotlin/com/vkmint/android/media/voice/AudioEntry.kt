package com.vkmint.android.media.voice

import com.vkmint.android.model.VoiceMessage

class AudioEntry(val id: Int, val audio: VoiceMessage) {
    override fun equals(other: Any?): Boolean {
        return other is AudioEntry && id == other.id
    }

    override fun hashCode(): Int {
        return id
    }
}