package com.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.kashtakala.databinding.FragmentPriceQuoteBinding
import com.kashtakala.db.AppDatabase
import com.kashtakala.model.Quote
import com.kashtakala.repository.QuoteRepository
import com.kashtakala.utils.PriceCalculator
import com.kashtakala.viewmodel.QuoteViewModel
import kotlinx.coroutines.launch

class PriceQuoteFragment : Fragment() {

    private var _binding: FragmentPriceQuoteBinding? = null
    private val binding get() = _binding!!
    
    private lateinit var viewModel: QuoteViewModel
    private var currentQuote: Quote? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPriceQuoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize Database and Repository
        val db = AppDatabase.getDatabase(requireContext())
        val repository = QuoteRepository(db.quoteDao())
        viewModel = QuoteViewModel(repository)

        setupCalculateButton()
        setupSaveButton()
    }

    private fun setupCalculateButton() {
        binding.calculateQuoteButton.setOnClickListener {
            val customerName = binding.customerNameInput.text.toString()
            val materialCostPerUnit = binding.materialCostInput.text.toString().toDoubleOrNull() ?: 0.0
            val laborCostPerUnit = binding.laborCostInput.text.toString().toDoubleOrNull() ?: 0.0
            val laborUnits = binding.laborUnitsInput.text.toString().toDoubleOrNull() ?: 0.0
            val notes = binding.notesInput.text.toString()

            if (customerName.isNotEmpty() && materialCostPerUnit > 0 && laborCostPerUnit > 0 && laborUnits > 0) {
                val materialCost = materialCostPerUnit
                val laborCost = PriceCalculator.calculateLaborCost(laborCostPerUnit, laborUnits)
                val roughTotal = PriceCalculator.calculateRoughTotal(materialCost, laborCost)

                displayQuoteResults(materialCost, laborCost, roughTotal)

                // Create quote object
                currentQuote = Quote(
                    customerName = customerName,
                    designId = 1, // Default, should be passed from previous fragment
                    designName = "Custom Design",
                    furnitureType = "Custom",
                    woodType = "Plywood",
                    length = 0.0,
                    width = 0.0,
                    height = 0.0,
                    squareFeet = 0.0,
                    cubicFeet = 0.0,
                    materialCostPerUnit = materialCostPerUnit,
                    materialCost = materialCost,
                    woodTypeDensity = 1.0,
                    laborCost = laborCostPerUnit,
                    totalLaborCost = laborCost,
                    roughTotal = roughTotal,
                    notes = notes
                )
            }
        }
    }

    private fun displayQuoteResults(materialCost: Double, laborCost: Double, total: Double) {
        binding.quoteResultsContainer.visibility = View.VISIBLE
        binding.materialCostResult.text = "Material Cost: ₹%.2f".format(materialCost)
        binding.laborCostResult.text = "Labor Cost: ₹%.2f".format(laborCost)
        binding.totalCostResult.text = "Total Rough Cost: ₹%.2f".format(total)
    }

    private fun setupSaveButton() {
        binding.saveQuoteButton.setOnClickListener {
            currentQuote?.let { quote ->
                viewLifecycleOwner.lifecycleScope.launch {
                    viewModel.saveQuote(quote)
                    // Show success message
                    android.widget.Toast.makeText(
                        requireContext(),
                        "Quote saved successfully!",
                        android.widget.Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
