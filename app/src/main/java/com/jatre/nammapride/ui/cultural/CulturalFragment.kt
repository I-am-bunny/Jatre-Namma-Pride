package com.jatre.nammapride.ui.cultural

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.jatre.nammapride.data.MockDataRepository
import com.jatre.nammapride.databinding.FragmentCulturalBinding

class CulturalFragment : Fragment() {

    private var _binding: FragmentCulturalBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCulturalBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val stories = MockDataRepository.getCulturalStories()
        val adapter = CulturalAdapter(stories)

        binding.recyclerCultural.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerCultural.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
