package com.jatre.nammapride.ui.cultural

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.jatre.nammapride.R
import com.jatre.nammapride.model.CulturalStory

class CulturalAdapter(private val stories: List<CulturalStory>) :
    RecyclerView.Adapter<CulturalAdapter.ViewHolder>() {

    private val expandedIds = mutableSetOf<String>()

    inner class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvEmoji: TextView = itemView.findViewById(R.id.tvStoryEmoji)
        val tvTitle: TextView = itemView.findViewById(R.id.tvStoryTitle)
        val tvStory: TextView = itemView.findViewById(R.id.tvStoryText)
        val tvLegend: TextView = itemView.findViewById(R.id.tvLegendText)
        val tvLegendLabel: TextView = itemView.findViewById(R.id.tvLegendLabel)
        val tvReadMore: TextView = itemView.findViewById(R.id.tvReadMore)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cultural_story, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val story = stories[position]
        holder.tvEmoji.text = story.imageEmoji
        holder.tvTitle.text = story.title
        holder.tvStory.text = story.story

        val isExpanded = expandedIds.contains(story.id)

        if (isExpanded) {
            holder.tvLegend.visibility = View.VISIBLE
            holder.tvLegendLabel.visibility = View.VISIBLE
            holder.tvLegend.text = story.legend
            holder.tvReadMore.text = "▲ Show less"
        } else {
            holder.tvLegend.visibility = View.GONE
            holder.tvLegendLabel.visibility = View.GONE
            holder.tvReadMore.text = "▼ Read the Legend"
        }

        holder.tvReadMore.setOnClickListener {
            if (expandedIds.contains(story.id)) {
                expandedIds.remove(story.id)
            } else {
                expandedIds.add(story.id)
            }
            notifyItemChanged(position)
        }
    }

    override fun getItemCount() = stories.size
}
