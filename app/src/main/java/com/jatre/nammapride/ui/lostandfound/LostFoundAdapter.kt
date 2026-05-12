package com.jatre.nammapride.ui.lostandfound

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.jatre.nammapride.R
import com.jatre.nammapride.model.LostFoundItem

class LostFoundAdapter(
    private val items: MutableList<LostFoundItem>,
    private val onResolveClick: (LostFoundItem) -> Unit
) : RecyclerView.Adapter<LostFoundAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvType: TextView = itemView.findViewById(R.id.tvType)
        val tvTitle: TextView = itemView.findViewById(R.id.tvItemTitle)
        val tvDescription: TextView = itemView.findViewById(R.id.tvItemDescription)
        val tvContact: TextView = itemView.findViewById(R.id.tvContact)
        val tvLocation: TextView = itemView.findViewById(R.id.tvItemLocation)
        val tvPostedAt: TextView = itemView.findViewById(R.id.tvPostedAt)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val btnResolve: Button = itemView.findViewById(R.id.btnMarkResolved)
        val tvEmoji: TextView = itemView.findViewById(R.id.tvItemEmoji)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_lost_found, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        val ctx = holder.itemView.context

        holder.tvTitle.text = item.title
        holder.tvDescription.text = item.description
        holder.tvContact.text = "📞 ${item.contactNumber}"
        holder.tvLocation.text = "📍 ${item.location}"
        holder.tvPostedAt.text = "🕐 ${item.postedAt}"
        holder.tvType.text = item.type

        holder.tvEmoji.text = if (item.type == "Lost") "🔍" else "✅"

        if (item.type == "Lost") {
            holder.tvType.setBackgroundColor(ContextCompat.getColor(ctx, R.color.lost_color))
            holder.tvType.setTextColor(ContextCompat.getColor(ctx, android.R.color.white))
        } else {
            holder.tvType.setBackgroundColor(ContextCompat.getColor(ctx, R.color.found_color))
            holder.tvType.setTextColor(ContextCompat.getColor(ctx, android.R.color.white))
        }

        if (item.isResolved) {
            holder.tvStatus.visibility = View.VISIBLE
            holder.tvStatus.text = "✓ RESOLVED"
            holder.btnResolve.isEnabled = false
            holder.btnResolve.text = "Resolved"
            holder.btnResolve.alpha = 0.5f
        } else {
            holder.tvStatus.visibility = View.GONE
            holder.btnResolve.isEnabled = true
            holder.btnResolve.text = "Mark as Resolved"
            holder.btnResolve.alpha = 1.0f
        }

        holder.btnResolve.setOnClickListener {
            onResolveClick(item)
        }
    }

    override fun getItemCount() = items.size
}
