package com.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.GridLayoutManager
import com.kashtakala.R
import com.kashtakala.databinding.FragmentDesignCatalogBinding
import com.kashtakala.db.AppDatabase
import com.kashtakala.model.Design
import com.kashtakala.repository.DesignRepository
import com.kashtakala.ui.adapters.DesignAdapter
import com.kashtakala.viewmodel.DesignViewModel
import kotlinx.coroutines.launch

class DesignCatalogFragment : Fragment() {

    private var _binding: FragmentDesignCatalogBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var designAdapter: DesignAdapter
    private lateinit var viewModel: DesignViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDesignCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize Database and Repository
        val db = AppDatabase.getDatabase(requireContext())
        val repository = DesignRepository(db.designDao())
        
        // Create ViewModel
        viewModel = DesignViewModel(repository)

        setupRecyclerView()
        loadDesigns()
        loadSampleDesigns()
    }

    private fun setupRecyclerView() {
        designAdapter = DesignAdapter(
            designs = emptyList(),
            onFavoriteClick = { design ->
                viewModel.toggleFavorite(design)
            },
            onDesignClick = { design ->
                // Handle design click - could open details
            }
        )

        binding.designsRecyclerView.apply {
            layoutManager = GridLayoutManager(context, 2)
            adapter = designAdapter
        }
    }

    private fun loadDesigns() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.allDesigns.collect { designs ->
                designAdapter.updateDesigns(designs)
            }
        }
    }

    private fun loadSampleDesigns() {
        viewLifecycleOwner.lifecycleScope.launch {
            // Add sample designs if database is empty
            val sampleDesigns = listOf(
                Design(1, "Modern Sofa", "Sleek and comfortable sofa", "Sofa", "android.resource://${requireContext().packageName}/drawable/ic_placeholder"),
                Design(2, "Wooden Bed", "Classic wooden bed frame", "Bed", "android.resource://${requireContext().packageName}/drawable/ic_placeholder"),
                Design(3, "Wall Cabinet", "Wall-mounted storage cabinet", "Cabinet", "android.resource://${requireContext().packageName}/drawable/ic_placeholder"),
                Design(4, "Floating Shelf", "Modern floating shelf", "Shelf", "android.resource://${requireContext().packageName}/drawable/ic_placeholder"),
                Design(5, "Dining Table", "Large wooden dining table", "Table", "android.resource://${requireContext().packageName}/drawable/ic_placeholder"),
                Design(6, "Office Desk", "Minimalist office desk", "Desk", "android.resource://${requireContext().packageName}/drawable/ic_placeholder")
            )

            sampleDesigns.forEach { design ->
                viewModel.insertDesign(design)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
