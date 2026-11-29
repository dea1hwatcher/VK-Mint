package com.vkmint.android.fragment.audio.catalog_v2.sections.holders

import android.view.View
import com.vkmint.android.R
import com.vkmint.android.model.AbsModel

class SeparatorViewHolder(itemView: View) : IViewHolder(itemView) {
    override fun bind(position: Int, itemDataHolder: AbsModel, listContentType: String?) {}
    class Fabric : ViewHolderFabric {
        override fun create(view: View): IViewHolder {
            return SeparatorViewHolder(
                view
            )
        }

        override fun getLayout(): Int {
            return R.layout.item_catalog_v2_separator
        }
    }
}