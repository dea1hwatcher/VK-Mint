package com.vkmint.android.fragment.search.videosearch

import com.vkmint.android.fragment.search.abssearch.IBaseSearchView
import com.vkmint.android.model.Video

interface IVideosSearchView : IBaseSearchView<Video> {
    fun returnSelectionToParent(video: Video)
}