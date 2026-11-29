package com.vkmint.android.fragment.search.dialogssearch

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso3.Transformation
import com.vkmint.android.Constants
import com.vkmint.android.R
import com.vkmint.android.fragment.search.dialogssearch.DialogPreviewAdapter.DialogPreviewHolder
import com.vkmint.android.ifNonNullNoEmpty
import com.vkmint.android.model.Conversation
import com.vkmint.android.nonNullNoEmpty
import com.vkmint.android.picasso.PicassoInstance.Companion.with
import com.vkmint.android.settings.CurrentTheme
import com.vkmint.android.util.Utils
import com.vkmint.android.util.ViewUtils.displayAvatar

class DialogPreviewAdapter(
    private var mData: List<Conversation>,
    private val actionListener: ActionListener
) :
    RecyclerView.Adapter<DialogPreviewHolder>() {
    private val mTransformation: Transformation = CurrentTheme.createTransformationForAvatar()
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DialogPreviewHolder {
        return DialogPreviewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_dialog_preview, parent, false)
        )
    }

    override fun onBindViewHolder(holder: DialogPreviewHolder, position: Int) {
        val item = mData[position]
        holder.mTitle.text = item.getDisplayTitle(holder.mTitle.context)
        val url = item.imageUrl
        if (url.nonNullNoEmpty()) {
            holder.EmptyAvatar.visibility = View.INVISIBLE
            displayAvatar(
                holder.mAvatar,
                mTransformation,
                item.imageUrl,
                Constants.PICASSO_TAG
            )
        } else {
            with().cancelRequest(holder.mAvatar)
            item.getDisplayTitle(holder.mAvatar.context).ifNonNullNoEmpty({
                holder.EmptyAvatar.visibility = View.VISIBLE
                var name = it
                if (name.length > 2) name = name.take(2)
                name = name.trim { it1 -> it1 <= ' ' }
                holder.EmptyAvatar.text = name
            }, {
                holder.EmptyAvatar.visibility = View.INVISIBLE
            })
            holder.mAvatar.setImageBitmap(
                mTransformation.localTransform(
                    Utils.createGradientChatImage(
                        200,
                        200,
                        item.id
                    )
                )
            )
        }
        holder.itemView.setOnClickListener { actionListener.onEntryClick(item) }
    }

    override fun getItemCount(): Int {
        return mData.size
    }

    fun setData(data: List<Conversation>) {
        mData = data
        notifyDataSetChanged()
    }

    interface ActionListener {
        fun onEntryClick(o: Conversation)
    }

    class DialogPreviewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val mAvatar: ImageView = itemView.findViewById(R.id.item_chat_avatar)
        val mTitle: TextView = itemView.findViewById(R.id.dialog_title)
        val EmptyAvatar: TextView = itemView.findViewById(R.id.empty_avatar_text)
    }

}