package com.vkmint.android.listener

import com.vkmint.android.model.drawer.SectionMenuItem

interface OnSectionResumeCallback {
    fun onSectionResume(sectionDrawerItem: SectionMenuItem)
    fun onChatResume(accountId: Long, peerId: Long, title: String?, imgUrl: String?)
    fun onClearSelection()
    fun readAllNotifications()
}