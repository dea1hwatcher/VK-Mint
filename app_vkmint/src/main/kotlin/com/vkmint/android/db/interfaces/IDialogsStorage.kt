package com.vkmint.android.db.interfaces

import com.vkmint.android.api.model.VKApiChat
import com.vkmint.android.db.PeerStateEntity
import com.vkmint.android.db.model.PeerPatch
import com.vkmint.android.db.model.entity.DialogDboEntity
import com.vkmint.android.db.model.entity.PeerDialogEntity
import com.vkmint.android.model.Chat
import com.vkmint.android.model.criteria.DialogsCriteria
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharedFlow

interface IDialogsStorage : IStorage {
    fun getUnreadDialogsCount(accountId: Long): Int
    fun observeUnreadDialogsCount(): SharedFlow<Pair<Long, Int>>
    fun findPeerStates(accountId: Long, ids: Collection<Long>): Flow<List<PeerStateEntity>>
    fun setUnreadDialogsCount(accountId: Long, unreadCount: Int)
    fun findPeerDialog(accountId: Long, peerId: Long): Flow<PeerDialogEntity?>
    fun savePeerDialog(accountId: Long, entity: PeerDialogEntity): Flow<Boolean>
    fun getDialogs(criteria: DialogsCriteria): Flow<List<DialogDboEntity>>
    fun removePeerWithId(accountId: Long, peerId: Long): Flow<Boolean>
    fun insertDialogs(
        accountId: Long,
        dbos: List<DialogDboEntity>,
        clearBefore: Boolean
    ): Flow<Boolean>

    /**
     * Получение списка идентификаторов диалогов, информация о которых отсутствует в базе данных
     *
     * @param ids список входящих идентификаторов
     * @return отсутствующие
     */
    fun getMissingGroupChats(accountId: Long, ids: Collection<Long>): Flow<Collection<Long>>
    fun insertChats(accountId: Long, chats: List<VKApiChat>): Flow<Boolean>
    fun applyPatches(accountId: Long, patches: List<PeerPatch>): Flow<Boolean>

    fun getUnreadReactions(accountId: Long, peerId: Long): Flow<List<Int>>
    fun findChatById(accountId: Long, peerId: Long): Flow<Chat?>
}