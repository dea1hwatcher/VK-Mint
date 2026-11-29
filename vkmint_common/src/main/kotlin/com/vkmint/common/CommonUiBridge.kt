package com.vkmint.common

import android.app.Activity
import android.content.Context
import android.view.MotionEvent
import androidx.annotation.LayoutRes
import androidx.annotation.StringRes
import com.squareup.picasso3.Picasso
import com.squareup.picasso3.RequestCreator
import kotlinx.coroutines.flow.Flow

interface CommonUiBridge {
    val applicationContext: Context
    val userAgent: String
    val appIconRoundRes: Int

    @get:StringRes
    val copyButtonTextRes: Int

    @get:StringRes
    val moreInfoTextRes: Int

    @get:StringRes
    val okButtonTextRes: Int

    @get:StringRes
    val detailsCopiedTextRes: Int

    @get:LayoutRes
    val customSearchViewLayoutRes: Int

    fun currentStyle(): Int
    fun prepareDensity(context: Context)
    fun updateActivityContext(base: Context): Context
    fun registerColorsThorVG(context: Context)
    fun getColorPrimary(context: Context): Int
    fun getColorSecondary(context: Context): Int
    fun getColorBackground(context: Context): Int
    fun getColorToast(context: Context): Int
    fun getColorDivider(context: Context): Int
    fun localizeThrowable(context: Context?, throwable: Throwable?): String
    fun isDoZoomPhoto(): Boolean
    fun dispatchZoomTouch(event: MotionEvent, activity: Activity): Boolean
    fun dismissZoomForActivity(activity: Activity)
    fun getSlidrSettings(): CommonSlidrSettings
    fun picasso(): Picasso
    fun applyPolyTransformation(creator: RequestCreator): RequestCreator
    fun getSearchQueries(sourceId: Int): Flow<List<String>>
    fun insertSearchQuery(sourceId: Int, query: String): Flow<Boolean>
}
