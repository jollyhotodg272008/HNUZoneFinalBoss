package com.example.hnuzonefinalboss.ui.directory // Or a new 'data' package

import com.example.hnuzonefinalboss.R

// The class name should be "BuildingRepository", not "BuildingRepository.kt"
class BuildingRepository {

    // In a real app, this function might fetch data from a database or a network call.
    // For now, it just returns our hardcoded list.
    fun getBuildingLocations(): List<BuildingLocation> {
        return listOf(
            BuildingLocation(
                "gs",
                "Grade School",
                R.drawable.placeholder_gradeschool,
                LocationCategory.ACADEMICS,
                R.id.action_directoryFragment_to_placeholderDetailFragment, // This ID is now accessible
                "Details about Grade School..."
            ),
            BuildingLocation(
                "jhs",
                "Junior High",
                R.drawable.placeholder_juniorhigh,
                LocationCategory.ACADEMICS,
                R.id.action_directoryFragment_to_placeholderDetailFragment, // This ID is now accessible
                "Details about Junior High..."
            ),
            BuildingLocation(
                "shs",
                "Senior High",
                R.drawable.placeholder_seniorhigh,
                LocationCategory.ACADEMICS,
                R.id.action_directoryFragment_to_placeholderDetailFragment, // This ID is now accessible
                "Details about Senior High..."
            ),
            BuildingLocation(
                "admin",
                "Admin Office",
                R.drawable.placeholder_bates,
                LocationCategory.OFFICES,
                R.id.action_directoryFragment_to_placeholderDetailFragment, // This ID is now accessible
                "Details about Admin Office..."
            ),
            BuildingLocation(
                "bardergym",
                "Barder Gymnasium",
                R.drawable.placeholder_bardergym,
                LocationCategory.COURTS,
                R.id.action_directoryFragment_to_placeholderDetailFragment, // This ID is now accessible
                "Details about Gymnasium..."
            )
        )
    }
}
