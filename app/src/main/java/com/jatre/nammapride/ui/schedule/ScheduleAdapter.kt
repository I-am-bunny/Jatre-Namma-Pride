package com.jatre.nammapride.ui.schedule

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.jatre.nammapride.R
import com.jatre.nammapride.model.ScheduleEvent

class ScheduleAdapter(private val events: List<ScheduleEvent>) :
    RecyclerView.Adapter<ScheduleAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val card: CardView = itemView.findViewById(R.id.cardEvent)
        val tvTitle: TextView = itemView.findViewById(R.id.tvEventTitle)
        val tvTime: TextView = itemView.findViewById(R.id.tvEventTime)
        val tvLocation: TextView = itemView.findViewById(R.id.tvEventLocation)
        val tvCategory: TextView = itemView.findViewById(R.id.tvEventCategory)
        val tvOngoing: TextView = itemView.findViewById(R.id.tvOngoingBadge)
        val tvEmoji: TextView = itemView.findViewById(R.id.tvEventEmoji)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_schedule_event, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val event = events[position]
        holder.tvTitle.text = event.title
        holder.tvTime.text = "🕐 ${event.time}"
        holder.tvLocation.text = "📍 ${event.location}"
        holder.tvCategory.text = event.category

        holder.tvEmoji.text = when (event.category) {
            "Religious" -> "🛕"
            "Cultural" -> "🎭"
            "Sports" -> "🤼"
            "Fair" -> "🐄"
            else -> "🎪"
        }

        val ctx = holder.itemView.context
        if (event.isOngoing) {
            holder.tvOngoing.visibility = View.VISIBLE
            holder.card.setCardBackgroundColor(
                ContextCompat.getColor(ctx, R.color.ongoing_bg)
            )
        } else {
            holder.tvOngoing.visibility = View.GONE
            holder.card.setCardBackgroundColor(
                ContextCompat.getColor(ctx, R.color.card_background)
            )
        }

        val categoryColor = when (event.category) {
            "Religious" -> R.color.category_religious
            "Cultural" -> R.color.category_cultural
            "Sports" -> R.color.category_sports
            "Fair" -> R.color.category_fair
            else -> R.color.saffron_primary
        }
        holder.tvCategory.setBackgroundColor(ContextCompat.getColor(ctx, categoryColor))
    }

    override fun getItemCount() = events.size
}
