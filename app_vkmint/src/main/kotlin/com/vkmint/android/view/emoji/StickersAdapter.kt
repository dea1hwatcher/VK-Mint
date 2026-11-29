package com.vkmint.android.view.emoji

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.vkmint.android.Constants
import com.vkmint.android.R
import com.vkmint.android.model.StickerSet
import com.vkmint.android.orZero
import com.vkmint.android.picasso.PicassoInstance.Companion.with
import com.vkmint.android.settings.Settings
import com.vkmint.android.view.emoji.EmojiconsPopup.OnStickerClickedListener
import com.vkmint.android.view.natives.animation.ThorVGLottieView

class StickersAdapter(context: Context, private val stickers: StickerSet) :
    RecyclerView.Adapter<RecyclerView.ViewHolder>() {
    private val isNightSticker: Boolean =
        Settings.get().ui().isStickers_by_theme && Settings.get().ui().isDarkModeEnabled(
            context
        )
    private var stickerClickedListener: OnStickerClickedListener? = null

    //    @Override
    //    public void onViewAttachedToWindow(@NonNull RecyclerView.ViewHolder holder) {
    //        holder.setIsRecyclable(false);
    //        super.onViewAttachedToWindow(holder);
    //    }
    //
    //    @Override
    //    public void onViewDetachedFromWindow(@NonNull RecyclerView.ViewHolder holder) {
    //        holder.setIsRecyclable(true);
    //        super.onViewDetachedFromWindow(holder);
    //    }
    fun setStickerClickedListener(listener: OnStickerClickedListener?) {
        stickerClickedListener = listener
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            TYPE_IMAGE -> StickerHolder(
                LayoutInflater.from(
                    parent.context
                ).inflate(R.layout.sticker_grid_item, parent, false)
            )

            TYPE_ANIMATED -> StickerAnimatedHolder(
                LayoutInflater.from(
                    parent.context
                ).inflate(R.layout.sticker_grid_item_animated, parent, false)
            )

            else -> throw UnsupportedOperationException()
        }
    }

    override fun getItemViewType(position: Int): Int {
        //return stickers.getStickers().get(position).isAnimated() ? TYPE_ANIMATED : TYPE_IMAGE;
        return TYPE_IMAGE
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = stickers.stickers?.get(position)
        when (getItemViewType(position)) {
            TYPE_ANIMATED -> {
                val animatedHolder = holder as StickerAnimatedHolder
                animatedHolder.animation.fromNet(
                    item?.getAnimationByType(if (isNightSticker) "dark" else "light"),
                    false
                )
                animatedHolder.root.setOnClickListener {
                    if (item != null) {
                        stickerClickedListener?.onStickerClick(
                            item
                        )
                    }
                }
                animatedHolder.root.setOnLongClickListener {
                    animatedHolder.animation.startAnimation()
                    true
                }
            }

            TYPE_IMAGE -> {
                val normalHolder = holder as StickerHolder
                normalHolder.image.visibility = View.VISIBLE
                val url = item?.getImage(256, isNightSticker)?.url
                if (url.isNullOrEmpty()) {
                    with().cancelRequest(normalHolder.image)
                    normalHolder.image.setImageResource(R.drawable.ic_avatar_unknown)
                } else {
                    with()
                        .load(url) //.networkPolicy(NetworkPolicy.OFFLINE)
                        .tag(Constants.PICASSO_TAG)
                        .into(normalHolder.image)
                    normalHolder.root.setOnClickListener {
                        stickerClickedListener?.onStickerClick(
                            item
                        )
                    }
                }
            }

            else -> {
                val animatedHolder = holder as StickerAnimatedHolder
                animatedHolder.animation.fromNet(
                    item?.getAnimationByType(if (isNightSticker) "dark" else "light"),
                    false
                )
                animatedHolder.root.setOnClickListener {
                    if (item != null) {
                        stickerClickedListener?.onStickerClick(
                            item
                        )
                    }
                }
                animatedHolder.root.setOnLongClickListener {
                    animatedHolder.animation.startAnimation()
                    true
                }
            }
        }
    }

    override fun onViewRecycled(holder: RecyclerView.ViewHolder) {
        super.onViewRecycled(holder)
        if (holder is StickerAnimatedHolder) {
            holder.animation.releaseAnimation()
        }
    }

    override fun getItemCount(): Int {
        return stickers.stickers?.size.orZero()
    }

    internal class StickerHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val root: View = itemView.rootView
        val image: ImageView = itemView.findViewById(R.id.sticker)
    }

    internal class StickerAnimatedHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val root: View = itemView.rootView
        val animation: ThorVGLottieView = itemView.findViewById(R.id.sticker_animated)
    }

    companion object {
        const val TYPE_IMAGE = 0
        const val TYPE_ANIMATED = 1
    }

}