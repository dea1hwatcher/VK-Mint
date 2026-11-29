package com.vkmint.android.fragment.search.videosearch

import android.os.Bundle
import com.vkmint.android.domain.InteractorFactory
import com.vkmint.android.domain.interfaces.IVideosInteractor
import com.vkmint.android.fragment.search.abssearch.AbsSearchPresenter
import com.vkmint.android.fragment.search.criteria.VideoSearchCriteria
import com.vkmint.android.fragment.search.nextfrom.IntNextFrom
import com.vkmint.android.fragment.videos.IVideosListView
import com.vkmint.android.getParcelableCompat
import com.vkmint.android.model.Video
import com.vkmint.android.settings.Settings
import com.vkmint.android.trimmedNonNullNoEmpty
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VideosSearchPresenter(
    accountId: Long,
    criteria: VideoSearchCriteria?,
    private val action: String?,
    savedInstanceState: Bundle?
) : AbsSearchPresenter<IVideosSearchView, VideoSearchCriteria, Video, IntNextFrom>(
    accountId,
    criteria,
    savedInstanceState
) {
    private val videosInteractor: IVideosInteractor = InteractorFactory.video
    override val initialNextFrom: IntNextFrom
        get() = IntNextFrom(0)

    override fun readParcelSaved(savedInstanceState: Bundle, key: String): VideoSearchCriteria? {
        return savedInstanceState.getParcelableCompat(key)
    }

    override fun isAtLast(startFrom: IntNextFrom): Boolean {
        return startFrom.offset == 0
    }

    override fun doSearch(
        accountId: Long,
        criteria: VideoSearchCriteria,
        startFrom: IntNextFrom
    ): Flow<Pair<List<Video>, IntNextFrom>> {
        val offset = startFrom.offset
        val nextFrom = IntNextFrom(offset + 50)
        return videosInteractor.search(accountId, criteria, 50, offset)
            .map { videos -> Pair(videos, nextFrom) }
    }

    override fun instantiateEmptyCriteria(): VideoSearchCriteria {
        return VideoSearchCriteria("", false, null)
    }

    override fun canSearch(criteria: VideoSearchCriteria?): Boolean {
        return criteria?.query.trimmedNonNullNoEmpty()
    }

    fun fireVideoClicked(apiVideo: Video) {
        if (IVideosListView.ACTION_SELECT.equals(action, ignoreCase = true)) {
            view?.returnSelectionToParent(
                apiVideo
            )
        } else {
            if (Settings.get().main().isDo_auto_play_video) {
                view?.playVideo(accountId, apiVideo)
            } else {
                view?.openVideo(accountId, apiVideo)
            }
        }
    }
}