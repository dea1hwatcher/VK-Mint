package com.vkmint.android.fragment.accounts

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso3.Transformation
import com.vkmint.android.Constants
import com.vkmint.android.R
import com.vkmint.android.model.Account
import com.vkmint.android.model.Peer
import com.vkmint.android.model.User
import dev.ragnarok.fenrir.module.FenrirNative
import com.vkmint.common.nonNullNoEmpty
import com.vkmint.common.orZero
import com.vkmint.android.settings.CurrentTheme
import com.vkmint.android.settings.Settings
import com.vkmint.common.toColor
import com.vkmint.android.util.UserInfoResolveUtil
import com.vkmint.android.util.ViewUtils.displayAvatar
import com.vkmint.android.util.ViewUtils.getOnlineIcon
import com.vkmint.android.view.OnlineView
import com.vkmint.common.view.natives.animation.ThorVGLottieView
import kotlin.math.abs

class AccountAdapter(
    private var data: List<Account>,
    private val callback: Callback
) : RecyclerView.Adapter<AccountAdapter.AccountHolder>() {
    private val transformation: Transformation = CurrentTheme.createTransformationForAvatar()
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AccountHolder {
        return AccountHolder(
            LayoutInflater.from(
                parent.context
            ).inflate(R.layout.item_account, parent, false)
        )
    }

    fun setData(data: List<Account>) {
        this.data = data
        notifyDataSetChanged()
    }

    fun getByPosition(position: Int): Account {
        return data[position]
    }

    fun checkPosition(position: Int): Boolean {
        return position >= 0 && data.size > position
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: AccountHolder, position: Int) {
        val account = getByPosition(position)
        val owner = account.owner
        if (owner == null) {
            holder.firstName.text = account.getOwnerObjectId().toString()
            displayAvatar(holder.avatar, transformation, null, Constants.PICASSO_TAG)
        } else {
            holder.firstName.text = owner.fullName
            displayAvatar(
                holder.avatar,
                transformation,
                owner.maxSquareAvatar,
                Constants.PICASSO_TAG
            )
        }
        if (owner is User) {
            val online = owner.isOnline
            if (owner.domain.nonNullNoEmpty()) {
                holder.domain.text = "@" + owner.domain
            } else {
                holder.domain.text = "@id" + account.getOwnerObjectId()
            }
            holder.tvLastTime.visibility = View.VISIBLE
            holder.tvLastTime.text =
                UserInfoResolveUtil.getUserActivityLine(holder.tvLastTime.context, owner, false)
            holder.tvLastTime.setTextColor(if (owner.isOnline) CurrentTheme.getColorPrimary(holder.tvLastTime.context) else STATUS_COLOR_OFFLINE)
            val iconRes = getOnlineIcon(
                online,
                owner.isOnlineMobile,
                owner.platform,
                owner.onlineApp
            )
            holder.vOnline.setIcon(iconRes.orZero())
            holder.vOnline.visibility = if (online) View.VISIBLE else View.GONE
        } else {
            if (Peer.isUser(account.getOwnerObjectId())) {
                holder.domain.text = "@id" + account.getOwnerObjectId()
            } else {
                holder.domain.text = "club" + abs(account.getOwnerObjectId())
            }
            holder.tvLastTime.visibility = View.GONE
            holder.vOnline.visibility = View.GONE
        }
        val isCurrent = account.getOwnerObjectId() == Settings.get()
            .accounts()
            .current
        holder.active.visibility = if (isCurrent) View.VISIBLE else View.INVISIBLE
        if (FenrirNative.isNativeLoaded) {
            if (isCurrent) {
                holder.active.fromRes(
                    com.vkmint.common.R.raw.select_check_box,
                    intArrayOf(
                        0x333333, CurrentTheme.getColorPrimary(
                            holder.active.context
                        ), 0x777777, CurrentTheme.getColorSecondary(holder.active.context)
                    )
                )
                holder.active.startAnimation()
            } else {
                holder.active.releaseAnimation()
            }
        } else {
            if (isCurrent) {
                holder.active.setImageResource(com.vkmint.common.R.drawable.check)
            }
        }
        holder.account.setOnClickListener { callback.onClick(account) }
    }

    override fun getItemCount(): Int {
        return data.size
    }

    interface Callback {
        fun onClick(account: Account)
    }

    class AccountHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val firstName: TextView = itemView.findViewById(R.id.first_name)
        val domain: TextView = itemView.findViewById(R.id.domain)
        val vOnline: OnlineView = itemView.findViewById(R.id.item_user_online)
        val tvLastTime: TextView = itemView.findViewById(R.id.last_time)
        val avatar: ImageView = itemView.findViewById(R.id.avatar)
        val active: ThorVGLottieView = itemView.findViewById(R.id.active)
        val account: View = itemView.findViewById(R.id.account_select)
    }

    companion object {
        private val STATUS_COLOR_OFFLINE = "#999999".toColor()
    }
}