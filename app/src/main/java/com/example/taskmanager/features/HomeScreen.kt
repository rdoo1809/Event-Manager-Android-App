package com.example.taskmanager.features

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.taskmanager.components.EventCard
import dummyEvents
import androidx.compose.material3.ExperimentalMaterial3Api
import com.example.taskmanager.components.LocationDropdown

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(modifier: Modifier = Modifier) {
    // Category filter
    val categories = listOf("Music", "Sports", "Workshop", "Exhibition")
    var selectedCategory by remember { mutableStateOf<String?>(null) }

    // Location filter
    val locations = listOf("All Locations","Toronto", "Vancouver", "Montreal")
    val selectedLocation = remember { mutableStateOf<String?>("All Locations") }

    // Filter events based on selected category and location
    val filteredEvents = remember(selectedCategory, selectedLocation.value) {
        dummyEvents.filter { event ->
            val categoryMatch = selectedCategory?.let { event.category.contains(it) } ?: true
            val locationMatch = when (selectedLocation.value) {
                null, "All Locations" -> true
                else -> event.location == selectedLocation.value
            }
            categoryMatch && locationMatch
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        Column {
            Text(
                text = "All Events",
                style = MaterialTheme.typography.headlineMedium,
                modifier = Modifier.padding(8.dp)
            )

            // Category Filter
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(8.dp)
            ) {
                items(categories) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = {
                            selectedCategory = if (selectedCategory == category) null else category
                        },
                        label = { Text(category) }
                    )
                }
            }

            // Location Dropdown
            LocationDropdown(locations = locations, selectedLocation = selectedLocation)

            // Event list
            LazyColumn(modifier = Modifier.padding(8.dp)) {
                items(filteredEvents) { event ->
                    EventCard(event = event)
                }
            }
        }
    }
}