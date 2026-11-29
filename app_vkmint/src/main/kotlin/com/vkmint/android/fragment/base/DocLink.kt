package com.vkmint.android.fragment.base

import android.content.Context
import com.vkmint.android.R
import com.vkmint.android.db.model.AttachmentsTypes
import com.vkmint.android.model.AbsModel
import com.vkmint.android.model.AbsModelType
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
import com.vkmint.android.model.PhotoAlbum
import com.vkmint.android.model.Poll
import com.vkmint.android.model.Post
import com.vkmint.android.model.Story
import com.vkmint.android.model.WallReply
import com.vkmint.android.model.WikiPage
import com.vkmint.android.orZero
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.AppTextUtils
import com.vkmint.android.util.UnixTime
import com.vkmint.android.util.Utils

class DocLink(val attachment: AbsModel) {
    @AttachmentsTypes
    val type: Int = typeOf(attachment)
    val imageUrl: String?
        get() {
            when (type) {
                AttachmentsTypes.DOC -> {
                    val doc = attachment as Document
                    return doc.getPreviewWithSize(Settings.get().main().prefPreviewImageSize, true)
                }

                AttachmentsTypes.POST -> return (attachment as Post).authorPhoto
                AttachmentsTypes.EVENT -> return (attachment as Event).subjectPhoto
                AttachmentsTypes.WALL_REPLY -> return (attachment as WallReply).authorPhoto
                AttachmentsTypes.GRAFFITI -> return (attachment as Graffiti).url
                AttachmentsTypes.STORY -> return (attachment as Story).owner?.maxSquareAvatar
                AttachmentsTypes.NARRATIVE -> return (attachment as Narratives).cover
                AttachmentsTypes.ALBUM -> {
                    val album = attachment as PhotoAlbum
                    return album.sizes?.getUrlForSize(
                        Settings.get().main().prefPreviewImageSize,
                        true
                    )
                }

                AttachmentsTypes.MARKET_ALBUM -> {
                    val market_album = attachment as MarketAlbum
                    return market_album.photo?.sizes?.getUrlForSize(
                        Settings.get().main().prefPreviewImageSize, true
                    )
                }

                AttachmentsTypes.ARTIST -> return (attachment as AudioArtist).getMaxPhoto()
                AttachmentsTypes.MARKET -> return (attachment as Market).thumb_photo
                AttachmentsTypes.AUDIO_PLAYLIST -> return (attachment as AudioPlaylist).thumb_image
                AttachmentsTypes.LINK -> {
                    val link = attachment as Link
                    if (link.photo == null && link.previewPhoto != null) return link.previewPhoto
                    if (link.photo != null && link.photo?.sizes != null) {
                        val sizes = link.photo?.sizes
                        return sizes?.getUrlForSize(
                            Settings.get().main().prefPreviewImageSize,
                            false
                        )
                    }
                    return null
                }
            }
            return null
        }

    fun getTitle(context: Context): String? {
        var title: String?
        when (type) {
            AttachmentsTypes.DOC -> return (attachment as Document).title
            AttachmentsTypes.POST -> return (attachment as Post).authorName
            AttachmentsTypes.EVENT -> return (attachment as Event).subjectName
            AttachmentsTypes.WALL_REPLY -> return (attachment as WallReply).authorName
            AttachmentsTypes.AUDIO_PLAYLIST -> return (attachment as AudioPlaylist).title
            AttachmentsTypes.ALBUM -> return (attachment as PhotoAlbum).title
            AttachmentsTypes.MARKET -> return (attachment as Market).title
            AttachmentsTypes.ARTIST -> return (attachment as AudioArtist).name
            AttachmentsTypes.MARKET_ALBUM -> return (attachment as MarketAlbum).title
            AttachmentsTypes.LINK -> {
                title = (attachment as Link).title
                if (title.isNullOrEmpty()) {
                    title = "[" + context.getString(R.string.attachment_link)
                        .lowercase(Utils.appLocale) + "]"
                }
                return title
            }

            AttachmentsTypes.NOT_SUPPORTED -> return context.getString(R.string.not_yet_implemented_message)
            AttachmentsTypes.POLL -> {
                val poll = attachment as Poll
                return context.getString(if (poll.isAnonymous) R.string.anonymous_poll else R.string.open_poll)
            }

            AttachmentsTypes.STORY -> return (attachment as Story).owner?.fullName
            AttachmentsTypes.NARRATIVE -> return (attachment as Narratives).title
            AttachmentsTypes.WIKI_PAGE -> return context.getString(R.string.wiki_page)
            AttachmentsTypes.CALL -> {
                val initiator = (attachment as Call).initiator_id
                return if (initiator == Settings.get()
                        .accounts().current
                ) context.getString(R.string.input_call) else context.getString(R.string.output_call)
            }

            AttachmentsTypes.GEO -> {
                return (attachment as Geo).title
            }
        }
        return null
    }

    fun getExt(context: Context): String? {
        return when (type) {
            AttachmentsTypes.DOC -> (attachment as Document).ext
            AttachmentsTypes.POST, AttachmentsTypes.WALL_REPLY -> null
            AttachmentsTypes.LINK -> URL
            AttachmentsTypes.WIKI_PAGE -> W
            AttachmentsTypes.STORY -> context.getString(R.string.story)
            AttachmentsTypes.NARRATIVE -> context.getString(R.string.narratives)
            AttachmentsTypes.AUDIO_PLAYLIST -> context.getString(R.string.playlist)
            else -> null
        }
    }

    fun getSecondaryText(context: Context): String? {
        when (type) {
            AttachmentsTypes.DOC -> return AppTextUtils.getSizeString(
                (attachment as Document).size
            )

            AttachmentsTypes.NOT_SUPPORTED -> {
                val ns = attachment as NotSupported
                return ns.type + ": " + ns.body
            }

            AttachmentsTypes.POST -> {
                val post = attachment as Post
                return when {
                    post.hasText() -> post.text
                    post.hasAttachments() -> ""
                    else -> context.getString(
                        R.string.wall_post_view
                    )
                }
            }

            AttachmentsTypes.EVENT -> {
                val event = attachment as Event
                return Utils.firstNonEmptyString(
                    event.button_text,
                    " "
                ) + ", " + Utils.firstNonEmptyString(event.text)
            }

            AttachmentsTypes.WALL_REPLY -> {
                val comment = attachment as WallReply
                return comment.text
            }

            AttachmentsTypes.LINK -> return (attachment as Link).url
            AttachmentsTypes.ALBUM -> return Utils.firstNonEmptyString(
                (attachment as PhotoAlbum).description,
                " "
            ) +
                    " " + context.getString(R.string.photos_count, attachment.size)

            AttachmentsTypes.POLL -> return (attachment as Poll).question
            AttachmentsTypes.WIKI_PAGE -> return (attachment as WikiPage).title
            AttachmentsTypes.CALL -> return (attachment as Call).getLocalizedState(context)
            AttachmentsTypes.MARKET -> return (attachment as Market).price + ", " + AppTextUtils.reduceStringForPost(
                Utils.firstNonEmptyString(
                    attachment.description, " "
                )
            )

            AttachmentsTypes.MARKET_ALBUM -> return context.getString(
                R.string.markets_count,
                (attachment as MarketAlbum).count
            )

            AttachmentsTypes.AUDIO_PLAYLIST -> return Utils.firstNonEmptyString(
                (attachment as AudioPlaylist).artist_name,
                " "
            ) + " " +
                    attachment.count + " " + context.getString(R.string.audios_pattern_count)

            AttachmentsTypes.STORY -> {
                val item = attachment as Story
                return if (item.expires <= 0) null else {
                    if (item.isIs_expired) {
                        context.getString(R.string.is_expired)
                    } else {
                        val exp = (item.expires - UnixTime.now()) / 3600
                        context.getString(
                            R.string.expires,
                            exp.toString(),
                            context.getString(
                                Utils.declOfNum(
                                    exp,
                                    intArrayOf(R.string.hour, R.string.hour_sec, R.string.hours)
                                )
                            )
                        )
                    }
                }
            }

            AttachmentsTypes.NARRATIVE -> {
                return (attachment as Narratives).stories?.size.orZero()
                    .toString() + " " + context.getString(R.string.stories)
            }

            AttachmentsTypes.GEO -> {
                val geo = attachment as Geo
                return geo.latitude.orEmpty() + " " + geo.longitude.orEmpty() + "\r\n" + geo.address.orEmpty()
            }
        }
        return null
    }

    companion object {
        private const val URL = "URL"
        private const val W = "WIKI"

        @AttachmentsTypes
        internal fun typeOf(model: AbsModel): Int {
            when (model.getModelType()) {
                AbsModelType.MODEL_DOCUMENT -> {
                    return AttachmentsTypes.DOC
                }

                AbsModelType.MODEL_POST -> {
                    return AttachmentsTypes.POST
                }

                AbsModelType.MODEL_LINK -> {
                    return AttachmentsTypes.LINK
                }

                AbsModelType.MODEL_POLL -> {
                    return AttachmentsTypes.POLL
                }

                AbsModelType.MODEL_WIKI_PAGE -> {
                    return AttachmentsTypes.WIKI_PAGE
                }

                AbsModelType.MODEL_STORY -> {
                    return AttachmentsTypes.STORY
                }

                AbsModelType.MODEL_NARRATIVE -> {
                    return AttachmentsTypes.NARRATIVE
                }

                AbsModelType.MODEL_CALL -> {
                    return AttachmentsTypes.CALL
                }

                AbsModelType.MODEL_GEO -> {
                    return AttachmentsTypes.GEO
                }

                AbsModelType.MODEL_AUDIO_ARTIST -> {
                    return AttachmentsTypes.ARTIST
                }

                AbsModelType.MODEL_WALL_REPLY -> {
                    return AttachmentsTypes.WALL_REPLY
                }

                AbsModelType.MODEL_AUDIO_PLAYLIST -> {
                    return AttachmentsTypes.AUDIO_PLAYLIST
                }

                AbsModelType.MODEL_GRAFFITI -> {
                    return AttachmentsTypes.GRAFFITI
                }

                AbsModelType.MODEL_PHOTO_ALBUM -> {
                    return AttachmentsTypes.ALBUM
                }

                AbsModelType.MODEL_NOT_SUPPORTED -> {
                    return AttachmentsTypes.NOT_SUPPORTED
                }

                AbsModelType.MODEL_EVENT -> {
                    return AttachmentsTypes.EVENT
                }

                AbsModelType.MODEL_MARKET -> {
                    return AttachmentsTypes.MARKET
                }

                AbsModelType.MODEL_MARKET_ALBUM -> {
                    return AttachmentsTypes.MARKET_ALBUM
                }

                else -> throw IllegalArgumentException()
            }
        }
    }

}