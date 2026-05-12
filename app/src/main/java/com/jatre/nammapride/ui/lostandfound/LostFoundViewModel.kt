package com.jatre.nammapride.ui.lostandfound

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.jatre.nammapride.data.MockDataRepository
import com.jatre.nammapride.model.LostFoundItem

class LostFoundViewModel : ViewModel() {

    private val _items = MutableLiveData<MutableList<LostFoundItem>>()
    val items: LiveData<MutableList<LostFoundItem>> = _items

    init {
        _items.value = MockDataRepository.getLostFoundItems().toMutableList()
    }

    fun markResolved(itemId: String) {
        val list = _items.value ?: return
        val idx = list.indexOfFirst { it.id == itemId }
        if (idx != -1) {
            list[idx] = list[idx].copy(isResolved = true)
            _items.value = list
        }
        // TODO: Firestore update:
        // db.collection("lostfound").document(itemId).update("resolved", true)
    }

    fun addItem(item: LostFoundItem) {
        val list = _items.value ?: mutableListOf()
        list.add(0, item)
        _items.value = list
        // TODO: Firestore add:
        // db.collection("lostfound").add(item)
    }

    fun getActiveCount(): Int = _items.value?.count { !it.isResolved } ?: 0
}
