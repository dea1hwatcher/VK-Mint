package com.vkmint.android.push

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Bundle
import androidx.annotation.DrawableRes
import com.squareup.picasso3.Transformation
import com.vkmint.android.nonNullNoEmpty
import com.vkmint.android.picasso.PicassoInstance.Companion.with
import com.vkmint.android.picasso.transforms.ImageHelper.getRoundedBitmap
import com.vkmint.android.settings.CurrentTheme
import com.vkmint.android.util.Utils.dpToPx
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.IOException

object NotificationUtils {
    fun loadRoundedImageRx(
        context: Context,
        url: String?,
        @DrawableRes ifErrorOrEmpty: Int
    ): Flow<Bitmap?> {
        val app = context.applicationContext
        return flow { emit(loadRoundedImage(app, url, ifErrorOrEmpty)) }
    }

    fun loadRoundedImage(
        context: Context,
        url: String?,
        @DrawableRes ifErrorOrEmpty: Int
    ): Bitmap? {
        val app = context.applicationContext
        val transformation = CurrentTheme.createTransformationForAvatar()
        val size = dpToPx(64f, app).toInt()
        return if (url.nonNullNoEmpty()) {
            try {
                with()
                    .load(url)
                    .resize(size, size)
                    .centerCrop()
                    .transform(transformation)
                    .get() ?: loadRoundedImageFromResources(
                    app,
                    ifErrorOrEmpty,
                    transformation,
                    size
                )
            } catch (_: Exception) {
                loadRoundedImageFromResources(app, ifErrorOrEmpty, transformation, size)
            }
        } else {
            loadRoundedImageFromResources(app, ifErrorOrEmpty, transformation, size)
        }
    }

    private fun loadRoundedImageFromResources(
        context: Context,
        @DrawableRes res: Int,
        transformation: Transformation,
        size: Int
    ): Bitmap? {
        return try {
            with()
                .load(res)
                .resize(size, size)
                .transform(transformation)
                .centerCrop()
                .get()
        } catch (e: IOException) {
            e.printStackTrace()
            val bitmap = BitmapFactory.decodeResource(context.resources, res)
            getRoundedBitmap(bitmap)
        }
    }

    @JvmOverloads
    fun optInt(extras: Bundle, name: String?, defaultValue: Int = 0): Int {
        val value = extras.getString(name)
        return try {
            if (value.isNullOrEmpty()) defaultValue else value.toInt()
        } catch (_: NumberFormatException) {
            defaultValue
        }
    }
}