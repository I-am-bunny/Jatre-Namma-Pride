package com.jatre.nammapride.ui.schedule

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.jatre.nammapride.data.MockDataRepository
import com.jatre.nammapride.model.ScheduleEvent

class ScheduleViewModel : ViewModel() {

    private val _events = MutableLiveData<List<ScheduleEvent>>()
    val events: LiveData<List<ScheduleEvent>> = _events

    private val _ongoingEvent = MutableLiveData<ScheduleEvent?>()
    val ongoingEvent: LiveData<ScheduleEvent?> = _ongoingEvent

    init {
        loadEvents()
    }

    private fun loadEvents() {
        val data = MockDataRepository.getScheduleEvents()
        _events.value = data
        _ongoingEvent.value = data.find { it.isOngoing }
        // TODO: Replace with Firestore real-time listener:
        // db.collection("events").addSnapshotListener { snapshot, _ ->
        //     _events.value = snapshot?.toObjects(ScheduleEvent::class.java)
        // }
    }
}
