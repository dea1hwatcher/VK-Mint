package com.vkmint.android.domain

import com.vkmint.android.Includes.blacklistRepository
import com.vkmint.android.Includes.networkInterfaces
import com.vkmint.android.Includes.settings
import com.vkmint.android.Includes.stores
import com.vkmint.android.domain.Repository.owners
import com.vkmint.android.domain.impl.AccountsInteractor
import com.vkmint.android.domain.impl.AudioInteractor
import com.vkmint.android.domain.impl.BoardInteractor
import com.vkmint.android.domain.impl.CommunitiesInteractor
import com.vkmint.android.domain.impl.DatabaseInteractor
import com.vkmint.android.domain.impl.DocsInteractor
import com.vkmint.android.domain.impl.FaveInteractor
import com.vkmint.android.domain.impl.FeedInteractor
import com.vkmint.android.domain.impl.FeedbackInteractor
import com.vkmint.android.domain.impl.GroupSettingsInteractor
import com.vkmint.android.domain.impl.LikesInteractor
import com.vkmint.android.domain.impl.LocalServerInteractor
import com.vkmint.android.domain.impl.PhotosInteractor
import com.vkmint.android.domain.impl.PollInteractor
import com.vkmint.android.domain.impl.RelationshipInteractor
import com.vkmint.android.domain.impl.StickersInteractor
import com.vkmint.android.domain.impl.StoriesShortVideosInteractor
import com.vkmint.android.domain.impl.UtilsInteractor
import com.vkmint.android.domain.impl.VideosInteractor
import com.vkmint.android.domain.interfaces.IAccountsInteractor
import com.vkmint.android.domain.interfaces.IAudioInteractor
import com.vkmint.android.domain.interfaces.IBoardInteractor
import com.vkmint.android.domain.interfaces.ICommunitiesInteractor
import com.vkmint.android.domain.interfaces.IDatabaseInteractor
import com.vkmint.android.domain.interfaces.IDocsInteractor
import com.vkmint.android.domain.interfaces.IFaveInteractor
import com.vkmint.android.domain.interfaces.IFeedInteractor
import com.vkmint.android.domain.interfaces.IFeedbackInteractor
import com.vkmint.android.domain.interfaces.IGroupSettingsInteractor
import com.vkmint.android.domain.interfaces.ILikesInteractor
import com.vkmint.android.domain.interfaces.ILocalServerInteractor
import com.vkmint.android.domain.interfaces.IPhotosInteractor
import com.vkmint.android.domain.interfaces.IPollInteractor
import com.vkmint.android.domain.interfaces.IRelationshipInteractor
import com.vkmint.android.domain.interfaces.IStickersInteractor
import com.vkmint.android.domain.interfaces.IStoriesShortVideosInteractor
import com.vkmint.android.domain.interfaces.IUtilsInteractor
import com.vkmint.android.domain.interfaces.IVideosInteractor
import com.vkmint.android.settings.Settings

object InteractorFactory {
    val sticker: IStickersInteractor by lazy {
        StickersInteractor(networkInterfaces, stores.stickers())
    }

    val poll: IPollInteractor by lazy {
        PollInteractor(networkInterfaces)
    }

    val doc: IDocsInteractor by lazy {
        DocsInteractor(networkInterfaces, stores.docs())
    }

    val like: ILikesInteractor by lazy {
        LikesInteractor(networkInterfaces)
    }

    val feedback: IFeedbackInteractor by lazy {
        FeedbackInteractor(stores, networkInterfaces, owners)
    }

    val database: IDatabaseInteractor by lazy {
        DatabaseInteractor(stores.database(), networkInterfaces)
    }

    val community: ICommunitiesInteractor by lazy {
        CommunitiesInteractor(networkInterfaces, stores)
    }

    val board: IBoardInteractor by lazy {
        BoardInteractor(networkInterfaces, stores, owners)
    }

    val utils: IUtilsInteractor by lazy {
        UtilsInteractor(networkInterfaces, stores, owners)
    }

    val relationship: IRelationshipInteractor by lazy {
        RelationshipInteractor(stores, networkInterfaces)
    }

    val feed: IFeedInteractor by lazy {
        FeedInteractor(networkInterfaces, stores, Settings.get().main(), owners)
    }

    val groupSettings: IGroupSettingsInteractor by lazy {
        GroupSettingsInteractor(networkInterfaces, stores.owners(), owners)
    }

    val video: IVideosInteractor by lazy {
        VideosInteractor(networkInterfaces, stores)
    }

    val account: IAccountsInteractor by lazy {
        AccountsInteractor(
            networkInterfaces,
            settings.accounts(),
            blacklistRepository,
            owners
        )
    }

    val photo: IPhotosInteractor by lazy {
        PhotosInteractor(networkInterfaces, stores)
    }

    val fave: IFaveInteractor by lazy {
        FaveInteractor(networkInterfaces, stores, owners)
    }

    val localServer: ILocalServerInteractor by lazy {
        LocalServerInteractor(networkInterfaces)
    }

    val audio: IAudioInteractor by lazy {
        AudioInteractor(networkInterfaces)
    }

    val story: IStoriesShortVideosInteractor by lazy {
        StoriesShortVideosInteractor(networkInterfaces, owners)
    }
}