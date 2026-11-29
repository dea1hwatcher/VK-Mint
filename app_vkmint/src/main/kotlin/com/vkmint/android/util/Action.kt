package com.vkmint.android.util

interface Action<T> {
    fun call(target: T)
}