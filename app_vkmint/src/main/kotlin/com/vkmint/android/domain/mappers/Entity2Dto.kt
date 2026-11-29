package com.vkmint.android.domain.mappers

import com.vkmint.android.api.model.AttachmentsTokenCreator
import com.vkmint.android.api.model.interfaces.IAttachmentToken
import com.vkmint.android.db.model.entity.ArticleDboEntity
import com.vkmint.android.db.model.entity.AudioArtistDboEntity
import com.vkmint.android.db.model.entity.AudioDboEntity
import com.vkmint.android.db.model.entity.AudioPlaylistDboEntity
import com.vkmint.android.db.model.entity.CallDboEntity
import com.vkmint.android.db.model.entity.DboEntity
import com.vkmint.android.db.model.entity.DocumentDboEntity
import com.vkmint.android.db.model.entity.EventDboEntity
import com.vkmint.android.db.model.entity.GeoDboEntity
import com.vkmint.android.db.model.entity.GraffitiDboEntity
import com.vkmint.android.db.model.entity.LinkDboEntity
import com.vkmint.android.db.model.entity.MarketAlbumDboEntity
import com.vkmint.android.db.model.entity.MarketDboEntity
import com.vkmint.android.db.model.entity.NarrativesDboEntity
import com.vkmint.android.db.model.entity.NotSupportedDboEntity
import com.vkmint.android.db.model.entity.PhotoAlbumDboEntity
import com.vkmint.android.db.model.entity.PhotoDboEntity
import com.vkmint.android.db.model.entity.PollDboEntity
import com.vkmint.android.db.model.entity.PostDboEntity
import com.vkmint.android.db.model.entity.StoryDboEntity
import com.vkmint.android.db.model.entity.VideoDboEntity
import com.vkmint.android.db.model.entity.WallReplyDboEntity

object Entity2Dto {
    fun createToken(dboEntity: DboEntity?): IAttachmentToken {
        when (dboEntity) {
            is DocumentDboEntity -> {
                return AttachmentsTokenCreator.ofDocument(
                    dboEntity.id,
                    dboEntity.ownerId,
                    dboEntity.accessKey
                )
            }

            is AudioDboEntity -> {
                return AttachmentsTokenCreator.ofAudio(
                    dboEntity.id,
                    dboEntity.ownerId,
                    dboEntity.accessKey
                )
            }

            is LinkDboEntity -> {
                return AttachmentsTokenCreator.ofLink(dboEntity.url)
            }

            is ArticleDboEntity -> {
                return AttachmentsTokenCreator.ofArticle(
                    dboEntity.id,
                    dboEntity.ownerId,
                    dboEntity.accessKey
                )
            }

            is StoryDboEntity -> {
                return AttachmentsTokenCreator.ofStory(
                    dboEntity.id,
                    dboEntity.ownerId,
                    dboEntity.accessKey
                )
            }

            is NarrativesDboEntity -> {
                return AttachmentsTokenCreator.ofNarrative(
                    dboEntity.id,
                    dboEntity.owner_id,
                    dboEntity.accessKey
                )
            }

            is PhotoAlbumDboEntity -> {
                return AttachmentsTokenCreator.ofPhotoAlbum(dboEntity.id, dboEntity.ownerId)
            }

            is GraffitiDboEntity -> {
                return AttachmentsTokenCreator.ofGraffiti(
                    dboEntity.id,
                    dboEntity.owner_id,
                    dboEntity.access_key
                )
            }

            is CallDboEntity -> {
                return AttachmentsTokenCreator.ofCall(
                    dboEntity.initiator_id,
                    dboEntity.receiver_id,
                    dboEntity.state,
                    dboEntity.time
                )
            }

            is GeoDboEntity -> {
                return AttachmentsTokenCreator.ofGeo(
                    dboEntity.latitude,
                    dboEntity.longitude
                )
            }

            is AudioArtistDboEntity -> {
                return AttachmentsTokenCreator.ofArtist(dboEntity.id)
            }

            is WallReplyDboEntity -> {
                return AttachmentsTokenCreator.ofWallReply(dboEntity.id, dboEntity.ownerId)
            }

            is NotSupportedDboEntity -> {
                return AttachmentsTokenCreator.ofError(dboEntity.type ?: "error", dboEntity.body)
            }

            is EventDboEntity -> {
                return AttachmentsTokenCreator.ofEvent(dboEntity.id, dboEntity.button_text)
            }

            is MarketDboEntity -> {
                return AttachmentsTokenCreator.ofMarket(
                    dboEntity.id,
                    dboEntity.owner_id,
                    dboEntity.access_key
                )
            }

            is MarketAlbumDboEntity -> {
                return AttachmentsTokenCreator.ofMarketAlbum(
                    dboEntity.id,
                    dboEntity.owner_id,
                    dboEntity.access_key
                )
            }

            is AudioPlaylistDboEntity -> {
                return if (dboEntity.original_access_key.isNullOrEmpty() || dboEntity.original_id == 0 || dboEntity.original_owner_id == 0L) {
                    AttachmentsTokenCreator.ofAudioPlaylist(
                        dboEntity.id,
                        dboEntity.ownerId,
                        dboEntity.access_key
                    )
                } else {
                    AttachmentsTokenCreator.ofAudioPlaylist(
                        dboEntity.original_id,
                        dboEntity.original_owner_id,
                        dboEntity.original_access_key
                    )
                }
            }

            is PhotoDboEntity -> {
                return AttachmentsTokenCreator.ofPhoto(
                    dboEntity.id,
                    dboEntity.ownerId,
                    dboEntity.accessKey
                )
            }

            is PollDboEntity -> {
                return AttachmentsTokenCreator.ofPoll(dboEntity.id, dboEntity.ownerId)
            }

            is PostDboEntity -> {
                return AttachmentsTokenCreator.ofPost(dboEntity.id, dboEntity.ownerId)
            }

            is VideoDboEntity -> {
                return AttachmentsTokenCreator.ofVideo(
                    dboEntity.id,
                    dboEntity.ownerId,
                    dboEntity.accessKey
                )
            }

            else -> throw UnsupportedOperationException("Token for class " + dboEntity?.javaClass + " not supported")
        }
    }
}