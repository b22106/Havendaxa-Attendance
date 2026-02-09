package com.example.havendaxa_attendance.ui.Screen

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import java.text.SimpleDateFormat
import java.util.*


@Preview(showBackground = true)
@Composable
fun AddEnquiry() {
        val scrollState = rememberScrollState()
    val context= LocalContext.current
      val shareprefrence=PreferenceManager(context)
        // Form state
        var firstName by remember { mutableStateOf("") }
        var lastName by remember { mutableStateOf("") }
        var email by remember { mutableStateOf("") }
        var profession by remember { mutableStateOf("") }
        var mobile by remember { mutableStateOf("") }
        var age by remember { mutableStateOf("") }
        var landline by remember { mutableStateOf("") }
        var address by remember { mutableStateOf("") }
        var city by remember { mutableStateOf("") }
        var state by remember { mutableStateOf("") }
        var pinCode by remember { mutableStateOf("") }
        var sourceOfInquiry by remember { mutableStateOf("") }
        var saleStatus by remember { mutableStateOf("") }
        var assignLeadTo by remember { mutableStateOf(shareprefrence.getString("name")) }
        var budget by remember { mutableStateOf("") }
        var panNumber by remember { mutableStateOf("") }
        var aadharNumber by remember { mutableStateOf("") }
        var remarks by remember { mutableStateOf("") }

        // Validation states
        var firstNameError by remember { mutableStateOf(false) }
        var emailError by remember { mutableStateOf(false) }
        var mobileError by remember { mutableStateOf(false) }
        var ageError by remember { mutableStateOf(false) }
        var pinCodeError by remember { mutableStateOf(false) }
        var aadharError by remember { mutableStateOf(false) }
        var panError by remember { mutableStateOf(false) }
        var cityError by remember { mutableStateOf(false) }
        var stateError by remember { mutableStateOf(false) }
        var sourceError by remember { mutableStateOf(false) }

        // Current date and time
        val currentDate = remember { SimpleDateFormat("dd-MM-yyyy", Locale.getDefault()).format(Date()) }
        val currentTime = remember { SimpleDateFormat("HH:mm:ss", Locale.getDefault()).format(Date()) }
    Log.d("lead>>>>", "AddEnquiry: $assignLeadTo")

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Project Details", style = MaterialTheme.typography.headlineMedium)

            // Personal Information Section
            Text("Personal Information", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = firstName,
                onValueChange = {
                    firstName = it
                    firstNameError = it.isBlank()
                },
                label = { Text("First Name*") },
                modifier = Modifier.fillMaxWidth(),
                isError = firstNameError
            )
            if (firstNameError) {
                Text("First name is required", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = lastName,
                onValueChange = { lastName = it },
                label = { Text("Last Name") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = email,
                onValueChange = {
                    email = it
                    emailError = it.isNotBlank() && !android.util.Patterns.EMAIL_ADDRESS.matcher(it).matches()
                },
                label = { Text("Email Address") },
                modifier = Modifier.fillMaxWidth(),
                isError = emailError
            )
            if (emailError) {
                Text("Please enter a valid email address", color = MaterialTheme.colorScheme.error)
            }

            // Profession Section
            Text("Profession", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = profession,
                onValueChange = { profession = it },
                label = { Text("Profession") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = mobile,
                onValueChange = {
                    mobile = it
                    mobileError = it.isNotBlank() && (it.length != 10 || !it.matches(Regex("\\d+")))
                },
                label = { Text("Mobile*") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                isError = mobileError
            )
            if (mobileError) {
                Text("Please enter a valid 10-digit mobile number", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = age,
                onValueChange = {
                    age = it
                    ageError = it.isNotBlank() && !it.matches(Regex("\\d+"))
                },
                label = { Text("Age (Years)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = ageError
            )
            if (ageError) {
                Text("Please enter a valid age", color = MaterialTheme.colorScheme.error)
            }

            // Address Section
            Text("Address Information", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = landline,
                onValueChange = { landline = it },
                label = { Text("Landline Phone") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone)
            )

            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("House No and Street / Flat / Plot No") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = state,
                    onValueChange = {
                        state = it
                        stateError = it.isBlank()
                    },
                    label = { Text("State*") },
                    modifier = Modifier.weight(1f),
                    isError = stateError
                )

                OutlinedTextField(
                    value = city,
                    onValueChange = {
                        city = it
                        cityError = it.isBlank()
                    },
                    label = { Text("City*") },
                    modifier = Modifier.weight(1f),
                    isError = cityError
                )
            }
            if (stateError || cityError) {
                Text("State and City are required", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = pinCode,
                onValueChange = {
                    pinCode = it
                    pinCodeError = it.isNotBlank() && (it.length != 6 || !it.matches(Regex("\\d+")))
                },
                label = { Text("Pin Code (6 Digits)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = pinCodeError
            )
            if (pinCodeError) {
                Text("Please enter a valid 6-digit pin code", color = MaterialTheme.colorScheme.error)
            }

            // Inquiry Information
            Text("Inquiry Information", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = sourceOfInquiry,
                onValueChange = {
                    sourceOfInquiry = it
                    sourceError = it.isBlank()
                },
                label = { Text("Select Source of Inquiry*") },
                modifier = Modifier.fillMaxWidth(),
                isError = sourceError
            )
            if (sourceError) {
                Text("Source of inquiry is required", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = saleStatus,
                onValueChange = { saleStatus = it },
                label = { Text("Sale Status") },
                modifier = Modifier.fillMaxWidth()
            )
            assignLeadTo?.let {
                OutlinedTextField(
                    value = it,
                    onValueChange = { },
                    label = { Text("Assign Lead To") },
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = currentDate,
                    onValueChange = {},
                    label = { Text("Inquiry Date*") },
                    modifier = Modifier.weight(1f),
                    enabled = false
                )

                OutlinedTextField(
                    value = currentTime,
                    onValueChange = {},
                    label = { Text("Time*") },
                    modifier = Modifier.weight(1f),
                    enabled = false
                )
            }

            // Financial Information
            Text("Financial Information", style = MaterialTheme.typography.titleLarge)

            OutlinedTextField(
                value = budget,
                onValueChange = { budget = it },
                label = { Text("Enter Budget") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number)
            )

            OutlinedTextField(
                value = panNumber,
                onValueChange = {
                    panNumber = it
                    panError = it.isNotBlank() && !it.matches(Regex("[A-Z]{5}[0-9]{4}[A-Z]{1}"))
                },
                label = { Text("PAN Number") },
                modifier = Modifier.fillMaxWidth(),
                isError = panError
            )
            if (panError) {
                Text("Please enter a valid PAN number (e.g., ABCDE1234F)", color = MaterialTheme.colorScheme.error)
            }

            OutlinedTextField(
                value = aadharNumber,
                onValueChange = {
                    aadharNumber = it
                    aadharError = it.isNotBlank() && (it.length != 12 || !it.matches(Regex("\\d+")))
                },
                label = { Text("Aadhar Number (12 digits)") },
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = aadharError
            )
            if (aadharError) {
                Text("Please enter a valid 12-digit Aadhar number", color = MaterialTheme.colorScheme.error)
            }

            // Remarks
            OutlinedTextField(
                value = remarks,
                onValueChange = { remarks = it },
                label = { Text("Remarks") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
            )

            // Submit Button
            Button(
                onClick = {
                    // Validate all required fields
                    firstNameError = firstName.isBlank()
                    mobileError = mobile.isBlank() || mobile.length != 10 || !mobile.matches(Regex("\\d+"))
                    stateError = state.isBlank()
                    cityError = city.isBlank()
                    sourceError = sourceOfInquiry.isBlank()

                    // Only proceed if no errors
                    if (!firstNameError && !mobileError && !stateError && !cityError && !sourceError) {
                        // Submit the form
                        // You would typically call a ViewModel function here
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp)
            ) {
                Text("Submit")
            }
        }
    }