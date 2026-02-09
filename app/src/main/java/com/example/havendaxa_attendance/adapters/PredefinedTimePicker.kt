package com.example.havendaxa_attendance.adapters

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class) // Ensure this OptIn is present
@Composable
fun PredefinedTimePicker(
    modifier: Modifier = Modifier,
    label: String = "Meeting Time",
    timeSlots: List<String> = listOf(
        "09:00", "09:30", "10:00", "10:30", "11:00", "11:30",
        "12:00", "12:30", "13:00", "13:30", "14:00", "14:30",
        "15:00", "15:30", "16:00", "16:30", "17:00", "17:30"
    ),
    selectedTime: String,
    onTimeSelected: (String) -> Unit,
    placeholder: String = "Select Time"
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        OutlinedTextField(
            value = selectedTime.ifEmpty { placeholder },
            onValueChange = { /* Not directly editable */ },
            readOnly = true,
            label = { Text(label) },
            trailingIcon = {
                Icon(
                    imageVector = Icons.Filled.ArrowDropDown, // Ensure this icon is available
                    contentDescription = "Dropdown arrow"
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFF01567C), // Matches your app's theme color
                unfocusedBorderColor = Color.LightGray
            ),
            shape = RoundedCornerShape(12.dp), // Matches your app's styling
            modifier = Modifier
                .menuAnchor() // Important: This anchors the dropdown menu
                .fillMaxWidth()
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.background(Color.White) // Optional: set background for dropdown
        ) {
            timeSlots.forEach { time ->
                DropdownMenuItem(
                    text = { Text(time, color = Color.Black) }, // Ensure text color is suitable
                    onClick = {
                        onTimeSelected(time)
                        expanded = false
                    },
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp)
                )
            }
        }
    }
}