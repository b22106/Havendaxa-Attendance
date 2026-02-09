package com.example.havendaxa_attendance.ui.Screen

import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.havendaxa_attendance.R
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun ApplyLeave() {

    var leaveType by remember { mutableStateOf("") }
    val leaveOptions = listOf("Sick Leave", "Casual Leave", "Earned Leave", "Maternity Leave")
    var fromDate by remember { mutableStateOf("") }
    var toDate by remember { mutableStateOf("") }
    var showFromDatePicker by remember { mutableStateOf(false) }
    var showToDatePicker by remember { mutableStateOf(false) }

    var note by remember { mutableStateOf("") }

    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(18.dp))
        Text("Apply a Leave", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold,
            fontFamily = FontFamily(Font(R.font.raleway_rold))
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Type of Leave *", fontWeight = FontWeight.SemiBold, color = Color.Gray)

        DropdownMenuBox(
            label = "Select Leave Type",
            options = leaveOptions,
            selectedOption = leaveType,
            onOptionSelected = { leaveType = it }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("From Date *", fontWeight = FontWeight.SemiBold, color = Color.Gray)
        Spacer(modifier = Modifier.height(5.dp))
        OutlinedTextField(
            value = fromDate,
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                    .clickable(enabled = true, onClick = { showFromDatePicker = true })
                ,
            enabled = false,
            shape = RoundedCornerShape(15.dp),
            placeholder = { Text("Select From Date") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("To Date *", fontWeight = FontWeight.SemiBold, color = Color.Gray)
        Spacer(modifier = Modifier.height(5.dp))

        OutlinedTextField(
            value = toDate,
            onValueChange = {},
            modifier = Modifier
                .fillMaxWidth()
                .clickable(enabled = true, onClick = { showToDatePicker = true })
            ,
            enabled = false,
            shape = RoundedCornerShape(15.dp),
            placeholder = { Text("Select To Date") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text("Note *", fontWeight = FontWeight.SemiBold, color = Color.Gray)
        Spacer(modifier = Modifier.height(5.dp))
        OutlinedTextField(
            value = note,
            onValueChange = { note = it
                            showToDatePicker=false
                            showToDatePicker=false
                            },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
            ,
            placeholder = { Text(text="Reason for leave",
                             color = Color.Gray
            )
            },
            shape = RoundedCornerShape(15.dp),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                errorBorderColor = Color.Gray,
                unfocusedBorderColor = Color(0xFF126A8B),
                focusedBorderColor =  Color(0xFF126A8B),
            )
        )

        Spacer(modifier = Modifier.height(34.dp))

        Button(
            onClick = {
                // Handle submit logic
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .padding(horizontal = 10.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF126A8B),
                contentColor = Color.White
            )
        ) {
            Text(text="Apply", fontSize = 16.sp)
        }

        // DatePickers
        if (showFromDatePicker) {
            LaunchedEffect(Unit) {
                android.app.DatePickerDialog(
                    context,
                    { _, year, month, day ->
                        fromDate = "$day/${month + 1}/$year"
                        showFromDatePicker = false
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                ).apply {
                    datePicker.minDate = System.currentTimeMillis()
                }.show()
            }
        }

        if (showToDatePicker) {
            LaunchedEffect(Unit) {
                android.app.DatePickerDialog(
                    context,
                    { _, year, month, day ->
                        toDate = "$day/${month + 1}/$year"
                        showToDatePicker = false
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                ).apply {
                    datePicker.minDate = System.currentTimeMillis()
                }.show()
            }
        }


    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownMenuBox(
    label: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedOption,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .menuAnchor()
                .fillMaxWidth(),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                errorBorderColor = Color.Gray,
                unfocusedBorderColor = Color(0xFF126A8B),
                focusedBorderColor =  Color(0xFF126A8B),
            ),
            shape = RoundedCornerShape(15.dp),

            )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}


