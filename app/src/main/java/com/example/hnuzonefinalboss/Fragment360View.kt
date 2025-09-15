package com.example.hnuzonefinalboss

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.hnuzonefinalboss.databinding.Fragment360ViewBinding
import java.io.IOException

class Fragment360View : Fragment() {

    private var _binding: Fragment360ViewBinding? = null
    private val binding get() = _binding!!

    // Correctly defined Map for the spinner
    private val campusLocations = mapOf(
        "Select a Location..." to "",
        "Bates Building" to "bates_360.jpg",
        "Elementary Building" to "elementary_360.jpg",
        "Senior High School Building" to "shs_360.jpg"
    )

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = Fragment360ViewBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Setup Spinner
        val locationNames = campusLocations.keys.toList()
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, locationNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.building360Select.adapter = adapter

        // Set what happens when a user selects an item
        binding.building360Select.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedLocationName = locationNames[position]
                val imageFileName = campusLocations[selectedLocationName]

                if (!imageFileName.isNullOrEmpty()) {
                    load360Image(imageFileName)
                }
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // Do nothing
            }
        }
    }

    private fun load360Image(fileName: String) {
        try {
            // Look for the image in the correct assets subfolder
            val inputStream = requireContext().assets.open("360_images/$fileName")
            binding.photoView360.setImageStream(inputStream)
        } catch (e: IOException) {
            e.printStackTrace()
            Toast.makeText(requireContext(), "Error loading image: $fileName", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}