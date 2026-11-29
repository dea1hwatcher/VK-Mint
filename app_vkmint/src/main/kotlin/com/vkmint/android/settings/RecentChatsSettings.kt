package com.vkmint.android.settings

import android.content.Context
import androidx.core.content.edit
import de.maxr1998.modernpreferences.PreferenceScreen.Companion.getPreferences
import com.vkmint.android.kJson
import com.vkmint.android.model.drawer.RecentChat
import com.vkmint.android.nonNullNoEmpty
import com.vkmint.android.settings.ISettings.IRecentChats

internal class RecentChatsSettings(app: Context) : IRecentChats {
    private val app: Context = app.applicationContext
    override fun get(accountId: Long): MutableList<RecentChat> {
        val recentChats: MutableList<RecentChat> = ArrayList()
        val stringSet = getPreferences(app)
            .getStringSet(recentChatKeyFor(accountId), null)
        if (stringSet.nonNullNoEmpty()) {
            for (s in stringSet) {
                try {
                    val recentChat: RecentChat = kJson.decodeFromString(RecentChat.serializer(), s)
                    recentChats.add(recentChat)
                } catch (_: Exception) {
                }
            }
        }
        return recentChats
    }

    override fun store(accountId: Long, chats: List<RecentChat>) {
        val target: MutableSet<String> = LinkedHashSet()
        for (item in chats) {
            if (item.aid != accountId) continue
            target.add(kJson.encodeToString(RecentChat.serializer(), item))
        }
        getPreferences(app)
            .edit {
                putStringSet(recentChatKeyFor(accountId), target)
            }
    }

    companion object {
        internal fun recentChatKeyFor(aid: Long): String {
            return "recent$aid"
        }
    }

}