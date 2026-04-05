package com.example.ctrlcctrlv.domain.model

data class Event(
    val id: String,
    val title: String,
    val category: String, // e.g. "FOSS", "WEB", "CP"
    val date: String,     // e.g. "Apr 6"
    val timeRange: String,// e.g. "Apr 6 - Apr 17" or "6:00 PM - 8:30 PM"
    val duration: String, // e.g. "2.5 hrs"
    val isOnline: Boolean,
    val borderColorCode: Long // e.g. 0xFF4CAF50
)

data class Organizer(
    val name: String,
    val pictureUrl: String,
    val role: String
)
