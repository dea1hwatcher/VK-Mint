package com.vkmint.android.link.types

class DialogLink(val peerId: Long) : AbsLink(DIALOG) {
    override fun toString(): String {
        return "DialogLink{" +
                "peerId=" + peerId +
                '}'
    }
}