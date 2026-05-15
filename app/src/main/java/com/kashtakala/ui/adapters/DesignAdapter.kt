package com.kashtakala.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kashtakala.R
import com.kashtakala.model.Design

/**
 * RecyclerView Adapter for Design Catalog
 */
class DesignAdapter(
    private var designs: List<Design>,
    private val onFavoriteClick: (Design) -> Unit,
    private val onDesignClick: (Design) -> Unit
) : RecyclerView.Adapter<DesignAdapter.DesignViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DesignViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_design, parent, false)
        return DesignViewHolder(view)
    }

    override fun onBindViewHolder(holder: DesignViewHolder, position: Int) {
        val design = designs[position]
        holder.bind(design)
    }

    override fun getItemCount(): Int = designs.size

    fun updateDesigns(newDesigns: List<Design>) {
        designs = newDesigns
        notifyDataSetChanged()
    }

    inner class DesignViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.design_image)
        private val nameView: TextView = itemView.findViewById(R.id.design_name)
        private val categoryView: TextView = itemView.findViewById(R.id.design_category)
        private val favoriteButton: ImageView = itemView.findViewById(R.id.favorite_button)

        fun bind(design: Design) {
            nameView.text = design.name
            categoryView.text = design.category

            // Load image using Glide
            Glide.with(itemView.context)
                .load(design.imageUrl)
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_error)
                .into(imageView)

            // Update favorite button
            updateFavoriteButton(design.isFavorite)

            favoriteButton.setOnClickListener {
                onFavoriteClick(design)
            }

            itemView.setOnClickListener {
                onDesignClick(design)
            }
        }

        private fun updateFavoriteButton(isFavorite: Boolean) {
            favoriteButton.setImageResource(
                if (isFavorite) R.drawable.ic_favorite_filled
                else R.drawable.ic_favorite_outline
            )
        }
    }
}
