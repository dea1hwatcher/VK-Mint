package com.vkmint.android.db

import com.vkmint.android.Includes
import com.vkmint.android.db.interfaces.IStorages

object Stores {
    val instance: IStorages
        get() = Includes.stores
}