package com.vkmint.android.media.story

import com.vkmint.android.settings.IProxySettings

class AppStoryPlayerFactory(private val proxySettings: IProxySettings) : IStoryPlayerFactory {
    override fun createStoryPlayer(url: String, isRepeat: Boolean): IStoryPlayer {
        val config = proxySettings.activeProxy
        return ExoStoryPlayer(url, config, isRepeat)
    }
}