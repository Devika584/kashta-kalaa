package com.kashtakala.ui.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import com.kashtakala.databinding.FragmentMaterialEstimatorBinding
import com.kashtakala.utils.MaterialCalculator
import com.kashtakala.utils.PriceCalculator

class MaterialEstimatorFragment : Fragment() {

    private var _binding: FragmentMaterialEstimatorBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMaterialEstimatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupSpinners()
        setupCalculateButton()
        setupProceedButton()
    }

    private fun setupSpinners() {
        // Furniture Type Spinner
        val furnitureTypes = MaterialCalculator.getAvailableFurnitureTypes()
        val furnitureAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            furnitureTypes
        )
        furnitureAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.furnitureTypeSpinner.adapter = furnitureAdapter

        // Wood Type Spinner
        val woodTypes = MaterialCalculator.getAvailableWoodTypes()
        val woodAdapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            woodTypes
        )
        woodAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.woodTypeSpinner.adapter = woodAdapter
    }

    private fun setupCalculateButton() {
        binding.calculateButton.setOnClickListener {
            val length = binding.lengthInput.text.toString().toDoubleOrNull() ?: 0.0
            val width = binding.widthInput.text.toString().toDoubleOrNull() ?: 0.0
            val height = binding.heightInput.text.toString().toDoubleOrNull() ?: 0.0
            val woodType = binding.woodTypeSpinner.selectedItem.toString()

            if (length > 0 && width > 0 && height > 0) {
                val squareFeet = MaterialCalculator.calculateSquareFeet(length, width)
                val cubicFeet = MaterialCalculator.calculateCubicFeet(length, width, height)
                val materialRequired = MaterialCalculator.calculateMaterialWithDensity(squareFeet, woodType)

                displayResults(squareFeet, cubicFeet, materialRequired)
            }
        }
    }

    private fun displayResults(squareFeet: Double, cubicFeet: Double, materialRequired: Double) {
        binding.resultsContainer.visibility = View.VISIBLE
        binding.squareFeetResult.text = "Square Feet: %.2f sq ft".format(squareFeet)
        binding.cubicFeetResult.text = "Cubic Feet: %.2f cu ft".format(cubicFeet)
        binding.materialRequiredResult.text = "Material Required: %.2f units".format(materialRequired)
    }

    private fun setupProceedButton() {
        binding.proceedToQuoteButton.setOnClickListener {
            // Navigate to Price Quote Fragment
            parentFragmentManager.beginTransaction()
                .replace(com.kashtakala.R.id.fragment_container, PriceQuoteFragment())
                .addToBackStack(null)
                .commit()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
