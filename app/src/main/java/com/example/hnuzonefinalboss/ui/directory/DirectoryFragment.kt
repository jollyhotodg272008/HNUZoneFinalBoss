package com.example.hnuzonefinalboss.ui.directory // Adjust package name

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.hnuzonefinalboss.R // Your R file
import com.example.hnuzonefinalboss.databinding.FragmentDirectoryBinding // View Binding
import com.google.android.material.chip.Chip

class DirectoryFragment : Fragment() {

    private var _binding: FragmentDirectoryBinding? = null
    private val binding get() = _binding!!

    private lateinit var buildingAdapter: BuildingLocationsAdapter
    private val allBuildingLocations = mutableListOf<BuildingLocation>()
    private var currentFilter: LocationCategory = LocationCategory.ALL

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDirectoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        loadBuildingData() // Load initial full list
        setupFilterChips()

        // Initially filter based on the "All" chip being checked
        filterAndDisplayBuildings()
    }

    private fun setupRecyclerView() {
        // Initialize the adapter. The block of code inside the curly braces `{}`
        // is the click listener. It defines what happens when a user taps
        // on a building in the grid.
        buildingAdapter = BuildingLocationsAdapter { building ->
            // 'building' is the specific BuildingLocation object that the user clicked.
            // It holds all the data for that item, including the navigationActionId.

            // Use the NavController to navigate to the detail screen.
            // The .navigate() function takes the ID of the navigation action we want to perform.
            findNavController().navigate(building.navigationActionId)
        }

        // Configure the RecyclerView.
        binding.recyclerViewBuildings.apply {
            // Set the layout manager to a grid with 2 columns.
            layoutManager = GridLayoutManager(context, 2)

            // Attach the adapter to the RecyclerView.
            adapter = buildingAdapter
        }
    }


    private fun loadBuildingData() {
        // Replace with your actual data source (database, network, hardcoded list)
        // Ensure you have navigation actions defined (e.g., action_directoryFragment_to_gradeSchoolFragment)
        // and these R.id values are correct.
        allBuildingLocations.clear()
        allBuildingLocations.addAll(
            listOf(
                BuildingLocation("gs", "Grade School", R.drawable.placeholder_gradeschool, LocationCategory.ACADEMICS, R.id.action_directoryFragment_to_placeholderDetailFragment, "Details about Grade School..."),
                BuildingLocation("jhs", "Junior High", R.drawable.placeholder_juniorhigh, LocationCategory.ACADEMICS, R.id.action_directoryFragment_to_placeholderDetailFragment, "Details about Junior High..."),
                BuildingLocation("shs", "Senior High", R.drawable.placeholder_seniorhigh, LocationCategory.ACADEMICS, R.id.action_directoryFragment_to_placeholderDetailFragment, "Details about Senior High..."),
                BuildingLocation("admin", "Admin Office", R.drawable.placeholder_bates, LocationCategory.OFFICES, R.id.action_directoryFragment_to_placeholderDetailFragment, "Details about Admin Office..."),
                BuildingLocation("bardergym", " Barder Gymnasium", R.drawable.placeholder_bardergym, LocationCategory.COURTS, R.id.action_directoryFragment_to_placeholderDetailFragment, "Details about Gymnasium...")
                // Add all your buildings here
            )
        )
    }

    private fun setupFilterChips() {
        binding.chipGroupFilters.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isEmpty()) {
                // If nothing is checked, (e.g. user unchecks the only checked chip)
                // you might want to default to "All" or handle it as no filter.
                // For this setup with selectionRequired=false, this can happen if all are unchecked.
                // We'll select "All" chip programmatically if no chip is selected.
                currentFilter = LocationCategory.ALL
                binding.chipAll.isChecked = true // Re-check "All" if nothing else is
            } else {
                val checkedChipId = checkedIds[0] // Since it's singleSelection
                currentFilter = when (checkedChipId) {
                    R.id.chip_academics -> LocationCategory.ACADEMICS
                    R.id.chip_offices -> LocationCategory.OFFICES
                    R.id.chip_courts -> LocationCategory.COURTS
                    R.id.chip_all -> LocationCategory.ALL
                    else -> LocationCategory.ALL
                }
            }
            filterAndDisplayBuildings()
        }
    }

    private fun filterAndDisplayBuildings() {
        val filteredList = if (currentFilter == LocationCategory.ALL) {
            allBuildingLocations
        } else {
            allBuildingLocations.filter { it.category == currentFilter }
        }
        buildingAdapter.submitList(filteredList)
        Log.d("DirectoryFragment", "Filter: $currentFilter, Count: ${filteredList.size}")
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
