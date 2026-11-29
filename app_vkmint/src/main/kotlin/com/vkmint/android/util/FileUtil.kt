package com.vkmint.android.util

import android.content.Context
import android.net.Uri
import android.os.Environment
import androidx.core.content.FileProvider
import com.vkmint.android.Constants
import java.io.File
import java.io.IOException
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date
import kotlin.random.Random

object FileUtil {
    private val random = Random(System.nanoTime())

    @Volatile
    private var dateLocale = Utils.appLocale
    private val photoDateFormat = object : ThreadLocal<Pair<Any?, DateFormat>>() {
        override fun initialValue(): Pair<Any?, DateFormat> {
            val loc = dateLocale
            return Pair(loc, SimpleDateFormat("yyyyMMdd_HHmmss", loc))
        }
    }

    fun updateDateLang() {
        dateLocale = Utils.appLocale
    }

    fun getExportedUriForFile(context: Context, file: File): Uri? {
        try {
            return FileProvider.getUriForFile(context, Constants.FILE_PROVIDER_AUTHORITY, file)
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return null
    }

    @Throws(IOException::class)
    fun createImageFile(): File {
        val loc = dateLocale
        var cached = photoDateFormat.get()
        if (cached == null || cached.first != loc) {
            cached = Pair(loc, SimpleDateFormat("yyyyMMdd_HHmmss", loc))
            photoDateFormat.set(cached)
        }
        val timeStamp = cached.second.format(Date())
        val externalStorageDir = Environment.getExternalStorageDirectory().absolutePath
        val directory = File(externalStorageDir + "/" + Constants.PHOTOS_PATH)
        if (!directory.isDirectory && !directory.mkdirs()) {
            throw IOException("Unable to create directory")
        }
        var targetFile: File? = null
        var noExist = false
        while (!noExist) {
            val fileName = "Captured_" + timeStamp + "_" + random.nextInt(1000000) + ".jpg"
            val file = File(directory, fileName)
            if (!file.exists()) {
                targetFile = file
                noExist = true
            }
        }
        return targetFile!!
    }
}