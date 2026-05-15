package com.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.kashtakala.databinding.FragmentPortfolioBinding
import com.kashtakala.db.AppDatabase
import com.kashtakala.repository.PortfolioRepository
import com.kashtakala.ui.adapters.PortfolioAdapter
import com.kashtakala.viewmodel.PortfolioViewModel
import kotlinx.coroutines.launch

class PortfolioFragment : Fragment() {

    private var _binding: FragmentPortfolioBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var portfolioAdapter: PortfolioAdapter
    private lateinit var viewModel: PortfolioViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPortfolioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize Database and Repository
        val db = AppDatabase.getDatabase(requireContext())
        val repository = PortfolioRepository(db.portfolioDao())
        viewModel = PortfolioViewModel(repository)

        setupRecyclerView()
        loadPortfolioItems()
        setupAddPhotoButton()
    }

    private fun setupRecyclerView() {
        portfolioAdapter = PortfolioAdapter(
            items = emptyList(),
            onItemClick = { item ->
                // Handle item click
            },
            onDeleteClick = { item ->
                viewLifecycleOwner.lifecycleScope.launch {
                    viewModel.deletePortfolioItem(item)
                }
            }
        )

        binding.portfolioRecyclerView.apply {
            layoutManager = GridLayoutManager(context, 2)
            adapter = portfolioAdapter
        }
    }

    private fun loadPortfolioItems() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.portfolioItemsSortedByDate.collect { items ->
                portfolioAdapter.updateItems(items)
            }
        }
    }

    private fun setupAddPhotoButton() {
        binding.addPortfolioButton.setOnClickListener {
            // TODO: Implement photo picker and upload
            android.widget.Toast.makeText(
                requireContext(),
                "Photo picker coming soon!",
                android.widget.Toast.LENGTH_SHORT
            ).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
