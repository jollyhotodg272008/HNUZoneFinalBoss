package com.example.hnuzonefinalboss // Your package name

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.hnuzonefinalboss.R
import com.example.hnuzonefinalboss.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // 1. Get NavController from the NavHostFragment
        // Use the ID from your FragmentContainerView
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment_container) as NavHostFragment
        navController = navHostFragment.navController

        // 2. Setup BottomNavigationView with NavController
        // Use the ID from your BottomNavigationView (View Binding will generate 'bottomNavView' from 'bottom_nav_view')
        binding.bottomNavView.setupWithNavController(navController) // If ID is bottom_nav_view, binding is bottomNavView

        // 3. Listen for destination changes to show/hide BottomNavigationView
        navController.addOnDestinationChangedListener { _, destination, _ ->
            // Ensure 'homeFragment' is the ID of your HomeFragment destination in your nav_graph.xml (or mobile_navigation.xml)
            if (destination.id == R.id.homefragment) { // Example: R.id.homeFragment
                binding.bottomNavView.visibility = View.GONE
            } else {
                binding.bottomNavView.visibility = View.VISIBLE
            }
        }
    }
}
    