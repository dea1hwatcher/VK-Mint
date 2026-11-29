package com.vkmint.android.fragment.localserver.photoslocalserver

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.annotation.ColorInt
import androidx.recyclerview.widget.RecyclerView
import com.vkmint.android.Constants
import com.vkmint.android.R
import com.vkmint.android.model.Photo
import com.vkmint.android.model.PhotoSize
import dev.ragnarok.fenrir.module.FenrirNative
import com.vkmint.common.nonNullNoEmpty
import com.vkmint.android.picasso.PicassoInstance.Companion.with
import com.vkmint.android.settings.CurrentTheme
import com.vkmint.android.util.AppTextUtils
import com.vkmint.android.util.Utils
import com.vkmint.common.view.AspectRatioImageView
import com.vkmint.common.view.natives.animation.ThorVGLottieView

class LocalServerPhotosAdapter(context: Context, private var data: List<Photo>) :
    RecyclerView.Adapter<LocalServerPhotosAdapter.ViewHolder>() {
    @ColorInt
    private val colorPrimary: Int = CurrentTheme.getColorPrimary(context)

    @ColorInt
    private val mColorSecondaryWithAlpha: Int = Utils.adjustAlpha(
        CurrentTheme.getColorSecondary(
            context
        ), 0.60f
    )
    private var photoSelectionListener: PhotoSelectionListener? = null
    private var currentPosition = -1
    fun updateCurrentPosition(currentPosition: Int) {
        this.currentPosition = currentPosition
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val root = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_local_server_photo, parent, false)
        return ViewHolder(root)
    }

    override fun onBindViewHolder(viewHolder: ViewHolder, position: Int) {
        val photo = data[position]
        if (FenrirNative.isNativeLoaded) {
            if (currentPosition == position) {
                viewHolder.current.visibility = View.VISIBLE
                viewHolder.current.fromRes(
                    com.vkmint.common.R.raw.donater_fire,
                    intArrayOf(0xFF812E, colorPrimary),
                    true
                )
                viewHolder.current.startAnimation()
            } else {
                viewHolder.current.visibility = View.GONE
                viewHolder.current.releaseAnimation()
            }
        }
        val targetUrl = photo.getUrlForSize(PhotoSize.X, false)
        viewHolder.photoImageView.visibility =
            if (targetUrl.isNullOrEmpty()) View.INVISIBLE else View.VISIBLE
        if (targetUrl.nonNullNoEmpty()) {
            with()
                .load(targetUrl)
                .tag(Constants.PICASSO_TAG)
                .placeholder(com.vkmint.common.R.drawable.background_gray)
                .into(viewHolder.photoImageView)
        } else {
            with().cancelRequest(viewHolder.photoImageView)
        }
        viewHolder.photoImageView.setOnClickListener {
            photoSelectionListener?.onPhotoClicked(viewHolder.bindingAdapterPosition, photo)
        }
        viewHolder.bottomTop.setBackgroundColor(mColorSecondaryWithAlpha)
        viewHolder.tvDate.text =
            AppTextUtils.getDateFromUnixTimeShorted(viewHolder.tvDate.context, photo.date)
    }

    override fun getItemCount(): Int {
        return data.size
    }

    fun setData(data: List<Photo>) {
        this.data = data
        notifyDataSetChanged()
    }

    fun setPhotoSelectionListener(photoSelectionListener: PhotoSelectionListener?) {
        this.photoSelectionListener = photoSelectionListener
    }

    interface PhotoSelectionListener {
        fun onPhotoClicked(position: Int, photo: Photo)
    }

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val photoImageView: AspectRatioImageView = itemView.findViewById(R.id.imageView)
        val tvDate: TextView = itemView.findViewById(R.id.vk_photo_item_date)
        val bottomTop: ViewGroup = itemView.findViewById(R.id.vk_photo_item_top)
        val current: ThorVGLottieView = itemView.findViewById(R.id.current)
    }

}