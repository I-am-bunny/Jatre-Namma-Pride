package com.jatre.nammapride.ui.lostandfound

import android.app.AlertDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.jatre.nammapride.R
import com.jatre.nammapride.data.MockDataRepository
import com.jatre.nammapride.databinding.FragmentLostFoundBinding
import com.jatre.nammapride.model.LostFoundItem

class LostFoundFragment : Fragment() {

    private var _binding: FragmentLostFoundBinding? = null
    private val binding get() = _binding!!

    private val items = MockDataRepository.getLostFoundItems().toMutableList()
    private lateinit var adapter: LostFoundAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLostFoundBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = LostFoundAdapter(items) { item ->
            showResolveDialog(item)
        }

        binding.recyclerLostFound.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerLostFound.adapter = adapter

        binding.fabAddItem.setOnClickListener {
            showAddItemDialog()
        }

        updateStats()
    }

    private fun updateStats() {
        val unresolved = items.count { !it.isResolved }
        binding.tvActiveCount.text = "$unresolved active reports"
    }

    private fun showResolveDialog(item: LostFoundItem) {
        if (item.isResolved) {
            Toast.makeText(requireContext(), "This item is already resolved.", Toast.LENGTH_SHORT).show()
            return
        }
        AlertDialog.Builder(requireContext())
            .setTitle("Mark as Resolved?")
            .setMessage("Mark \"${item.title}\" as resolved? This means the person/item has been found.")
            .setPositiveButton("Yes, Resolved") { _, _ ->
                val idx = items.indexOfFirst { it.id == item.id }
                if (idx != -1) {
                    items[idx] = item.copy(isResolved = true)
                    adapter.notifyItemChanged(idx)
                    updateStats()
                    Toast.makeText(requireContext(), "Marked as Resolved ✓", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showAddItemDialog() {
        val dialogView = LayoutInflater.from(requireContext())
            .inflate(R.layout.dialog_add_lost_found, null)

        AlertDialog.Builder(requireContext())
            .setTitle("Post Lost / Found Report")
            .setView(dialogView)
            .setPositiveButton("Post") { _, _ ->
                val title = dialogView.findViewById<EditText>(R.id.etTitle).text.toString()
                val desc = dialogView.findViewById<EditText>(R.id.etDescription).text.toString()
                val contact = dialogView.findViewById<EditText>(R.id.etContact).text.toString()
                val location = dialogView.findViewById<EditText>(R.id.etLocation).text.toString()
                val typeGroup = dialogView.findViewById<RadioGroup>(R.id.rgType)
                val type = if (typeGroup.checkedRadioButtonId == R.id.rbLost) "Lost" else "Found"

                if (title.isBlank()) {
                    Toast.makeText(requireContext(), "Please enter a title", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                val newItem = LostFoundItem(
                    id = System.currentTimeMillis().toString(),
                    title = "$type: $title",
                    description = desc,
                    contactNumber = contact,
                    type = type,
                    postedAt = "Just now",
                    isResolved = false,
                    location = location
                )
                items.add(0, newItem)
                adapter.notifyItemInserted(0)
                binding.recyclerLostFound.scrollToPosition(0)
                updateStats()
                Toast.makeText(requireContext(), "Report posted successfully!", Toast.LENGTH_SHORT).show()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
