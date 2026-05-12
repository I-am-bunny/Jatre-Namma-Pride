package com.jatre.nammapride.ui.schedule

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.jatre.nammapride.data.MockDataRepository
import com.jatre.nammapride.databinding.FragmentScheduleBinding

class ScheduleFragment : Fragment() {

    private var _binding: FragmentScheduleBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentScheduleBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val events = MockDataRepository.getScheduleEvents()
        val adapter = ScheduleAdapter(events)

        binding.recyclerSchedule.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerSchedule.adapter = adapter

        val ongoing = events.find { it.isOngoing }
        if (ongoing != null) {
            binding.cardLiveEvent.visibility = View.VISIBLE
            binding.tvLiveEventTitle.text = ongoing.title
            binding.tvLiveEventTime.text = ongoing.time
            binding.tvLiveEventLocation.text = ongoing.location
        } else {
            binding.cardLiveEvent.visibility = View.GONE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
