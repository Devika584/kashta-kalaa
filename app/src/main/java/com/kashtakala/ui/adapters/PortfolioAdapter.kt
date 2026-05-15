package com.kashtakala.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kashtakala.R
import com.kashtakala.model.PortfolioItem

/**
 * RecyclerView Adapter for Portfolio
 */
class PortfolioAdapter(
    private var items: List<PortfolioItem>,
    private val onItemClick: (PortfolioItem) -> Unit,
    private val onDeleteClick: (PortfolioItem) -> Unit
) : RecyclerView.Adapter<PortfolioAdapter.PortfolioViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PortfolioViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_portfolio, parent, false)
        return PortfolioViewHolder(view)
    }

    override fun onBindViewHolder(holder: PortfolioViewHolder, position: Int) {
        val item = items[position]
        holder.bind(item)
    }

    override fun getItemCount(): Int = items.size

    fun updateItems(newItems: List<PortfolioItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    inner class PortfolioViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageView: ImageView = itemView.findViewById(R.id.portfolio_image)
        private val titleView: TextView = itemView.findViewById(R.id.portfolio_title)
        private val descriptionView: TextView = itemView.findViewById(R.id.portfolio_description)
        private val deleteButton: ImageView = itemView.findViewById(R.id.delete_button)

        fun bind(item: PortfolioItem) {
            titleView.text = item.title
            descriptionView.text = item.description

            // Load image using Glide
            Glide.with(itemView.context)
                .load(item.imageUri)
                .placeholder(R.drawable.ic_placeholder)
                .error(R.drawable.ic_error)
                .into(imageView)

            deleteButton.setOnClickListener {
                onDeleteClick(item)
            }

            itemView.setOnClickListener {
                onItemClick(item)
            }
        }
    }
}
