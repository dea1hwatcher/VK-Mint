package com.vkmint.android.longpoll

interface ILongpoll {
    val accountId: Long
    fun connect()
    fun shutdown()
}