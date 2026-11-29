package com.vkmint.android.fragment.audio.catalog_v2.sections.holders

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.vkmint.android.model.AbsModel

abstract class IViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
    abstract fun bind(position: Int, itemDataHolder: AbsModel, listContentType: String?)
}