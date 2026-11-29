package com.vkmint.android

import android.content.Context
import com.vkmint.android.App.Companion.instance
import com.vkmint.android.api.impl.Networker
import com.vkmint.android.api.interfaces.INetworker
import com.vkmint.android.api.validation.IVKIdCaptchaProvider
import com.vkmint.android.api.validation.IValidateProvider
import com.vkmint.android.api.validation.VKIdCaptchaProvider
import com.vkmint.android.api.validation.ValidateProvider
import com.vkmint.android.db.impl.AppStorages
import com.vkmint.android.db.interfaces.IStorages
import com.vkmint.android.domain.Repository.owners
import com.vkmint.android.domain.Repository.walls
import com.vkmint.android.domain.impl.AttachmentsRepository
import com.vkmint.android.domain.impl.BlacklistRepository
import com.vkmint.android.domain.interfaces.IAttachmentsRepository
import com.vkmint.android.domain.interfaces.IBlacklistRepository
import com.vkmint.android.media.story.AppStoryPlayerFactory
import com.vkmint.android.media.story.IStoryPlayerFactory
import com.vkmint.android.media.voice.IVoicePlayerFactory
import com.vkmint.android.media.voice.VoicePlayerFactory
import com.vkmint.android.push.IPushRegistrationResolver
import com.vkmint.android.push.PushRegistrationResolver
import com.vkmint.android.settings.IProxySettings
import com.vkmint.android.settings.ISettings
import com.vkmint.android.settings.ProxySettingsImpl
import com.vkmint.android.settings.SettingsImpl
import com.vkmint.android.upload.IUploadManager
import com.vkmint.android.upload.UploadManagerImpl

object Includes {
    val proxySettings: IProxySettings by lazy {
        ProxySettingsImpl(provideApplicationContext())
    }
    val storyPlayerFactory: IStoryPlayerFactory by lazy {
        AppStoryPlayerFactory(proxySettings)
    }
    val voicePlayerFactory: IVoicePlayerFactory by lazy {
        VoicePlayerFactory(
            provideApplicationContext(),
            proxySettings,
            settings.main()
        )
    }
    val pushRegistrationResolver: IPushRegistrationResolver by lazy {
        PushRegistrationResolver(
            settings,
            networkInterfaces
        )
    }
    val uploadManager: IUploadManager by lazy {
        UploadManagerImpl(
            instance, networkInterfaces,
            stores, attachmentsRepository, walls
        )
    }
    val attachmentsRepository: IAttachmentsRepository by lazy {
        AttachmentsRepository(stores.attachments(), owners)
    }
    val networkInterfaces: INetworker by lazy {
        Networker(proxySettings)
    }
    val stores: IStorages by lazy {
        AppStorages(instance)
    }
    val blacklistRepository: IBlacklistRepository by lazy {
        BlacklistRepository()
    }
    val settings: ISettings by lazy {
        SettingsImpl(instance)
    }
    val vkIdCaptchaProvider: IVKIdCaptchaProvider by lazy {
        VKIdCaptchaProvider()
    }
    val validationProvider: IValidateProvider by lazy {
        ValidateProvider(provideApplicationContext())
    }

    fun provideApplicationContext(): Context {
        return instance
    }
}