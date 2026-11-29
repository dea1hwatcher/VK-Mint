package com.vkmint.android.domain.mappers

import com.vkmint.android.api.model.AttachmentsTokenCreator
import com.vkmint.android.api.model.interfaces.IAttachmentToken
import com.vkmint.android.model.AbsModel
import com.vkmint.android.model.Article
import com.vkmint.android.model.Audio
import com.vkmint.android.model.AudioArtist
import com.vkmint.android.model.AudioPlaylist
import com.vkmint.android.model.Call
import com.vkmint.android.model.Document
import com.vkmint.android.model.Event
import com.vkmint.android.model.Geo
import com.vkmint.android.model.Graffiti
import com.vkmint.android.model.Link
import com.vkmint.android.model.Market
import com.vkmint.android.model.MarketAlbum
import com.vkmint.android.model.Narratives
import com.vkmint.android.model.NotSupported
import com.vkmint.android.model.Photo
import com.vkmint.android.model.PhotoAlbum
import com.vkmint.android.model.Poll
import com.vkmint.android.model.Post
import com.vkmint.android.model.Story
import com.vkmint.android.model.Video
import com.vkmint.android.model.WallReply

object Model2Dto {
    fun createTokens(models: Collection<AbsModel>?): List<IAttachmentToken> {
        return MapUtil.mapAll(models) { createToken(it) }
    }

    private fun createToken(model: AbsModel): IAttachmentToken {
        when (model) {
            is Document -> {
                return AttachmentsTokenCreator.ofDocument(
                    model.id,
                    model.ownerId,
                    model.accessKey
                )
            }

            is Audio -> {
                return AttachmentsTokenCreator.ofAudio(model.id, model.ownerId, model.accessKey)
            }

            is Link -> {
                return AttachmentsTokenCreator.ofLink(model.url)
            }

            is Photo -> {
                return AttachmentsTokenCreator.ofPhoto(
                    model.getObjectId(),
                    model.ownerId,
                    model.accessKey
                )
            }

            is Poll -> {
                return AttachmentsTokenCreator.ofPoll(model.id, model.ownerId)
            }

            is Post -> {
                return AttachmentsTokenCreator.ofPost(model.vkid, model.ownerId)
            }

            is Video -> {
                return AttachmentsTokenCreator.ofVideo(model.id, model.ownerId, model.accessKey)
            }

            is Article -> {
                return AttachmentsTokenCreator.ofArticle(model.id, model.ownerId, model.accessKey)
            }

            is Story -> {
                return AttachmentsTokenCreator.ofStory(model.id, model.ownerId, model.accessKey)
            }

            is Narratives -> {
                return AttachmentsTokenCreator.ofNarrative(
                    model.id,
                    model.owner_id,
                    model.accessKey
                )
            }

            is Graffiti -> {
                return AttachmentsTokenCreator.ofGraffiti(
                    model.id,
                    model.owner_id,
                    model.access_key
                )
            }

            is PhotoAlbum -> {
                return AttachmentsTokenCreator.ofPhotoAlbum(model.getObjectId(), model.ownerId)
            }

            is Call -> {
                return AttachmentsTokenCreator.ofCall(
                    model.initiator_id,
                    model.receiver_id,
                    model.state,
                    model.time
                )
            }

            is Geo -> {
                return AttachmentsTokenCreator.ofGeo(
                    model.latitude,
                    model.longitude
                )
            }

            is AudioArtist -> {
                return AttachmentsTokenCreator.ofArtist(model.id)
            }

            is WallReply -> {
                return AttachmentsTokenCreator.ofWallReply(model.getObjectId(), model.ownerId)
            }

            is NotSupported -> {
                return AttachmentsTokenCreator.ofError(model.type, model.body)
            }

            is Event -> {
                return AttachmentsTokenCreator.ofEvent(model.id, model.button_text)
            }

            is Market -> {
                return AttachmentsTokenCreator.ofMarket(model.id, model.owner_id, model.access_key)
            }

            is MarketAlbum -> {
                return AttachmentsTokenCreator.ofMarketAlbum(
                    model.id,
                    model.owner_id,
                    model.access_key
                )
            }

            is AudioPlaylist -> {
                return if (model.original_access_key
                        .isNullOrEmpty() || model.original_id == 0 || model.original_owner_id == 0L
                ) {
                    AttachmentsTokenCreator.ofAudioPlaylist(
                        model.id,
                        model.owner_id,
                        model.access_key
                    )
                } else {
                    AttachmentsTokenCreator.ofAudioPlaylist(
                        model.original_id,
                        model.original_owner_id,
                        model.original_access_key
                    )
                }
            }

            else -> throw UnsupportedOperationException("Token for class " + model.javaClass + " not supported")
        }
    }
}