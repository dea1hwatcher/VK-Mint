package com.vkmint.android

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import androidx.camera.core.ImageProcessingUtil
import androidx.camera.core.impl.utils.SurfaceUtil
import com.vkmint.android.activity.crash.CrashUtils
import com.vkmint.android.domain.Repository.messages
import com.vkmint.android.longpoll.NotificationHelper
import com.vkmint.android.media.music.MusicPlaybackController
import dev.ragnarok.fenrir.module.FFmpegOkhttp
import dev.ragnarok.fenrir.module.FenrirNative
import com.vkmint.android.picasso.PicassoInstance
import com.vkmint.android.service.ErrorLocalizer
import com.vkmint.android.service.KeepLongpollService
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.Camera2ImageProcessingUtil
import com.vkmint.android.util.Camera2SurfaceUtil
import com.vkmint.android.util.PersistentLogger
import com.vkmint.android.util.Utils
import com.vkmint.android.util.coroutines.CoroutinesUtils.sharedFlowToMain
import com.vkmint.android.util.existfile.FileExistJVM
import com.vkmint.android.util.existfile.FileExistNative
import com.vkmint.android.util.toast.CustomToast.Companion.createCustomToast
import com.vkmint.android.view.natives.animation.AnimationNetworkCache
import com.vkmint.android.view.natives.animation.ThorVGLottieNetworkCache
import kotlinx.coroutines.flow.asFlow
import kotlinx.coroutines.flow.flatMapConcat

class App : Application() {
    override fun onCreate() {
        sInstanse = this

        super.onCreate()

        AppCompatDelegate.setDefaultNightMode(Settings.get().ui().nightMode)
        if (Settings.get().main().isDeveloper_mode) {
            CrashUtils.install(this)
        }

        if (Settings.get().main().isEnable_native) {
            FenrirNative.loadNativeLibrary(object : FenrirNative.NativeOnException {
                override fun onException(e: Error) {
                    PersistentLogger.logThrowable("NativeError", e)
                }
            })
        }
        FenrirNative.updateAppContext(this)
        FenrirNative.updateDensity(object : FenrirNative.OnGetDensity {
            override fun get(): Float {
                return Utils.density
            }
        })

        if (FenrirNative.isNativeLoaded) {
            MusicPlaybackController.tracksExist = FileExistNative()
            ImageProcessingUtil.setProcessingUtil(Camera2ImageProcessingUtil)
            SurfaceUtil.setSurfaceUtil(Camera2SurfaceUtil)
            FFmpegOkhttp.setOnFFmpegOkhttpCreate {
                Utils.createOkHttp(Constants.EXO_PLAYER_TIMEOUT, true)
            }
        } else {
            MusicPlaybackController.tracksExist = FileExistJVM()
        }
        AnimationNetworkCache.setOnOkhttpCreate {
            Utils.createOkHttp(Constants.GIF_TIMEOUT, true)
        }
        ThorVGLottieNetworkCache.setOnOkhttpCreate {
            Utils.createOkHttp(Constants.GIF_TIMEOUT, true)
        }
        Utils.isCompressIncomingTraffic = Settings.get().main().isCompress_incoming_traffic
        Utils.isCompressOutgoingTraffic = Settings.get().main().isCompress_outgoing_traffic
        Utils.currentParser = Settings.get().main().currentParser
        PicassoInstance.init(this, Includes.proxySettings)
        if (Settings.get().main().isKeepLongpoll) {
            KeepLongpollService.start(this)
        }

        messages
            .observePeerUpdates()
            .flatMapConcat {
                it.asFlow()
            }
            .sharedFlowToMain { update ->
                update.readIn?.let {
                    NotificationHelper.tryCancelNotificationForPeer(
                        this@App,
                        update.accountId,
                        update.peerId
                    )
                }
            }

        messages
            .observeSentMessages()
            .sharedFlowToMain {
                NotificationHelper.tryCancelNotificationForPeer(
                    this@App,
                    it.accountId,
                    it.peerId
                )
            }

        messages
            .observeMessagesSendErrors()
            .sharedFlowToMain {
                createCustomToast(this@App, null)?.showToastError(
                    ErrorLocalizer.localizeThrowable(this@App, it)
                )
                it.printStackTrace()
            }
    }

    companion object {
        @Volatile
        private var sInstanse: App? = null

        val instance: App
            get() {
                return sInstanse ?: throw IllegalStateException("App instance is null!!!")
            }
    }
}
