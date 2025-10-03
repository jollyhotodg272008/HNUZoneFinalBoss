package com.example.hnuzonefinalboss.ui.directory // Adjust package name as needed

// Define an enum for the filter categories
enum class LocationCategory {
    ACADEMICS, OFFICES, COURTS, ALL // ALL can be used if no filter is selected or for initial load
}

data class BuildingLocation(
    val id: String, // Unique ID for click handling or navigation
    val name: String,
    val imageResId: Int, // Drawable resource ID for the building image
    val category: LocationCategory,
    val navigationActionId: Int, // Nav action ID to navigate to its details screen
    val details: String // Simple details for now, or could be an ID to fetch more data
)
