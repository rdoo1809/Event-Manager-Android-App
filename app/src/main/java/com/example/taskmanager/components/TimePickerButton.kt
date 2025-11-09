package com.example.taskmanager.components

import android.app.TimePickerDialog
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.platform.LocalContext
import java.time.LocalTime
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TimePickerButton(selectedTime: MutableState<LocalTime>) {
    val context = LocalContext.current
    val now = LocalTime.now()
    val formatter = DateTimeFormatter.ofPattern("HH:mm") // 24-hour format

    Button(onClick = {
        TimePickerDialog(
            context,
            { _, hourOfDay, minute ->
                selectedTime.value = LocalTime.of(hourOfDay, minute)
            },
            now.hour,
            now.minute,
            true // 24-hour format
        ).show()
    }) {
        Text(text = selectedTime.value.format(formatter))
    }
}