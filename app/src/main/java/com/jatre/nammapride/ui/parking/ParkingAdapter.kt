package com.jatre.nammapride.ui.parking

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.jatre.nammapride.R
import com.jatre.nammapride.model.ParkingZone

class ParkingAdapter(private val zones: List<ParkingZone>) :
    RecyclerView.Adapter<ParkingAdapter.ViewHolder>() {

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvEmoji: TextView = itemView.findViewById(R.id.tvZoneEmoji)
        val tvName: TextView = itemView.findViewById(R.id.tvZoneName)
        val tvDescription: TextView = itemView.findViewById(R.id.tvZoneDescription)
        val tvCapacity: TextView = itemView.findViewById(R.id.tvZoneCapacity)
        val tvStatus: TextView = itemView.findViewById(R.id.tvZoneStatus)
        val tvType: TextView = itemView.findViewById(R.id.tvZoneType)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_parking_zone, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val zone = zones[position]
        val ctx = holder.itemView.context

        holder.tvName.text = zone.name
        holder.tvDescription.text = zone.description
        holder.tvCapacity.text = "Capacity: ${zone.capacity}"
        holder.tvType.text = zone.type

        holder.tvEmoji.text = when (zone.type) {
            "Parking" -> "🅿️"
            "FirstAid" -> "🏥"
            "Entry" -> "🚪"
            "Exit" -> "🚨"
            else -> "📍"
        }

        val typeColor = when (zone.type) {
            "Parking" -> R.color.saffron_primary
            "FirstAid" -> R.color.lost_color
            "Entry" -> R.color.category_cultural
            "Exit" -> R.color.category_sports
            else -> R.color.saffron_primary
        }
        holder.tvType.setBackgroundColor(ContextCompat.getColor(ctx, typeColor))

        if (zone.isAvailable) {
            holder.tvStatus.text = "● Available"
            holder.tvStatus.setTextColor(ContextCompat.getColor(ctx, R.color.found_color))
        } else {
            holder.tvStatus.text = "● Full"
            holder.tvStatus.setTextColor(ContextCompat.getColor(ctx, R.color.lost_color))
        }
    }

    override fun getItemCount() = zones.size
}
