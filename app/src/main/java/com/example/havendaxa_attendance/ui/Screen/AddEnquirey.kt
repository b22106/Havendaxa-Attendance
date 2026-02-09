package com.example.havendaxa_attendance.ui.Screen

import android.app.TimePickerDialog
import android.content.ContentValues.TAG
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.ViewModel.AddEnquiryViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEnquirey(navController: NavController) {
    val scrollState = rememberScrollState()
    val paddingModifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 16.dp, vertical = 4.dp)
    val contextt= LocalContext.current
     val shareprefrence=PreferenceManager(contextt)
    // State for all fields
    var firstName by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var profession by remember { mutableStateOf("") }
    var mobile by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var landline by remember { mutableStateOf("") }
    var house by remember { mutableStateOf("") }
    var sector by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var pinCode by remember { mutableStateOf("") }
    var budget by remember { mutableStateOf("") }
    var pan by remember { mutableStateOf("") }
    var aadhar by remember { mutableStateOf("") }
    var remarks by remember { mutableStateOf("") }
    var time by remember {mutableStateOf(SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date()))}
    var state by remember { mutableStateOf("") }
    var sourceOfInquiry by remember { mutableStateOf("") }
    var saleStatus by remember { mutableStateOf("Hot") }
    var assignLeadTo by remember { mutableStateOf(shareprefrence.getString("name")) }
    var selectedProject by remember { mutableStateOf("") }
    var selectedDate by remember {
        mutableStateOf(
            SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
        )
    }
    var selectedTime by remember {
        mutableStateOf(
            SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        )
    }

    // Error states
    var firstNameError by remember { mutableStateOf<String?>(null) }
    var lastNameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var mobileError by remember { mutableStateOf<String?>(null) }
    var ageError by remember { mutableStateOf<String?>(null) }
    var pinCodeError by remember { mutableStateOf<String?>(null) }
    var panError by remember { mutableStateOf<String?>(null) }
    var aadharError by remember { mutableStateOf<String?>(null) }
    var stateError by remember { mutableStateOf<String?>(null) }
    var sourceOfInquiryError by remember { mutableStateOf<String?>(null) }
    var selectedProjectError by remember { mutableStateOf<String?>(null) }


    val customTextFieldColors = TextFieldDefaults.outlinedTextFieldColors(
        focusedBorderColor = Color(0xFF126A8B),
        unfocusedBorderColor = Color.Gray,
        focusedLabelColor = Color(0xFF126A8B),
        unfocusedLabelColor = Color.Gray,
        cursorColor = Color(0xFF126A8B),
        errorBorderColor = Color.Red,
        errorLabelColor = Color.Red,
        errorCursorColor = Color.Red
    )
    var addInqueryViewModel:AddEnquiryViewModel= viewModel()
    val context = LocalContext.current
    LaunchedEffect(addInqueryViewModel.inquiryResponse) {
        addInqueryViewModel.inquiryResponse?.let {
            Log.d(TAG, "AddEnquirey>>>>>: $it")
            Toast.makeText(context, "Inquiry submitted successfully!", Toast.LENGTH_LONG).show()
            // Optionally clear form here
        }
    }

    LaunchedEffect(addInqueryViewModel.errorMessage) {
        addInqueryViewModel.errorMessage?.let {
            Log.d(TAG, "AddEnquireyError>>>>: ${it}")
            Toast.makeText(context, "Error: $it", Toast.LENGTH_LONG).show()
        }
    }

    fun validateForm(): Boolean {
        // Reset errors
        firstNameError = null
        lastNameError = null
        emailError = null
        mobileError = null
        ageError = null
        pinCodeError = null
        panError = null
        aadharError = null
        stateError = null
        sourceOfInquiryError = null
        selectedProjectError = null

        var isValid = true

        if (firstName.isBlank()) {
            firstNameError = "First name is required"
            isValid = false
        }

//        if (lastName.isBlank()) {
//            lastNameError = "Last name is required"
//            isValid = false
//        }

//        if (email.isBlank()) {
//            emailError = "Email is required"
//            isValid = false
//        }

//        else if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
//            emailError = "Enter a valid email"
//            isValid = false
//        }

        if (mobile.isBlank()) {
            mobileError = "Mobile is required"
            isValid = false
        } else if (mobile.length != 10 || !mobile.matches(Regex("^[0-9]*$"))) {
            mobileError = "Enter a valid 10-digit mobile number"
            isValid = false
        }

//        if (age.isBlank()) {
//            ageError = "Age is required"
//            isValid = false
//        }
//        else if (!age.matches(Regex("^[0-9]*$")))
//            {
//                ageError = "Enter a valid age"
//                isValid = false
//            }


//            if (pinCode.isBlank()) {
//                pinCodeError = "Pin code is required"
//                isValid = false
//            } else if (pinCode.length != 6 || !pinCode.matches(Regex("^[0-9]*$"))) {
//                pinCodeError = "Enter a valid 6-digit pin code"
//                isValid = false
//            }

//        if (pan.isNotBlank() && pan.length != 10) {
//            panError = "PAN must be 10 characters"
//            isValid = false
//        }

//        if (aadhar.isNotBlank() && (aadhar.length != 12 || !aadhar.matches(Regex("^[0-9]*$")))) {
//            aadharError = "Aadhar must be 12 digits"
//            isValid = false
//        }

//        if (state.isBlank()) {
//            stateError = "State is required"
//            isValid = false
//        }

        if (sourceOfInquiry.isBlank()) {
            sourceOfInquiryError = "Source of inquiry is required"
            isValid = false
        }

        if (selectedProject.isBlank()) {
            selectedProjectError = "Project is required"
            isValid = false
        }

        return isValid
    }

    Card(
        modifier = Modifier
            .padding(start = 16.dp, end = 16.dp, top = 13.dp)
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(6.dp)
        ) {
            Text(
                "Add Project",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text("Project Details", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            Spacer(modifier = Modifier.height(12.dp))

            // First Name and Last Name Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                OutlinedTextField(
                    value = firstName,
                    onValueChange = { firstName = it },
                    label = { Text("First Name *") },
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                    colors = customTextFieldColors,
                    isError = firstNameError != null,
                    supportingText = {
                        firstNameError?.let { error ->
                            Text(text = error, color = Color.Red)
                        }
                    }
                )
                OutlinedTextField(
                    value = lastName,
                    onValueChange = { lastName = it },
                    label = { Text("Last Name") },
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp),
                    colors = customTextFieldColors,
                    isError = lastNameError != null,
                    supportingText = {
                        lastNameError?.let { error ->
                            Text(text = error, color = Color.Red)
                        }
                    }
                )
            }

            // Email
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                modifier = paddingModifier,
                colors = customTextFieldColors,
                isError = emailError != null,
                supportingText = {
                    emailError?.let { error ->
                        Text(text = error, color = Color.Red)
                    }
                }
            )

            // Profession and Mobile Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                OutlinedTextField(
                    value = profession,
                    onValueChange = { profession = it },
                    label = { Text("Profession") },
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                    colors = customTextFieldColors
                )
                OutlinedTextField(
                    value = mobile,
                    onValueChange = { mobile = it },
                    label = { Text("Mobile *") },
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 8.dp),
                    colors = customTextFieldColors,
                    isError = mobileError != null,
                    supportingText = {
                        mobileError?.let { error ->
                            Text(text = error, color = Color.Red)
                        }
                    }
                )
            }

            // Age and Landline Row
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
            ) {
                OutlinedTextField(
                    value = age,
                    onValueChange = { age = it },
                    label = { Text("Age (Years)") },
                    modifier = Modifier
                        .padding(end = 8.dp)
                        .weight(1f),
                    colors = customTextFieldColors,
                    isError = ageError != null,
                    supportingText = {
                        ageError?.let { error ->
                            Text(text = error, color = Color.Red)
                        }
                    }
                )

                OutlinedTextField(
                    value = landline,
                    onValueChange = { landline = it },
                    label = { Text("Landline No") },
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .weight(1f),
                    colors = customTextFieldColors
                )
            }

            // House No and Street
            OutlinedTextField(
                value = house,
                onValueChange = { house = it },
                label = { Text("House No and Street") },
                modifier = paddingModifier,
                colors = customTextFieldColors
            )

            // Sector/Town
            OutlinedTextField(
                value = sector,
                onValueChange = { sector = it },
                label = { Text("Sector / Town") },
                modifier = paddingModifier,
                colors = customTextFieldColors,
            )

            // State Dropdown
            val statelist= listOf("Andhra Pradesh",
                    "Arunachal Pradesh",
                    "Assam",
                    "Bihar",
                    "Chhattisgarh",
                    "Goa",
                    "Gujarat",
                    "Haryana",
                    "Himachal Pradesh",
                    "Jharkhand",
                    "Karnataka",
                    "Kerala",
                    "Madhya Pradesh",
                    "Maharashtra",
                    "Manipur",
                    "Meghalaya",
                    "Mizoram",
                    "Nagaland",
                    "Odisha",
                    "Punjab",
                    "Rajasthan",
                    "Sikkim",
                    "Tamil Nadu",
                    "Telangana",
                    "Tripura",
                    "Uttar Pradesh",
                    "Uttarakhand",
                    "West Bengal",
                     "Andaman and Nicobar Islands",
                             "Chandigarh",
                             "Dadra and Nagar Haveli and Daman and Diu",
                             "Delhi (National Capital Territory of Delhi)",
                             "Jammu and Kashmir",
                             "Ladakh",
                             "Lakshadweep",
                             "Puducherry"
                )
            DropdownField(
                label = "State",
                defaultValue = state,
                onValueChange = { state = it },
                isError = stateError != null,
                errorMessage = stateError,
                list = statelist
            )

            // City
            OutlinedTextField(
                value = city,
                onValueChange = { city = it },
                label = { Text("City *") },
                modifier = paddingModifier,
                colors = customTextFieldColors
            )

            // Pin Code
            OutlinedTextField(
                value = pinCode,
                onValueChange = { pinCode = it },
                label = { Text("Pin Code") },
                modifier = paddingModifier,
                colors = customTextFieldColors,
                isError = pinCodeError != null,
                supportingText = {
                    pinCodeError?.let { error ->
                        Text(text = error, color = Color.Red)
                    }
                }
            )

            val list= listOf("Website",
                "Facebook",
                "Instagram",
                "Google Ads",
                "WhatsApp",
                "Referral",
                "Walk-In",
                "Cold Call",
                "Email Campaign",
                "LinkedIn",
                "Newspaper Ad",
                "TV Advertisement",
                "Radio",
                "Event/Seminar",
                "Broker/Agent")

            // Source of Inquiry Dropdown
            DropdownField(
                label = "Select Source of Inquiry *",
                defaultValue = sourceOfInquiry,
                onValueChange = { sourceOfInquiry = it },
                isError = sourceOfInquiryError != null,
                errorMessage = sourceOfInquiryError,
                list
            )

            // Sale Status Dropdown
            var statuslist= listOf("Hot","Warm","Cold")
            DropdownField(
                label = "Sale Status",
                defaultValue = saleStatus,
                onValueChange = { saleStatus = it },
                list =statuslist
            )

            // Assign Lead To Dropdown
            assignLeadTo?.let {
                OutlinedTextField(
                    value = it,
                    onValueChange = { assignLeadTo = it },
                    label = { Text("Assigned Lead") },
                    modifier = paddingModifier,
                    colors = customTextFieldColors
                )
            }

            // Inquiry Date
//            DatePickerField(label = "Inquiry Date", date =  SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date()))
            DatePickerField(
                label = "Select Date",
                date = selectedDate,
                onDateSelected = { selectedDate = it }
            )
            // Time
            TimePickerField(
                label = "Select Time",
                time = selectedTime,
                onTimeSelected = { selectedTime = it }
            )
            // Select Project Dropdownd
            val projectsite= listOf("Gurgaon","Chandigarh")
            DropdownField(
                label = "Select Project",
                defaultValue = selectedProject,
                onValueChange = { selectedProject = it },
                isError = selectedProjectError != null,
                errorMessage = selectedProjectError,
                list =projectsite
            )

            // Budget
            OutlinedTextField(
                value = budget,
                onValueChange = { budget = it },
                label = { Text("Budget") },
                modifier = paddingModifier,
                colors = customTextFieldColors
            )

            // Remarks
            OutlinedTextField(
                value = remarks,
                onValueChange = { remarks = it },
                label = { Text("Remarks") },
                modifier = paddingModifier,
                colors = customTextFieldColors
            )
            Spacer(modifier = Modifier.height(16.dp))
            val contex= LocalContext.current
            val shareprefrence=PreferenceManager(contex)

            Button(
                onClick = {
                    if (validateForm()) {
                        addInqueryViewModel.sendInquiry(
                            shareprefrence.getString("empid"),
                            firstName+" "+lastName,
                            email,
                            saleStatus,
                            selectedDate,
                            selectedTime,
                            sourceOfInquiry,
                            selectedProject,
                            house,
                            city,
                            state,
                            pinCode,
                            profession,
                            mobile,
                            budget,
                            "",
                            "",
                            "","",
                            "",
                            "","",
                            "",remarks
                        )
                        // Form is valid, proceed with submission
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF126A8B),
                    contentColor = Color.White
                )
            ) {
                Text("Submit")
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DropdownField(
    label: String,
    defaultValue: String = "--Select--",
    onValueChange: (String) -> Unit = {},
    isError: Boolean = false,
    errorMessage: String? = null,
    list: List<String>,
) {
    var expanded by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf(defaultValue) }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .background(Color.Transparent)
    ) {
        Column {
            OutlinedTextField(
                value = selectedOption,
                onValueChange = {},
                label = { Text(label) },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                trailingIcon = {
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = "Dropdown",
                        Modifier.clickable { expanded = true }
                    )
                },
                isError = isError,
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    focusedBorderColor = if (isError) Color.Red else Color(0xFF126A8B),
                    unfocusedBorderColor = if (isError) Color.Red else Color.Gray,
                    focusedLabelColor = if (isError) Color.Red else Color(0xFF126A8B),
                    unfocusedLabelColor = if (isError) Color.Red else Color.Gray,
                    errorBorderColor = Color.Red,
                    errorLabelColor = Color.Red
                )
            )

            if (isError && errorMessage != null) {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            // Sample options - replace with your actual options
            list.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        selectedOption = option
                        onValueChange(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DatePickerField(
    label: String,
    date: String,
    onDateSelected: (String) -> Unit
) {
    val context = LocalContext.current
    val calendar = remember { Calendar.getInstance() }

    val datePickerDialog = remember {
        android.app.DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                calendar.set(year, month, dayOfMonth)
                val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                onDateSelected(sdf.format(calendar.time))
            },
            calendar.get(Calendar.YEAR),
            calendar.get(Calendar.MONTH),
            calendar.get(Calendar.DAY_OF_MONTH)
        )
    }

    OutlinedTextField(
        value = date,
        onValueChange = {},
        enabled = false,
        label = { Text(label) },
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable {
                datePickerDialog.show()
            },
        readOnly = true,
        colors = TextFieldDefaults.outlinedTextFieldColors(
            focusedBorderColor = Color(0xFF126A8B),
            unfocusedBorderColor = Color.Gray,
            focusedLabelColor = Color(0xFF126A8B),
            unfocusedLabelColor = Color.Gray,
            disabledTextColor = Color.Black
        )
    )

}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TimePickerField(
    label: String,
    time: String,
    onTimeSelected: (String) -> Unit
) {
    val context = LocalContext.current
    val calendar = remember { Calendar.getInstance() }

    val timePickerDialog = remember {
        TimePickerDialog(
            context,
            { _, hourOfDay, minute ->
                calendar.set(Calendar.HOUR_OF_DAY, hourOfDay)
                calendar.set(Calendar.MINUTE, minute)
                val sdf = SimpleDateFormat("HH:mm", Locale.getDefault())
                onTimeSelected(sdf.format(calendar.time))
            },
            calendar.get(Calendar.HOUR_OF_DAY),
            calendar.get(Calendar.MINUTE),
            true
        )
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp)
            .clickable { timePickerDialog.show() }
    ) {
        OutlinedTextField(
            value = time,
            onValueChange = {},
            label = { Text(label) },
            enabled = false,
            readOnly = true,
            modifier = Modifier.fillMaxWidth(),
            colors = TextFieldDefaults.outlinedTextFieldColors(
                disabledTextColor = Color.Black,
                disabledBorderColor = Color.Black,
                disabledLabelColor = Color.Black
            )
        )
    }
}

