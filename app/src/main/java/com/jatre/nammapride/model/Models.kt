package com.jatre.nammapride.model

data class ScheduleEvent(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val time: String = "",
    val location: String = "",
    val category: String = "",   // "Religious", "Cultural", "Sports", "Fair"
    val isOngoing: Boolean = false,
    val iconRes: Int = 0
)

data class LostFoundItem(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val contactNumber: String = "",
    val type: String = "Lost",   // "Lost" or "Found"
    val imageUrl: String = "",
    val postedAt: String = "",
    val isResolved: Boolean = false,
    val location: String = ""
)

data class ParkingZone(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val capacity: String = "",
    val type: String = "",   // "Parking", "FirstAid", "Entry", "Exit"
    val isAvailable: Boolean = true
)

data class CulturalStory(
    val id: String = "",
    val title: String = "",
    val story: String = "",
    val legend: String = "",
    val imageEmoji: String = ""
)
