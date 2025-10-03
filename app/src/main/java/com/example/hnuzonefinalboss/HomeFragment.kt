package com.example.hnuzonefinalboss

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.hnuzonefinalboss.databinding.FragmentHomeBinding // Make sure this matches your XML filename

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Example: You might want to use a specific font for the title if you have one
        // Typeface typeface = ResourcesCompat.getFont(requireContext(), R.font.your_custom_font);
        // binding.textAppNameHeader.setTypeface(typeface);


        binding.buttonMap.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_home_to_navigation_navigation_map) // Update action ID if necessary
        }

        binding.buttonStreetView.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_home_to_navigation_streetview) // Update action ID
        }

        binding.buttonInfo.setOnClickListener {
            findNavController().navigate(R.id.action_navigation_home_to_navigation_info2) // Update action ID
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
