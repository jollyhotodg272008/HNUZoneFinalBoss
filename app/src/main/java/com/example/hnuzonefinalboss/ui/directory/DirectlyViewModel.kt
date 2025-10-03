package com.example.hnuzonefinalboss.ui.directory // Make sure this package is correct

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.hnuzonefinalboss.R
import com.example.hnuzonefinalboss.ui.directory.BuildingLocation
import com.example.hnuzonefinalboss.ui.directory.LocationCategory

class DirectoryViewModel(application: Application) : AndroidViewModel(application) {

    // Use LiveData to hold the list. The Fragment observes this for changes.
    private val _filteredBuildings = MutableLiveData<List<BuildingLocation>>()
    val filteredBuildings: LiveData<List<BuildingLocation>> = _filteredBuildings

    private val allBuildingLocations = mutableListOf<BuildingLocation>()
    private var currentFilter: LocationCategory = LocationCategory.ALL

    init {
        loadBuildingData()
        filterAndDisplayBuildings() // Post initial list
    }

    private fun loadBuildingData() {
        // This data loading logic is moved from the Fragment
        allBuildingLocations.clear()
        allBuildingLocations.addAll(
            listOf(
                // Now these R.drawable and R.id references will work correctly
                BuildingLocation(
                    "gs",
                    "Grade School",
                    imageResId = R.drawable.placeholder_gradeschool, // Correct R file is used
                    category = LocationCategory.ACADEMICS,
                    navigationActionId = R.id.action_directoryFragment_to_placeholderDetailFragment,
                    details = "Details about Grade School..."
                ),
                BuildingLocation(
                    "jhs",
                    "Junior High",
                    imageResId = R.drawable.placeholder_juniorhigh, // Correct R file is used
                    category = LocationCategory.ACADEMICS,
                    navigationActionId = R.id.action_directoryFragment_to_placeholderDetailFragment,
                    details = "Details about Junior High..."
                ),
                // Add your other buildings here...
                BuildingLocation(
                    "shs",
                    "Senior High",
                    imageResId = R.drawable.placeholder_seniorhigh,
                    category = LocationCategory.ACADEMICS,
                    navigationActionId = R.id.action_directoryFragment_to_placeholderDetailFragment,
                    details = "Details about Senior High..."
                ),
                BuildingLocation(
                    "admin",
                    "Admin Office",
                    imageResId = R.drawable.placeholder_bates,
                    category = LocationCategory.OFFICES,
                    navigationActionId = R.id.action_directoryFragment_to_placeholderDetailFragment,
                    details = "Details about Admin Office..."
                ),
                BuildingLocation(
                    "bardergym",
                    "Barder Gymnasium",
                    imageResId = R.drawable.placeholder_bardergym,
                    category = LocationCategory.COURTS,
                    navigationActionId = R.id.action_directoryFragment_to_placeholderDetailFragment,
                    details = "Details about Gymnasium..."
                )
            )
        )
    }

    fun setFilter(category: LocationCategory) {
        currentFilter = category
        filterAndDisplayBuildings()
    }

    private fun filterAndDisplayBuildings() {
        val filteredList = if (currentFilter == LocationCategory.ALL) {
            allBuildingLocations
        } else {
            allBuildingLocations.filter { it.category == currentFilter }
        }
        _filteredBuildings.postValue(filteredList)
        Log.d("DirectoryViewModel", "Filter: $currentFilter, Count: ${filteredList.size}")
    }
}
