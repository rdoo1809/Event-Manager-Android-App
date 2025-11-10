package com.example.taskmanager.data

import java.time.LocalDateTime
import java.util.Collections.emptyList

data class Event (
    val title: String,
    val imageRes: Int,
    val category: List<String> = emptyList(),
    val dateTime: LocalDateTime,
    val location: String,
    val description: String,
    val price: Double
)