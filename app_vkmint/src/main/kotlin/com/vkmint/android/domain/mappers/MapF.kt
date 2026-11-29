package com.vkmint.android.domain.mappers

interface MapF<O, R> {
    fun map(orig: O): R
}