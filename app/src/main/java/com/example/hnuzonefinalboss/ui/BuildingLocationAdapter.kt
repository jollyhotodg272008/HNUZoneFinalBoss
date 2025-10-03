package com.example.hnuzonefinalboss.ui.directory // Adjust package name

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.hnuzonefinalboss.databinding.ItemBuildingLocationBinding // View Binding

class BuildingLocationsAdapter(
    private val onItemClicked: (BuildingLocation) -> Unit
) : ListAdapter<BuildingLocation, BuildingLocationsAdapter.BuildingViewHolder>(DiffCallback) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BuildingViewHolder {
        val binding = ItemBuildingLocationBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return BuildingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BuildingViewHolder, position: Int) {
        val currentBuilding = getItem(position)
        holder.bind(currentBuilding)
        holder.itemView.setOnClickListener {
            onItemClicked(currentBuilding)
        }
    }

    class BuildingViewHolder(private val binding: ItemBuildingLocationBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(building: BuildingLocation) {
            binding.imageBuilding.setImageResource(building.imageResId)
            binding.textBuildingName.text = building.name
        }
    }

    companion object {
        private val DiffCallback = object : DiffUtil.ItemCallback<BuildingLocation>() {
            override fun areItemsTheSame(oldItem: BuildingLocation, newItem: BuildingLocation): Boolean {
                return oldItem.id == newItem.id
            }

            override fun areContentsTheSame(oldItem: BuildingLocation, newItem: BuildingLocation): Boolean {
                return oldItem == newItem
            }
        }
    }
}
