package com.example.taskmanager.components

import android.app.DatePickerDialog
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.platform.LocalContext
import java.time.LocalDate

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun DatePickerButton(selectedDate: MutableState<LocalDate>) {
    val context = LocalContext.current
    val today = LocalDate.now()

    Button(onClick = {
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                selectedDate.value = LocalDate.of(year, month + 1, dayOfMonth)
            },
            today.year,
            today.monthValue - 1,
            today.dayOfMonth
        ).show()
    }) {
        Text(text = "Select a Date")
    }
}