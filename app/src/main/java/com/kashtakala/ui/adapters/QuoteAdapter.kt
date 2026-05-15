package com.kashtakala.ui.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.kashtakala.R
import com.kashtakala.model.Quote
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * RecyclerView Adapter for Saved Quotes
 */
class QuoteAdapter(
    private var quotes: List<Quote>,
    private val onQuoteClick: (Quote) -> Unit,
    private val onDeleteClick: (Quote) -> Unit
) : RecyclerView.Adapter<QuoteAdapter.QuoteViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): QuoteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_quote, parent, false)
        return QuoteViewHolder(view)
    }

    override fun onBindViewHolder(holder: QuoteViewHolder, position: Int) {
        val quote = quotes[position]
        holder.bind(quote)
    }

    override fun getItemCount(): Int = quotes.size

    fun updateQuotes(newQuotes: List<Quote>) {
        quotes = newQuotes
        notifyDataSetChanged()
    }

    inner class QuoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val quoteNameView: TextView = itemView.findViewById(R.id.quote_name)
        private val customerNameView: TextView = itemView.findViewById(R.id.customer_name)
        private val designNameView: TextView = itemView.findViewById(R.id.design_name)
        private val totalCostView: TextView = itemView.findViewById(R.id.total_cost)
        private val dateView: TextView = itemView.findViewById(R.id.quote_date)
        private val deleteButton: ImageView = itemView.findViewById(R.id.delete_button)

        fun bind(quote: Quote) {
            quoteNameView.text = quote.quoteName
            customerNameView.text = "Customer: ${quote.customerName}"
            designNameView.text = "Design: ${quote.designName}"
            totalCostView.text = "Total: ₹${String.format("%.2f", quote.roughTotal)}"

            // Format date
            val sdf = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
            dateView.text = sdf.format(Date(quote.createdAt))

            deleteButton.setOnClickListener {
                onDeleteClick(quote)
            }

            itemView.setOnClickListener {
                onQuoteClick(quote)
            }
        }
    }
}
