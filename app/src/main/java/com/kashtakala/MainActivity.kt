package com.kashtakala

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.commit
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.kashtakala.ui.fragments.DesignCatalogFragment
import com.kashtakala.ui.fragments.MaterialEstimatorFragment
import com.kashtakala.ui.fragments.SavedQuotesFragment
import com.kashtakala.ui.fragments.PortfolioFragment
import com.kashtakala.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        // Set default fragment
        if (savedInstanceState == null) {
            loadFragment(DesignCatalogFragment())
        }

        // Setup bottom navigation
        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { menuItem ->
            when (menuItem.itemId) {
                R.id.nav_design_catalog -> {
                    loadFragment(DesignCatalogFragment())
                    true
                }
                R.id.nav_material_estimator -> {
                    loadFragment(MaterialEstimatorFragment())
                    true
                }
                R.id.nav_saved_quotes -> {
                    loadFragment(SavedQuotesFragment())
                    true
                }
                R.id.nav_portfolio -> {
                    loadFragment(PortfolioFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: androidx.fragment.app.Fragment) {
        supportFragmentManager.commit {
            replace(R.id.fragment_container, fragment)
            addToBackStack(null)
        }
    }
}
