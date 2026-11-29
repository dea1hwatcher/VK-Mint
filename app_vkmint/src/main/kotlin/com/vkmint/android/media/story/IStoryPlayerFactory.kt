package com.vkmint.android.media.story

interface IStoryPlayerFactory {
    fun createStoryPlayer(url: String, isRepeat: Boolean): IStoryPlayer
}