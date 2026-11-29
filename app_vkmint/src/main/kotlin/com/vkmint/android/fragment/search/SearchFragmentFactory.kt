package com.vkmint.android.fragment.search

import android.os.Bundle
import androidx.fragment.app.Fragment
import com.vkmint.android.Extra
import com.vkmint.android.fragment.search.artistsearch.ArtistSearchFragment.Companion.newInstance
import com.vkmint.android.fragment.search.audioplaylistsearch.AudioPlaylistSearchFragment.Companion.newInstance
import com.vkmint.android.fragment.search.audiossearch.AudiosSearchFragment.Companion.newInstance
import com.vkmint.android.fragment.search.audiossearch.AudiosSearchFragment.Companion.newInstanceSelect
import com.vkmint.android.fragment.search.communitiessearch.CommunitiesSearchFragment
import com.vkmint.android.fragment.search.criteria.ArtistSearchCriteria
import com.vkmint.android.fragment.search.criteria.AudioPlaylistSearchCriteria
import com.vkmint.android.fragment.search.criteria.AudioSearchCriteria
import com.vkmint.android.fragment.search.criteria.BaseSearchCriteria
import com.vkmint.android.fragment.search.criteria.DialogsSearchCriteria
import com.vkmint.android.fragment.search.criteria.DocumentSearchCriteria
import com.vkmint.android.fragment.search.criteria.GroupSearchCriteria
import com.vkmint.android.fragment.search.criteria.MessageSearchCriteria
import com.vkmint.android.fragment.search.criteria.NewsFeedCriteria
import com.vkmint.android.fragment.search.criteria.PeopleSearchCriteria
import com.vkmint.android.fragment.search.criteria.PhotoSearchCriteria
import com.vkmint.android.fragment.search.criteria.VideoSearchCriteria
import com.vkmint.android.fragment.search.criteria.WallSearchCriteria
import com.vkmint.android.fragment.search.dialogssearch.DialogsSearchFragment.Companion.newInstance
import com.vkmint.android.fragment.search.docssearch.DocsSearchFragment.Companion.newInstance
import com.vkmint.android.fragment.search.messagessearch.MessagesSearchFragment.Companion.newInstance
import com.vkmint.android.fragment.search.newsfeedsearch.NewsFeedSearchFragment.Companion.newInstance
import com.vkmint.android.fragment.search.peoplesearch.PeopleSearchFragment.Companion.newInstance
import com.vkmint.android.fragment.search.photosearch.PhotoSearchFragment.Companion.newInstance
import com.vkmint.android.fragment.search.videosearch.VideoSearchFragment
import com.vkmint.android.fragment.search.wallsearch.WallSearchFragment
import com.vkmint.android.getParcelableCompat

object SearchFragmentFactory {
    fun buildArgs(
        accountId: Long,
        @SearchContentType contentType: Int,
        criteria: BaseSearchCriteria?,
        hideToolbar: Boolean
    ): Bundle {
        val args = Bundle()
        args.putInt(Extra.TYPE, contentType)
        args.putLong(Extra.ACCOUNT_ID, accountId)
        args.putParcelable(Extra.CRITERIA, criteria)
        args.putBoolean(Extra.IN_TABS_CONTAINER, hideToolbar)
        return args
    }

    fun create(args: Bundle?): Fragment {
        if (args == null) {
            throw UnsupportedOperationException()
        }
        return create(
            args.getLong(Extra.ACCOUNT_ID),
            args.getInt(Extra.TYPE),
            args.getParcelableCompat(Extra.CRITERIA),
            args.getBoolean(Extra.IN_TABS_CONTAINER)
        )
    }

    fun create(
        accountId: Long,
        @SearchContentType type: Int,
        criteria: BaseSearchCriteria? = null,
        hideToolbar: Boolean = true
    ): Fragment {
        return when (type) {
            SearchContentType.PEOPLE -> newInstance(
                accountId,
                criteria as? PeopleSearchCriteria,
                hideToolbar
            )

            SearchContentType.COMMUNITIES -> CommunitiesSearchFragment.newInstance(
                accountId,
                criteria as? GroupSearchCriteria,
                hideToolbar
            )

            SearchContentType.VIDEOS -> VideoSearchFragment.newInstance(
                accountId,
                criteria as? VideoSearchCriteria,
                hideToolbar
            )

            SearchContentType.AUDIOS -> newInstance(
                accountId,
                criteria as? AudioSearchCriteria,
                hideToolbar
            )

            SearchContentType.ARTISTS -> newInstance(
                accountId,
                criteria as? ArtistSearchCriteria,
                hideToolbar
            )

            SearchContentType.AUDIOS_SELECT -> newInstanceSelect(
                accountId,
                criteria as? AudioSearchCriteria,
                hideToolbar
            )

            SearchContentType.AUDIO_PLAYLISTS -> newInstance(
                accountId,
                criteria as? AudioPlaylistSearchCriteria,
                hideToolbar
            )

            SearchContentType.DOCUMENTS -> newInstance(
                accountId,
                criteria as? DocumentSearchCriteria,
                hideToolbar
            )

            SearchContentType.NEWS -> newInstance(
                accountId,
                criteria as? NewsFeedCriteria,
                hideToolbar
            )

            SearchContentType.MESSAGES -> newInstance(
                accountId,
                criteria as? MessageSearchCriteria,
                hideToolbar
            )

            SearchContentType.WALL -> WallSearchFragment.newInstance(
                accountId,
                criteria as? WallSearchCriteria,
                hideToolbar
            )

            SearchContentType.DIALOGS -> newInstance(
                accountId,
                criteria as? DialogsSearchCriteria,
                hideToolbar
            )

            SearchContentType.PHOTOS -> newInstance(
                accountId,
                criteria as? PhotoSearchCriteria,
                hideToolbar
            )

            else -> throw UnsupportedOperationException()
        }
    }
}