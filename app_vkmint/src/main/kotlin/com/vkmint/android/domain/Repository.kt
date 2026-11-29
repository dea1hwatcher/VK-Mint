package com.vkmint.android.domain

import com.vkmint.android.Includes
import com.vkmint.android.db.Stores
import com.vkmint.android.domain.impl.MessagesRepository
import com.vkmint.android.domain.impl.OwnersRepository
import com.vkmint.android.domain.impl.WallsRepository
import com.vkmint.android.domain.interfaces.IMessagesRepository
import com.vkmint.android.domain.interfaces.IOwnersRepository
import com.vkmint.android.domain.interfaces.IWallsRepository

object Repository {
    val owners: IOwnersRepository by lazy {
        OwnersRepository(Includes.networkInterfaces, Stores.instance.owners())
    }

    val walls: IWallsRepository by lazy {
        WallsRepository(Includes.networkInterfaces, Stores.instance, owners)
    }

    val messages: IMessagesRepository by lazy {
        MessagesRepository(
            Includes.networkInterfaces,
            owners,
            Includes.stores,
            Includes.uploadManager
        )
    }
}