package com.vkmint.android.activity

import com.vkmint.common.activity.NoMainActivity

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.Bundle
import android.os.IBinder
import android.view.inputmethod.InputMethodManager
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.vkmint.android.Extra
import com.vkmint.android.R
import com.vkmint.android.activity.gifpager.GifPagerActivity
import com.vkmint.android.activity.photopager.PhotoPagerActivity.Companion.newInstance
import com.vkmint.android.activity.shortvideopager.ShortVideoPagerActivity
import com.vkmint.common.activity.slidr.Slidr.attach
import com.vkmint.common.activity.slidr.model.SlidrConfig
import com.vkmint.common.activity.slidr.model.SlidrListener
import com.vkmint.android.activity.storypager.StoryPagerActivity
import com.vkmint.android.fragment.audio.player.AudioPlayerFragment
import com.vkmint.android.fragment.audio.player.AudioPlayerFragment.Companion.newInstance
import com.vkmint.android.fragment.messages.chat.ChatFragment.Companion.newInstance
import com.vkmint.common.getParcelableCompat
import com.vkmint.common.getParcelableExtraCompat
import com.vkmint.android.listener.ActivityFuturesListener
import com.vkmint.android.longpoll.NotificationHelper
import com.vkmint.android.media.music.MusicPlaybackController
import com.vkmint.android.media.music.MusicPlaybackService
import com.vkmint.android.model.Document
import com.vkmint.android.model.Peer
import com.vkmint.android.place.Place
import com.vkmint.android.place.PlaceFactory
import com.vkmint.android.place.PlaceProvider
import com.vkmint.android.settings.CurrentTheme
import com.vkmint.common.util.Logger
import com.vkmint.android.util.Utils
import com.vkmint.android.util.ViewUtils

class ChatActivityBubbles : NoMainActivity(), PlaceProvider, ActivityFuturesListener,
    ServiceConnection {
    //resolveToolbarNavigationIcon();
    private val mOnBackStackChangedListener =
        FragmentManager.OnBackStackChangedListener { keyboardHide() }

    private var mAudioPlayServiceToken: MusicPlaybackController.ServiceToken? = null

    private fun bindToAudioPlayService() {
        if (mAudioPlayServiceToken == null) {
            mAudioPlayServiceToken = MusicPlaybackController.bindToServiceWithoutStart(this, this)
        }
    }

    private fun unbindFromAudioPlayService() {
        if (mAudioPlayServiceToken != null) {
            if (isChangingConfigurations) {
                MusicPlaybackController.doNotDestroyWhenActivityRecreated()
            }
            MusicPlaybackController.unbindFromService(mAudioPlayServiceToken)
            mAudioPlayServiceToken = null
        }
    }

    private val TAG = "ChatActivityBubbles_LOG"

    override fun onServiceConnected(name: ComponentName, service: IBinder) {
        if (name.className == MusicPlaybackService::class.java.name) {
            Logger.d(TAG, "Connected to MusicPlaybackService")
        }
    }

    override fun onServiceDisconnected(name: ComponentName) {
        if (mAudioPlayServiceToken == null) return
        if (name.className == MusicPlaybackService::class.java.name) {
            Logger.d(TAG, "Disconnected from MusicPlaybackService")
            mAudioPlayServiceToken = null
            bindToAudioPlayService()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        attach(this, SlidrConfig.Builder().listener(object : SlidrListener {
            override fun onSlideStateChanged(state: Int) {}
            override fun onSlideChange(percent: Float) {}
            override fun onSlideOpened() {}
            override fun onSlideClosed(): Boolean {
                NotificationHelper.resetBubbleOpened(this@ChatActivityBubbles, false)
                finish()
                return true
            }
        }).scrimColor(CurrentTheme.getColorBackground(this)).build())
        if (savedInstanceState == null) {
            handleIntent(intent)
            supportFragmentManager.addOnBackStackChangedListener(mOnBackStackChangedListener)
        }

        Utils.applyEdgeToEdgeActivity(this)

        bindToAudioPlayService()
    }

    private fun handleIntent(intent: Intent?) {
        if (intent == null) {
            finish()
            return
        }
        val action = intent.action
        if (ACTION_OPEN_PLACE == action) {
            val place: Place? = intent.getParcelableExtraCompat(Extra.PLACE)
            if (place == null) {
                finish()
                return
            }
            openPlace(place)
        }
    }

    fun keyboardHide() {
        try {
            val inputManager = getSystemService(INPUT_METHOD_SERVICE) as InputMethodManager?
            inputManager?.hideSoftInputFromWindow(
                window.decorView.rootView.windowToken,
                0
            )
        } catch (_: Exception) {
        }
    }

    override fun openPlace(place: Place) {
        val args = place.safeArguments()
        when (place.type) {
            Place.CHAT -> {
                val peer: Peer = args.getParcelableCompat(Extra.PEER) ?: return
                val chatFragment =
                    newInstance(args.getLong(Extra.ACCOUNT_ID), args.getLong(Extra.OWNER_ID), peer)
                attachToFront(chatFragment)
            }

            Place.VK_PHOTO_ALBUM_GALLERY, Place.FAVE_PHOTOS_GALLERY, Place.SIMPLE_PHOTO_GALLERY, Place.SIMPLE_PHOTO_GALLERY_NATIVE, Place.VK_PHOTO_TMP_SOURCE, Place.VK_PHOTO_ALBUM_GALLERY_SAVED, Place.VK_PHOTO_ALBUM_GALLERY_NATIVE -> newInstance(
                this,
                place.type,
                args
            )?.let {
                place.launchActivityForResult(
                    this,
                    it
                )
            }

            Place.SINGLE_PHOTO -> place.launchActivityForResult(
                this,
                SinglePhotoActivity.newInstance(this, args)
            )

            Place.STORY_PLAYER -> place.launchActivityForResult(
                this,
                StoryPagerActivity.newInstance(this, args)
            )

            Place.SHORT_VIDEOS -> place.launchActivityForResult(
                this,
                ShortVideoPagerActivity.newInstance(this, args)
            )

            Place.GIF_PAGER -> place.launchActivityForResult(
                this,
                GifPagerActivity.newInstance(this, args)
            )

            Place.VK_INTERNAL_PLAYER -> {
                val videoActivity = VideoPlayerActivity.newInstance(this, args)
                place.launchActivityForResult(
                    this,
                    videoActivity
                )
            }

            Place.DOC_PREVIEW -> {
                val document: Document? = args.getParcelableCompat(Extra.DOC)
                if (document != null && document.hasValidGifVideoLink()) {
                    val aid = args.getLong(Extra.ACCOUNT_ID)
                    val documents = ArrayList(listOf(document))
                    val extra = GifPagerActivity.buildArgs(aid, documents, 0)
                    place.launchActivityForResult(this, GifPagerActivity.newInstance(this, extra))
                } else {
                    Utils.openPlaceWithSwipebleActivity(this, place)
                }
            }

            Place.PLAYER -> {
                val player = supportFragmentManager.findFragmentByTag("audio_player")
                if (player is AudioPlayerFragment) player.dismiss()
                newInstance(args).show(supportFragmentManager, "audio_player")
            }

            else -> Utils.openPlaceWithSwipebleActivity(this, place)
        }
    }

    private fun attachToFront(fragment: Fragment, animate: Boolean = true) {
        val fragmentTransaction = supportFragmentManager.beginTransaction()
        if (animate) fragmentTransaction.setCustomAnimations(
            R.anim.fragment_enter,
            R.anim.fragment_exit
        )
        fragmentTransaction
            .replace(noMainContainerViewId, fragment)
            .addToBackStack(null)
            .commitAllowingStateLoss()
    }

    override fun onPause() {
        ViewUtils.keyboardHide(this)
        super.onPause()
    }

    override fun onResume() {
        val data = intent
        if (data?.extras != null) {
            NotificationHelper.setBubbleOpened(
                (data.extras ?: return).getLong(Extra.ACCOUNT_ID),
                (data.extras ?: return).getLong(Extra.OWNER_ID)
            )
        }
        super.onResume()
    }

    override fun onDestroy() {
        NotificationHelper.resetBubbleOpened(this, true)
        supportFragmentManager.removeOnBackStackChangedListener(mOnBackStackChangedListener)
        ViewUtils.keyboardHide(this)
        unbindFromAudioPlayService()
        super.onDestroy()
    }

    override fun hideMenu(hide: Boolean) {}
    override fun openMenu(open: Boolean) {}

    companion object {
        const val ACTION_OPEN_PLACE = "com.vkmint.android.activity.ChatActivityBubbles.openPlace"


        fun forStart(context: Context?, accountId: Long, peer: Peer): Intent {
            val intent = Intent(context, ChatActivityBubbles::class.java)
            intent.action = ACTION_OPEN_PLACE
            intent.putExtra(Extra.PLACE, PlaceFactory.getChatPlace(accountId, accountId, peer))
            intent.putExtra(Extra.ACCOUNT_ID, accountId)
            intent.putExtra(Extra.OWNER_ID, peer.id)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            return intent
        }
    }
}