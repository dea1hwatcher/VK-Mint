package com.vkmint.android.model.wrappers

import android.os.Parcel
import android.os.Parcelable
import com.vkmint.android.getBoolean
import com.vkmint.android.model.ISelectable
import com.vkmint.android.model.Photo
import com.vkmint.android.putBoolean
import com.vkmint.android.readTypedObjectCompat
import com.vkmint.android.writeTypedObjectCompat

class SelectablePhotoWrapper : Parcelable, Comparable<SelectablePhotoWrapper>, ISelectable {
    val photo: Photo
    override var isSelected = false
    var isDownloaded = false
        private set
    var index = 0
    var current = false

    constructor(photo: Photo) {
        this.photo = photo
    }

    internal constructor(parcel: Parcel) {
        photo = parcel.readTypedObjectCompat(Photo.CREATOR)!!
        isSelected = parcel.getBoolean()
        index = parcel.readInt()
        current = parcel.getBoolean()
        isDownloaded = parcel.getBoolean()
    }

    fun setDownloaded(downloaded: Boolean): SelectablePhotoWrapper {
        isDownloaded = downloaded
        return this
    }

    override fun writeToParcel(dest: Parcel, flags: Int) {
        dest.writeTypedObjectCompat(photo, flags)
        dest.putBoolean(isSelected)
        dest.writeInt(index)
        dest.putBoolean(current)
        dest.putBoolean(isDownloaded)
    }

    override fun describeContents(): Int {
        return 0
    }

    override fun equals(other: Any?): Boolean {
        return other is SelectablePhotoWrapper && photo == other.photo
    }

    override fun hashCode(): Int {
        return photo.hashCode()
    }

    override fun compareTo(other: SelectablePhotoWrapper): Int {
        return index - other.index
    }

    companion object CREATOR : Parcelable.Creator<SelectablePhotoWrapper> {
        override fun createFromParcel(parcel: Parcel): SelectablePhotoWrapper {
            return SelectablePhotoWrapper(parcel)
        }

        override fun newArray(size: Int): Array<SelectablePhotoWrapper?> {
            return arrayOfNulls(size)
        }
    }
}