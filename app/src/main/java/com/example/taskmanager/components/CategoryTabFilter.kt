package com.example.taskmanager.components

import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.fillMaxWidth

@Composable
fun CategoryTabFilter(
    categories: List<String>,   //list of catogires to display as chips
    selectedCategory: String?,  //currently selected category - set by event below
    onCategorySelected: (String?) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        items(categories) { category ->
            //each category gets a chip
            FilterChip(
                selected = selectedCategory == category,
                onClick = {
                    //toggles selected on/off on click
                    onCategorySelected(if (selectedCategory == category) null else category)
                },
                label = { Text(category) }
            )
        }
    }
}