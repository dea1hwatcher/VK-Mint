package com.vkmint.android.api.model.response

import com.vkmint.android.api.adapters.ServicePlaylistResponseDtoAdapter
import com.vkmint.android.api.model.VKApiAudioPlaylist
import kotlinx.serialization.Serializable

@Serializable(with = ServicePlaylistResponseDtoAdapter::class)
class ServicePlaylistResponse {
    var playlists: ArrayList<VKApiAudioPlaylist>? = null
}