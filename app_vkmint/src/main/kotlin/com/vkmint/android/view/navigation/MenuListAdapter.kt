package com.vkmint.android.view.navigation

import android.content.Context
import android.graphics.Color
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView
import com.squareup.picasso3.Transformation
import com.vkmint.android.R
import com.vkmint.android.fragment.base.RecyclerBindableAdapter
import com.vkmint.android.model.drawer.AbsMenuItem
import com.vkmint.android.model.drawer.IconMenuItem
import com.vkmint.android.model.drawer.NoIconMenuItem
import com.vkmint.android.model.drawer.RecentChat
import com.vkmint.android.picasso.PicassoInstance.Companion.with
import com.vkmint.android.settings.CurrentTheme
import com.vkmint.android.settings.Settings
import com.vkmint.android.util.Utils

class MenuListAdapter(
    context: Context,
    pageItems: MutableList<AbsMenuItem>,
    private val actionListener: ActionListener,
    private val paging: Boolean
) : RecyclerBindableAdapter<AbsMenuItem, RecyclerView.ViewHolder>(pageItems) {
    private val colorPrimary: Int = CurrentTheme.getColorPrimary(context)
    private val colorSecondaryContainer: Int = CurrentTheme.getColorSecondaryContainer(context)
    private val colorOnSecondaryContainer: Int = CurrentTheme.getColorOnSecondaryContainer(context)
    private val colorOnSurface: Int = CurrentTheme.getColorOnSurface(context)
    private val transformation: Transformation = CurrentTheme.createTransformationForAvatar()
    private val noStroke: Boolean = Settings.get().main().is_side_no_stroke
    override fun onBindItemViewHolder(
        viewHolder: RecyclerView.ViewHolder,
        position: Int,
        type: Int
    ) {
        val item = getItem(position)
        viewHolder.itemView.isSelected = item.isSelected
        when (type) {
            AbsMenuItem.TYPE_ICON -> if (paging || !noStroke) {
                bindIconHolder(viewHolder as NormalHolder, item as IconMenuItem)
            } else {
                bindIconNoStrokeHolder(viewHolder as NormalNoStrokeHolder, item as IconMenuItem)
            }

            AbsMenuItem.TYPE_RECENT_CHAT -> bindRecentChat(
                viewHolder as RecentChatHolder,
                item as RecentChat
            )

            AbsMenuItem.TYPE_WITHOUT_ICON -> bindWithoutIcon(
                viewHolder as NoIconHolder,
                item as NoIconMenuItem
            )
        }
    }

    private fun bindWithoutIcon(holder: NoIconHolder, item: NoIconMenuItem) {
        holder.txTitle.setText(item.title)
        holder.txTitle.setTextColor(if (item.isSelected) colorOnSecondaryContainer else colorOnSurface)
        holder.contentRoot.setOnClickListener { actionListener.onDrawerItemClick(item) }
        holder.contentRoot.setOnLongClickListener {
            actionListener.onDrawerItemLongClick(item)
            true
        }
    }

    private fun bindIconNoStrokeHolder(holder: NormalNoStrokeHolder, item: IconMenuItem) {
        holder.txtTitle.setText(item.title)
        holder.txtTitle.setTextColor(if (item.isSelected) colorOnSecondaryContainer else colorOnSurface)
        holder.tvCount.visibility = if (item.count > 0) View.VISIBLE else View.GONE
        holder.tvCount.text = String.format(Utils.appLocale, "%d", item.count)
        holder.tvCount.setTextColor(if (item.isSelected) colorOnSecondaryContainer else colorPrimary)
        holder.imgIcon.setImageResource(item.icon)
        holder.imgIcon.setColorFilter(if (item.isSelected) colorOnSecondaryContainer else colorOnSurface)
        holder.contentRoot.setBackgroundColor(if (item.isSelected) colorSecondaryContainer else Color.TRANSPARENT)
        holder.contentRoot.setOnClickListener { actionListener.onDrawerItemClick(item) }
        holder.contentRoot.setOnLongClickListener {
            actionListener.onDrawerItemLongClick(item)
            true
        }
    }

    private fun bindIconHolder(holder: NormalHolder, item: IconMenuItem) {
        holder.txtTitle.setText(item.title)
        holder.txtTitle.setTextColor(if (item.isSelected) colorOnSecondaryContainer else colorOnSurface)
        holder.tvCount.visibility = if (item.count > 0) View.VISIBLE else View.GONE
        holder.tvCount.text = String.format(Utils.appLocale, "%d", item.count)
        holder.tvCount.setTextColor(if (item.isSelected) colorOnSecondaryContainer else colorPrimary)
        holder.imgIcon.setImageResource(item.icon)
        holder.imgIcon.setColorFilter(if (item.isSelected) colorOnSecondaryContainer else colorOnSurface)
        holder.contentRoot.setCardBackgroundColor(if (item.isSelected) colorSecondaryContainer else Color.TRANSPARENT)
        holder.contentRoot.strokeWidth = 0
        holder.contentRoot.setOnClickListener { actionListener.onDrawerItemClick(item) }
        holder.contentRoot.setOnLongClickListener {
            actionListener.onDrawerItemLongClick(item)
            true
        }
    }

    private fun bindRecentChat(holder: RecentChatHolder, item: RecentChat) {
        holder.tvChatTitle.text = item.title
        holder.tvChatTitle.setTextColor(if (item.isSelected) colorOnSecondaryContainer else colorOnSurface)
        if (item.iconUrl.isNullOrEmpty()) {
            with()
                .load(R.drawable.ic_group_chat)
                .transform(transformation)
                .into(holder.ivChatImage)
        } else {
            with()
                .load(item.iconUrl)
                .transform(transformation)
                .into(holder.ivChatImage)
        }
        (holder.contentRoot as MaterialCardView).setCardBackgroundColor(if (item.isSelected) colorSecondaryContainer else Color.TRANSPARENT)
        holder.contentRoot.setOnClickListener { actionListener.onDrawerItemClick(item) }
        holder.contentRoot.setOnLongClickListener {
            actionListener.onDrawerItemLongClick(item)
            true
        }
    }

    override fun viewHolder(view: View, type: Int): RecyclerView.ViewHolder {
        return when (type) {
            AbsMenuItem.TYPE_DIVIDER -> DividerHolder(view)
            AbsMenuItem.TYPE_RECENT_CHAT -> RecentChatHolder(view)
            AbsMenuItem.TYPE_ICON -> if (paging || !noStroke) NormalHolder(view) else NormalNoStrokeHolder(
                view
            )

            AbsMenuItem.TYPE_WITHOUT_ICON -> NoIconHolder(view)
            else -> throw IllegalStateException()
        }
    }

    override fun layoutId(type: Int): Int {
        return when (type) {
            AbsMenuItem.TYPE_DIVIDER -> if (noStroke) R.layout.drawer_list_item_divider_no_stroke else R.layout.drawer_list_item_divider
            AbsMenuItem.TYPE_RECENT_CHAT -> R.layout.item_navigation_recents
            AbsMenuItem.TYPE_ICON -> if (paging) R.layout.item_navigation else if (noStroke) R.layout.drawer_list_item_no_stroke else R.layout.drawer_list_item
            AbsMenuItem.TYPE_WITHOUT_ICON -> R.layout.drawer_list_item_without_icon
            else -> throw IllegalStateException()
        }
    }

    override fun getItemType(position: Int): Int {
        return getItem(position - headersCount).type
    }

    interface ActionListener {
        fun onDrawerItemClick(item: AbsMenuItem)
        fun onDrawerItemLongClick(item: AbsMenuItem)
    }

    private class NormalHolder(view: View) : RecyclerView.ViewHolder(view) {
        val imgIcon: ImageView = view.findViewById(R.id.icon)
        val txtTitle: TextView = view.findViewById(R.id.title)
        val tvCount: TextView = view.findViewById(R.id.counter)
        val contentRoot: MaterialCardView = view.findViewById(R.id.content_root)
    }

    private class NormalNoStrokeHolder(view: View) :
        RecyclerView.ViewHolder(view) {
        val imgIcon: ImageView = view.findViewById(R.id.icon)
        val txtTitle: TextView = view.findViewById(R.id.title)
        val tvCount: TextView = view.findViewById(R.id.counter)
        val contentRoot: ViewGroup = view.findViewById(R.id.content_root)
    }

    private class DividerHolder(itemView: View) : RecyclerView.ViewHolder(
        itemView
    )

    private class RecentChatHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {
        val tvChatTitle: TextView = itemView.findViewById(R.id.title)
        val ivChatImage: ImageView = itemView.findViewById(R.id.avatar)
        val contentRoot: View = itemView.findViewById(R.id.content_root)
    }

    private class NoIconHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txTitle: TextView = view.findViewById(R.id.title)
        val contentRoot: View = view.findViewById(R.id.content_root)
    }
}