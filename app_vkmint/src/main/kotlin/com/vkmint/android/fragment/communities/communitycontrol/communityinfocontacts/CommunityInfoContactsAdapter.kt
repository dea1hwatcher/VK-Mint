package com.vkmint.android.fragment.communities.communitycontrol.communityinfocontacts

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso3.Transformation
import com.vkmint.android.Constants
import com.vkmint.android.R
import com.vkmint.android.ifNonNull
import com.vkmint.android.model.Manager
import com.vkmint.android.model.User
import com.vkmint.android.orZero
import com.vkmint.android.settings.CurrentTheme
import com.vkmint.android.util.ViewUtils.displayAvatar
import com.vkmint.android.util.ViewUtils.getOnlineIcon
import com.vkmint.android.view.OnlineView

class CommunityInfoContactsAdapter(private var users: List<Manager>) :
    RecyclerView.Adapter<CommunityInfoContactsAdapter.Holder>() {
    private val transformation: Transformation = CurrentTheme.createTransformationForAvatar()
    private var actionListener: ActionListener? = null
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): Holder {
        return Holder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.item_community_manager, parent, false)
        )
    }

    fun setActionListener(actionListener: ActionListener?) {
        this.actionListener = actionListener
    }

    override fun onBindViewHolder(holder: Holder, position: Int) {
        val manager = users[position]
        val user = manager.user
        holder.name.text = user?.fullName
        displayAvatar(holder.avatar, transformation, user?.maxSquareAvatar, Constants.PICASSO_TAG)
        val onlineRes =
            getOnlineIcon(
                user?.isOnline == true,
                user?.isOnlineMobile == true,
                user?.platform.orZero(),
                user?.onlineApp.orZero()
            )
        if (onlineRes != null) {
            holder.onlineView.setIcon(onlineRes)
            holder.onlineView.visibility = View.VISIBLE
        } else {
            holder.onlineView.visibility = View.GONE
        }
        manager.contactInfo?.description.ifNonNull({
            holder.role.text = it
        }, {
            holder.role.setText(R.string.role_unknown)
        })
        holder.itemView.setOnClickListener {
            if (user != null) {
                actionListener?.onManagerClick(user)
            }
        }
    }

    override fun getItemCount(): Int {
        return users.size
    }

    fun setData(data: List<Manager>) {
        users = data
        notifyDataSetChanged()
    }

    interface ActionListener {
        fun onManagerClick(manager: User)
    }

    class Holder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val avatar: ImageView = itemView.findViewById(R.id.avatar)
        val onlineView: OnlineView = itemView.findViewById(R.id.online)
        val name: TextView = itemView.findViewById(R.id.name)
        val role: TextView = itemView.findViewById(R.id.role)
    }
}