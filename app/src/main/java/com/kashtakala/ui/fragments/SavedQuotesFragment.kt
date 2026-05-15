package com.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.kashtakala.databinding.FragmentSavedQuotesBinding
import com.kashtakala.db.AppDatabase
import com.kashtakala.repository.QuoteRepository
import com.kashtakala.ui.adapters.QuoteAdapter
import com.kashtakala.viewmodel.QuoteViewModel
import kotlinx.coroutines.launch

class SavedQuotesFragment : Fragment() {

    private var _binding: FragmentSavedQuotesBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var quoteAdapter: QuoteAdapter
    private lateinit var viewModel: QuoteViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSavedQuotesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize Database and Repository
        val db = AppDatabase.getDatabase(requireContext())
        val repository = QuoteRepository(db.quoteDao())
        viewModel = QuoteViewModel(repository)

        setupRecyclerView()
        loadQuotes()
    }

    private fun setupRecyclerView() {
        quoteAdapter = QuoteAdapter(
            quotes = emptyList(),
            onQuoteClick = { quote ->
                // Handle quote click
            },
            onDeleteClick = { quote ->
                viewLifecycleOwner.lifecycleScope.launch {
                    viewModel.deleteQuote(quote)
                }
            }
        )

        binding.quotesRecyclerView.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = quoteAdapter
        }
    }

    private fun loadQuotes() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.quotesSortedByDate.collect { quotes ->
                quoteAdapter.updateQuotes(quotes)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
