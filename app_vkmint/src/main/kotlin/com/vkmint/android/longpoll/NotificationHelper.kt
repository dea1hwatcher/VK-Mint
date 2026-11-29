package com.vkmint.android.longpoll

import android.annotation.SuppressLint
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.Person
import androidx.core.app.RemoteInput
import androidx.core.content.pm.ShortcutInfoCompat
import androidx.core.content.pm.ShortcutManagerCompat
import androidx.core.graphics.drawable.IconCompat
import com.google.firebase.messaging.RemoteMessage
import com.vkmint.android.Constants
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.ChatActivityBubbles.Companion.forStart
import com.vkmint.android.activity.MainActivity
import com.vkmint.android.domain.Repository.messages
import com.vkmint.android.kJson
import com.vkmint.android.link.internal.OwnerLinkSpanFactory.withSpans
import com.vkmint.android.longpoll.AppNotificationChannels.chatMessageChannelId
import com.vkmint.android.longpoll.AppNotificationChannels.getChatMessageChannel
import com.vkmint.android.longpoll.AppNotificationChannels.getGroupChatMessageChannel
import com.vkmint.android.longpoll.AppNotificationChannels.getValidationMessageChannel
import com.vkmint.android.longpoll.AppNotificationChannels.groupChatMessageChannelId
import com.vkmint.android.longpoll.AppNotificationChannels.validationChannelId
import com.vkmint.android.model.Message
import com.vkmint.android.model.Owner
import com.vkmint.android.model.Peer
import com.vkmint.android.model.PeerType
import com.vkmint.android.model.PhotoSize
import com.vkmint.android.nonNullNoEmpty
import com.vkmint.android.orZero
import com.vkmint.android.place.PlaceFactory.getChatPlace
import com.vkmint.android.place.PlaceFactory.getExternalLinkPlace
import com.vkmint.android.push.ChatEntryFetcher
import com.vkmint.android.push.ChatEntryFetcher.DialogInfo
import com.vkmint.android.push.NotificationScheduler
import com.vkmint.android.service.NotificationIntentService.Companion.intentForAccountValidate
import com.vkmint.android.service.NotificationIntentService.Companion.intentForAddMessage
import com.vkmint.android.service.NotificationIntentService.Companion.intentForReadMessage
import com.vkmint.android.settings.Settings
import com.vkmint.android.settings.theme.ThemesController.toastColor
import com.vkmint.android.util.AppPerms
import com.vkmint.android.util.FileUtil
import com.vkmint.android.util.ShortcutUtils.chatOpenIntent
import com.vkmint.android.util.Utils
import com.vkmint.android.util.Utils.declOfNum
import com.vkmint.android.util.Utils.makeImmutablePendingIntent
import com.vkmint.android.util.Utils.makeMutablePendingIntent
import com.vkmint.android.util.coroutines.CoroutinesUtils.fromScopeToMain
import kotlinx.coroutines.flow.single
import kotlinx.coroutines.runBlocking
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import java.io.File

object NotificationHelper {
    private const val NOTIFICATION_VALIDATION = 61
    private const val NOTIFICATION_MESSAGE = 62
    const val NOTIFICATION_WALL_POST_ID = 63
    const val NOTIFICATION_REPLY_ID = 64
    const val NOTIFICATION_COMMENT_ID = 65
    const val NOTIFICATION_WALL_PUBLISH_ID = 66
    const val NOTIFICATION_FRIEND_ID = 67
    const val NOTIFICATION_FRIEND_ACCEPTED_ID = 68
    const val NOTIFICATION_GROUP_INVITE_ID = 69
    const val NOTIFICATION_NEW_POSTS_ID = 70
    const val NOTIFICATION_LIKE = 71
    const val NOTIFICATION_BIRTHDAY = 72
    const val NOTIFICATION_UPLOAD = 73
    const val NOTIFICATION_DOWNLOADING = 74
    const val NOTIFICATION_DOWNLOAD = 75
    const val NOTIFICATION_DOWNLOAD_MANAGER = 76
    const val NOTIFICATION_MENTION = 77
    const val NOTIFICATION_DOWNLOADING_GROUP = 78
    const val NOTIFICATION_UPLOAD_FAIL = 79
    private val bubbleLock = Any()
    private var bubbleOpened: String? = null
    private fun getBubbleOpened(): String? {
        synchronized(bubbleLock) { return bubbleOpened }
    }

    fun setBubbleOpened(accountId: Long, peerId: Long) {
        synchronized(bubbleLock) { bubbleOpened = createPeerTagFor(accountId, peerId) }
    }

    fun resetBubbleOpened(context: Context, force: Boolean) {
        synchronized(bubbleLock) {
            if (!force) {
                if (AppPerms.hasNotificationPermissionSimple(context)) {
                    getService(context).cancel(bubbleOpened, NOTIFICATION_MESSAGE)
                }
            }
            bubbleOpened = null
        }
    }

    /**
     * Отображение уведомления в statusbar о новом сообщении.
     * Этот метод сначала в отдельном потоке получает всю необходимую информацию для отображения
     *
     * @param context контекст
     */
    @SuppressLint("CheckResult")
    fun notifyNewMessage(context: Context, accountId: Long, message: Message) {
        if (Settings.get().main().isDisable_notifications) return
        ChatEntryFetcher.getRx(context, accountId, accountId)
            .fromScopeToMain(NotificationScheduler.INSTANCE, { account ->
                ChatEntryFetcher.getRx(context, accountId, message.peerId)
                    .fromScopeToMain(
                        NotificationScheduler.INSTANCE,
                        { info ->
                            if (Settings.get().main().isLoad_history_notif) {
                                messages.getPeerMessages(
                                    accountId = accountId,
                                    peerId = message.peerId,
                                    count = 10,
                                    offset = 1,
                                    startCmId = null,
                                    excludeStartMessage = false,
                                    cacheData = false,
                                    rev = false
                                )
                                    .fromScopeToMain(
                                        NotificationScheduler.INSTANCE,
                                        {
                                            doShowNotification(
                                                accountId,
                                                context,
                                                account,
                                                info,
                                                message,
                                                it
                                            )
                                        }) {
                                        doShowNotification(
                                            accountId,
                                            context,
                                            account,
                                            info,
                                            message,
                                            null
                                        )
                                    }
                            } else {
                                doShowNotification(accountId, context, account, info, message, null)
                            }
                        }) {
                        doShowNotification(
                            accountId,
                            context,
                            account,
                            onErrorChat(context),
                            message,
                            null
                        )
                    }
            }) {
                doShowNotification(
                    accountId,
                    context,
                    onErrorChat(context),
                    onErrorChat(context),
                    message,
                    null
                )
            }
    }

    private fun onErrorChat(context: Context): DialogInfo {
        val ret = DialogInfo()
        ret.icon = BitmapFactory.decodeResource(context.resources, R.drawable.ic_avatar_unknown)
        ret.title = context.getString(R.string.error)
        return ret
    }

    private fun doShowNotification(
        accountId: Long, context: Context, account: DialogInfo,
        info: DialogInfo, message: Message, history: List<Message>?
    ) {
        val accountPeer = Peer(accountId).setTitle(account.title).setAvaUrl(account.img)
        val peer = Peer(message.peerId).setTitle(info.title).setAvaUrl(info.img)
        showNotification(
            context,
            accountId,
            peer,
            message,
            info.icon ?: BitmapFactory.decodeResource(
                context.resources,
                R.drawable.ic_avatar_unknown
            ),
            history,
            accountPeer,
            account.icon ?: BitmapFactory.decodeResource(
                context.resources,
                R.drawable.ic_avatar_unknown
            )
        )
    }

    private fun getSenderName(own: Owner?, ctx: Context): String {
        val name = own?.fullName
        return if (name.isNullOrEmpty()) ctx.getString(R.string.error) else name
    }

    private fun getMessageContent(
        hideBody: Boolean,
        message: Message,
        context: Context
    ): CharSequence? {
        var messageText =
            message.text
        if (messageText == null) messageText = ""
        if (message.fwd.nonNullNoEmpty()) {
            messageText += " " + context.getString(
                R.string.notif_forward,
                message.fwd?.size.orZero()
            )
        }
        if (message.attachments?.hasAttachments == true) {
            messageText += if (message.attachments?.stickers.nonNullNoEmpty()) " " + context.getString(
                R.string.notif_sticker
            ) else if (!message.attachments?.voiceMessages
                    .isNullOrEmpty()
            ) " " + context.getString(R.string.notif_voice) else if (!message.attachments?.photos
                    .isNullOrEmpty()
            ) " " + context.getString(
                R.string.notif_photos,
                message.attachments?.photos?.size.orZero()
            ) else if (!message.attachments?.videos
                    .isNullOrEmpty()
            ) " " + context.getString(
                R.string.notif_videos,
                message.attachments?.videos?.size.orZero()
            ) else " " + context.getString(
                R.string.notif_attach, message.attachments?.size().orZero(), context.getString(
                    declOfNum(
                        message.attachments?.size().orZero(),
                        intArrayOf(
                            R.string.attachment_notif,
                            R.string.attacment_sec_notif,
                            R.string.attachments_notif
                        )
                    )
                )
            )
        }
        val text =
            if (hideBody) context.getString(R.string.message_text_is_not_available) else messageText
        return withSpans(text, owners = true, topics = false, listener = null)
    }

    private fun makeMedia(
        context: Context,
        msgs: NotificationCompat.MessagingStyle,
        message: Message,
        hideBody: Boolean,
        accountId: Long,
        acc_avatar: Bitmap,
        avatar: Bitmap
    ) {
        if (hideBody || Build.VERSION.SDK_INT < Build.VERSION_CODES.P) return
        val h_inbox = NotificationCompat.MessagingStyle.Message(
            getMessageContent(hideBody, message, context),
            message.date * 1000,
            Person.Builder()
                .setName(getSenderName(message.sender, context))
                .setIcon(IconCompat.createWithBitmap(if (message.senderId == accountId) acc_avatar else avatar))
                .setKey(message.senderId.toString()).build()
        )
        if (message.attachments != null && message.attachments?.hasAttachments == true) {
            if (message.attachments?.stickers.nonNullNoEmpty()) {
                val url = message.attachments?.stickers?.get(0)?.getImageLight(256)?.url
                val cont = doDownloadDataNotification(
                    context,
                    url,
                    "notif_${accountId}_${message.peerId}_${message.cmId}"
                )
                if (cont != null) {
                    h_inbox.setData(cont.mime, cont.uri_data)
                    msgs.addMessage(h_inbox)
                }
            } else if (message.attachments?.photos.nonNullNoEmpty()) {
                val url = message.attachments?.photos?.get(0)?.getUrlForSize(PhotoSize.X, false)
                val cont = doDownloadDataNotification(
                    context,
                    url,
                    "notif_${accountId}_${message.peerId}_${message.cmId}"
                )
                if (cont != null) {
                    h_inbox.setData(cont.mime, cont.uri_data)
                    msgs.addMessage(h_inbox)
                }
            } else if (message.attachments?.videos.nonNullNoEmpty()) {
                val url = message.attachments?.videos?.get(0)?.image
                val cont = doDownloadDataNotification(
                    context,
                    url,
                    "notif_${accountId}_${message.peerId}_${message.cmId}"
                )
                if (cont != null) {
                    h_inbox.setData(cont.mime, cont.uri_data)
                    msgs.addMessage(h_inbox)
                }
            }
        }
    }

    @SuppressLint("CheckResult")
    private fun showNotification(
        context: Context,
        accountId: Long,
        peer: Peer,
        message: Message,
        avatar: Bitmap,
        history: List<Message>?,
        ich: Peer,
        accAvatar: Bitmap
    ) {
        val hideBody = Settings.get()
            .security()
            .needHideMessagesBodyForNotif
        val text = getMessageContent(hideBody, message, context)
        val nManager =
            context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager?
                ?: return
        nManager.createNotificationChannel(getChatMessageChannel(context))
        nManager.createNotificationChannel(getGroupChatMessageChannel(context))
        val channelId =
            if (Peer.isGroupChat(message.peerId)) groupChatMessageChannelId else chatMessageChannelId
        val msgs = NotificationCompat.MessagingStyle(
            Person.Builder()
                .setName(ich.getTitle()).setIcon(IconCompat.createWithBitmap(accAvatar))
                .setKey(accountId.toString()).build()
        )
        val inbox = NotificationCompat.MessagingStyle.Message(
            text,
            message.date * 1000,
            Person.Builder()
                .setName(getSenderName(message.sender, context))
                .setIcon(IconCompat.createWithBitmap(if (message.senderId == accountId) accAvatar else avatar))
                .setKey(message.senderId.toString()).build()
        )
        if (history != null) {
            for (i in history.reversed()) {
                val h_inbox = NotificationCompat.MessagingStyle.Message(
                    getMessageContent(hideBody, i, context),
                    i.date * 1000,
                    Person.Builder()
                        .setName(getSenderName(i.sender, context))
                        .setIcon(IconCompat.createWithBitmap(if (i.senderId == accountId) accAvatar else avatar))
                        .setKey(i.senderId.toString()).build()
                )
                makeMedia(context, msgs, i, hideBody, accountId, accAvatar, avatar)
                msgs.addMessage(h_inbox)
            }
        }
        makeMedia(context, msgs, message, hideBody, accountId, accAvatar, avatar)
        msgs.addMessage(inbox)
        if (Peer.getType(message.peerId) == PeerType.CHAT) {
            msgs.conversationTitle = peer.getTitle()
            msgs.isGroupConversation = Build.VERSION.SDK_INT >= Build.VERSION_CODES.P
        }
        val builder = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.client_round)
            .setLargeIcon(avatar)
            .setContentText(text)
            .setStyle(msgs)
            .setColor(toastColor(false))
            .setWhen(message.date * 1000)
            .setShowWhen(true)
            .setSortKey("" + (Long.MAX_VALUE - message.date * 1000))
            .setCategory(NotificationCompat.CATEGORY_MESSAGE)
            .setAutoCancel(true)

        //System reply. Works only on Wear (20 Api) and N+
        val remoteInput = RemoteInput.Builder(Extra.BODY)
            .setLabel(context.resources.getString(R.string.reply))
            .build()
        val ReadIntent =
            intentForReadMessage(context, accountId, message.peerId, message.messageId)
        val directIntent = intentForAddMessage(context, accountId, message.peerId, message)
        val ReadPendingIntent = PendingIntent.getService(
            context,
            "${message.peerId}_${message.cmId}".hashCode(),
            ReadIntent,
            makeImmutablePendingIntent(PendingIntent.FLAG_CANCEL_CURRENT)
        )
        val directPendingIntent = PendingIntent.getService(
            context,
            "${message.peerId}_${message.cmId}".hashCode(),
            directIntent,
            makeMutablePendingIntent(PendingIntent.FLAG_UPDATE_CURRENT)
        )
        val actionDirectReply =
            NotificationCompat.Action.Builder( /*may be missing in some cases*/R.drawable.reply,
                context.resources.getString(R.string.reply), directPendingIntent
            )
                .addRemoteInput(remoteInput)
                .build()
        val actionRead =
            NotificationCompat.Action.Builder( /*may be missing in some cases*/R.drawable.view,
                context.resources.getString(R.string.read), ReadPendingIntent
            )
                .build()
        val intent = Intent(context, MainActivity::class.java)
        intent.action = MainActivity.ACTION_OPEN_PLACE
        val chatPlace = getChatPlace(accountId, accountId, peer)
        intent.putExtra(Extra.PLACE, chatPlace)
        val contentIntent = PendingIntent.getActivity(
            context,
            "${message.peerId}_${message.cmId}".hashCode(),
            intent,
            makeImmutablePendingIntent(PendingIntent.FLAG_CANCEL_CURRENT)
        )
        builder.setContentIntent(contentIntent)
        builder.addAction(actionDirectReply)
        builder.addAction(actionRead)

        //Для часов игнорирует все остальные action, тем самым убирает QuickReply
        val War = NotificationCompat.WearableExtender()
        War.addAction(actionDirectReply)
        War.addAction(actionRead)
        War.startScrollBottom = true
        builder.extend(War)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R && !Peer.isGroupChat(peer.id) && Settings.get()
                .main().isNotification_bubbles_enabled
        ) {
            createNotificationShortcut(
                context, builder, Person.Builder()
                    .setName(getSenderName(message.sender, context))
                    .setIcon(IconCompat.createWithBitmap(if (message.senderId == accountId) accAvatar else avatar))
                    .setKey(message.senderId.toString()).build(), peer, accountId
            )
        }
        if (AppPerms.hasNotificationPermissionSimple(context)) {
            nManager.notify(
                createPeerTagFor(accountId, message.peerId),
                NOTIFICATION_MESSAGE,
                builder.build()
            )
        }
    }

    @Serializable
    private class ValidateActionContext {
        @SerialName("confirm_hash")
        var confirmHash: String? = null
    }

    @SuppressLint("LaunchActivityFromNotification")
    fun showSimpleNotification(
        context: Context,
        message: RemoteMessage
    ) {
        val body = message.data["body"]
        val title = message.data["title"]
        val url = message.data["url"]
        var confirmHash: String? = null
        try {
            message.data["context"].nonNullNoEmpty {
                val contextObject: ValidateActionContext =
                    kJson.decodeFromString(ValidateActionContext.serializer(), it)
                confirmHash = contextObject.confirmHash
            }
        } catch (_: Exception) {
        }

        val nManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        nManager.createNotificationChannel(getValidationMessageChannel(context))
        val builder = NotificationCompat.Builder(context, validationChannelId)
            .setSmallIcon(R.drawable.client_round)
            .setContentText(body)
            .setContentTitle(title)
            .setStyle(NotificationCompat.BigTextStyle().bigText(body))
            .setAutoCancel(true)
        builder.priority = NotificationCompat.PRIORITY_HIGH
        if (url.nonNullNoEmpty()) {
            val aid = Settings.get()
                .accounts()
                .current
            val intent = Intent(context, MainActivity::class.java)
            intent.putExtra(Extra.PLACE, getExternalLinkPlace(aid, url))
            intent.action = MainActivity.ACTION_OPEN_PLACE
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            val contentIntent = PendingIntent.getActivity(
                context,
                url.hashCode(),
                intent,
                makeImmutablePendingIntent(PendingIntent.FLAG_CANCEL_CURRENT)
            )
            builder.setContentIntent(contentIntent)
        } else if (confirmHash.nonNullNoEmpty()) {
            val aid = Settings.get()
                .accounts()
                .current
            val validationIntent = intentForAccountValidate(context, aid, confirmHash)
            val validationPendingIntent = PendingIntent.getService(
                context,
                confirmHash.hashCode(),
                validationIntent,
                makeImmutablePendingIntent(PendingIntent.FLAG_CANCEL_CURRENT)
            )
            builder.setContentIntent(validationPendingIntent)
        }
        val notification = builder.build()
        if (AppPerms.hasNotificationPermissionSimple(context)) {
            nManager.notify(
                "simple " + Settings.get().accounts().current,
                NOTIFICATION_VALIDATION,
                notification
            )
        }
    }

    private fun createPeerTagFor(aid: Long, peerId: Long): String {
        return aid.toString() + "_" + peerId
    }

    private fun getService(context: Context): NotificationManager {
        return context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
    }

    fun tryCancelNotificationForPeer(context: Context, accountId: Long, peerId: Long) {
        //int mask = Settings.get()
        //        .notifications()
        //        .getNotifPref(accountId, peerId);

        //if (hasFlag(mask, ISettings.INotificationSettings.FLAG_SHOW_NOTIF)) {
        val peer = createPeerTagFor(accountId, peerId)
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.R || peer != getBubbleOpened()) {
            if (AppPerms.hasNotificationPermissionSimple(context)) {
                getService(context).cancel(peer, NOTIFICATION_MESSAGE)
            }
        }
        //}
    }

    private fun doDownloadDataNotification(
        mContext: Context,
        url: String?,
        prefix: String
    ): Content? {
        val cache = File(mContext.cacheDir, "notif-cache")
        val MimeType = "image/jpeg"
        val urit: Uri?
        if (!cache.exists()) {
            cache.mkdirs()
        }
        val file = File(cache.absolutePath, prefix)
        try {
            if (!file.exists()) {
                if (url.isNullOrEmpty()) throw Exception(mContext.getString(R.string.null_image_link))

                runBlocking(NotificationScheduler.INSTANCE.coroutineContext) {
                    try {
                        Utils.downloadTaskFlow(file, url, Constants.GIF_TIMEOUT).single()
                    } catch (e: Exception) {
                        if (Constants.IS_DEBUG) {
                            e.printStackTrace()
                        }
                    }
                }
                if (!file.exists()) {
                    throw Exception(mContext.getString(R.string.error))
                }
            }
            urit = FileUtil.getExportedUriForFile(mContext, file)
            mContext.grantUriPermission(
                "com.android.systemui",
                urit,
                Intent.FLAG_GRANT_READ_URI_PERMISSION
            )
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
        return if (urit != null) Content(MimeType, urit) else null
    }

    @SuppressLint("RestrictedApi", "ReportShortcutUsage")
    private fun createNotificationShortcut(
        context: Context,
        builder: NotificationCompat.Builder,
        person: Person,
        peer: Peer,
        accountId: Long
    ) {
        try {
            val person_name = person.name ?: context.getString(R.string.error)
            val id = "vkmint_peer_" + peer.id + "_aid_" + accountId
            val shortcutBuilder = ShortcutInfoCompat.Builder(context, id)
                .setShortLabel(person_name.trim())
                .setLongLabel(person_name)
                .setIntent(
                    chatOpenIntent(
                        context,
                        peer.avaUrl,
                        accountId,
                        peer.id,
                        peer.getTitle()
                    )
                )
                .setLongLived(true)
            shortcutBuilder.setPerson(person)
            shortcutBuilder.setIcon(person.icon)
            val avatar: Bitmap = person.icon?.bitmap ?: BitmapFactory.decodeResource(
                context.resources,
                R.drawable.ic_avatar_unknown
            )
            val arrayList = ArrayList<ShortcutInfoCompat>(1)
            arrayList.add(shortcutBuilder.build())
            ShortcutManagerCompat.addDynamicShortcuts(context, arrayList)
            builder.setShortcutId(id)
            val intentQuick = forStart(context, accountId, peer)
            val bubbleIntent = PendingIntent.getActivity(
                context,
                0,
                intentQuick,
                makeMutablePendingIntent(PendingIntent.FLAG_UPDATE_CURRENT)
            )
            val bubbleBuilder = NotificationCompat.BubbleMetadata.Builder(
                bubbleIntent,
                IconCompat.createWithAdaptiveBitmap(avatar)
            )
            bubbleBuilder.setSuppressNotification(true)
            bubbleBuilder.setAutoExpandBubble(false)
            bubbleBuilder.setDesiredHeight(640)
            builder.bubbleMetadata = bubbleBuilder.build()
        } catch (_: Exception) {
            //FileLog.e(e);
        }
    }

    private class Content(val mime: String, val uri_data: Uri)
}