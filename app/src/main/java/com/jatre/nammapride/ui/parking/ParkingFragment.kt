package com.jatre.nammapride.ui.parking

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.jatre.nammapride.data.MockDataRepository
import com.jatre.nammapride.databinding.FragmentParkingBinding

class ParkingFragment : Fragment() {

    private var _binding: FragmentParkingBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentParkingBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val zones = MockDataRepository.getParkingZones()
        val adapter = ParkingAdapter(zones)

        binding.recyclerParking.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerParking.adapter = adapter

        val firstAidCount = zones.count { it.type == "FirstAid" && it.isAvailable }
        binding.tvFirstAidStatus.text = "$firstAidCount First-Aid Posts Active"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
