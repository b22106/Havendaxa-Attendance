package com.example.havendaxa_attendance.ui.Screen

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collection.mutableVectorOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.havendaxa_attendance.Model.InquiryEditRequest
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.Repository.InquiryRepository
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.ViewModel.EditInquiryViewModel
import com.example.havendaxa_attendance.objectt.RetrofitClient
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

@Preview(showBackground = true)
@Composable
fun UpdateInquiryForm() {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    val sharedPreference = PreferenceManager(context)

    // ViewModel setup
    val repository = InquiryRepository(RetrofitClient.apiService)
    val editInquiryViewModel: EditInquiryViewModel = viewModel(
        factory = EditInquiryViewModelFactory(repository)
    )

    // Get stored values from shared preferences
    val initialValues = remember {
        mapOf(
            "name" to sharedPreference.getString("e_name", ""),
            "email" to sharedPreference.getString("e_email", ""),
            "phone" to sharedPreference.getString("e_phone", ""),
            "city" to sharedPreference.getString("e_city", ""),
            "id" to sharedPreference.getString("e_id", ""),
            "call_status" to sharedPreference.getString("e_call_status", ""),
            "followup_time" to sharedPreference.getString("e_followup_time", ""),
            "followup_date" to sharedPreference.getString("e_followup_date", "")
        )
    }
    // Form state

    val formState = remember { FormState(initialValues) }

    // Handle API response
    HandleApiResponse(editInquiryViewModel)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp),
    ) {
        HeaderText("Update Inquiry")

        Card(
            modifier = Modifier.fillMaxSize(),
            elevation = CardDefaults.cardElevation(10.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            FormContent(
                scrollState = scrollState,
                formState = formState,
                onUpdateInquiry = { inquiryData ->
                    editInquiryViewModel.editInquiry(inquiryData)
                },
                isLoading = editInquiryViewModel.isLoading.value
            )
        }
    }
}

@Composable
private fun HeaderText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.headlineMedium,
        modifier = Modifier
            .padding(bottom = 8.dp)
            .fillMaxWidth(),
        textAlign = TextAlign.Center,
        fontFamily = FontFamily(Font(R.font.raleway_rold))
    )
}

@Composable
private fun HandleApiResponse(viewModel: EditInquiryViewModel) {
    val context = LocalContext.current

    viewModel.response.value?.let {
        LaunchedEffect(it) {
            Log.d("update Responsee>>", "HandleApiResponse: ${it.status}")
            Toast.makeText(context, "Inquiry Updated Successfully!", Toast.LENGTH_SHORT).show()
        }
    }

    viewModel.errorMessage.value?.let { error ->
        LaunchedEffect(error) {
            Toast.makeText(context, "Error: $error", Toast.LENGTH_SHORT).show()
        }
    }
}

@Composable
private fun FormContent(
    scrollState: androidx.compose.foundation.ScrollState,
    formState: FormState,
    onUpdateInquiry: (InquiryEditRequest) -> Unit,
    isLoading: Boolean
) {
    val context = LocalContext.current
    val calendar = remember { Calendar.getInstance() }
    val sharedPreference = PreferenceManager(context)
    val empId = sharedPreference.getString("empid") ?: ""

    Column(
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .padding(10.dp)
    ) {
        // Personal Information Section
        InquiryOutlinedField(
            label = "Full Name",
            value = formState.name,
            isError = formState.nameError,
            onValueChange = { formState.name = it },
            errorMessage = "Name is required"
        )

        InquiryOutlinedField(
            label = "Mobile",
            enabled = formState.initialValues["phone"]?.isEmpty() ?: true,
            value = formState.mobile,
            isError = formState.mobileError,
            onValueChange = { formState.mobile = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
            errorMessage = when {
                formState.mobile.isEmpty() -> "Mobile number is required"
                !android.util.Patterns.PHONE.matcher(formState.mobile)
                    .matches() -> "Enter a valid mobile number"

                else -> ""
            }
        )

        InquiryOutlinedField(
            label = "Email",
            enabled = formState.initialValues["email"]?.isEmpty() ?: true,
            value = formState.email,
            isError = formState.emailError,
            onValueChange = { formState.email = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            errorMessage = if (formState.email.isNotEmpty() && !android.util.Patterns.EMAIL_ADDRESS.matcher(
                    formState.email
                ).matches()
            )
                "Enter a valid email" else ""
        )

        // Call Information Section
        val callStatusOptions = listOf(
            "", "Interested", "Not Interested", "Follow-Up", "Number Busy",
            "Meeting", "Switch Off", "Visit", "Invalid", "Broker", "Booked"
        )
        InquiryDropdown(
            label = "Call Status*",
            options = callStatusOptions,
            selectedOption = formState.callStatus,
            isError = formState.callStatusError,
            onOptionSelected = { formState.callStatus = it },
            errorMessage = "Call status is required"
        )

        val assignToOptions = listOf("", "Anant Gaur", "Other")
        InquiryDropdown(
            label = "Assign To*",
            options = assignToOptions,
            selectedOption = formState.assignTo,
            isError = formState.assignToError,
            onOptionSelected = { formState.assignTo = it },
            errorMessage = "Assign to is required"
        )

        // Show meeting fields only if call status is "Meeting"
        if (formState.callStatus.equals("Meeting", ignoreCase = true)) {
            MeetingDetailsSection(formState, calendar)
        } else if (formState.callStatus.equals("Follow-Up", ignoreCase = true)) {
            FollowupFunnnn(formState, calendar)
        }

        InquiryOutlinedField(
            label = "Budget",
            value = formState.budget,
            isError = formState.budgetError,
            onValueChange = { formState.budget = it },
            errorMessage = "Budget is required"
        )
        val leadSourceOptions = listOf("", "Google", "MeetFacebook", "Referral")
        InquiryDropdown(
            label = "Lead Source*",
            options = leadSourceOptions,
            selectedOption = formState.leadSource,
            isError = formState.leadSourceError,
            onOptionSelected = { formState.leadSource = it },
            errorMessage = "Lead source is required"
        )

        val selectProjectOptions = listOf("", "Project A", "Project B")
        InquiryDropdown(
            label = "Select Project*",
            options = selectProjectOptions,
            selectedOption = formState.selectProject,
            isError = formState.selectProjectError,
            onOptionSelected = { formState.selectProject = it },
            errorMessage = "Project selection is required"
        )

        // Address Section
        InquiryOutlinedField(
            label = "Client Address",
            value = formState.clientAddress,
            isError = formState.clientAddressError,
            onValueChange = { formState.clientAddress = it },
            maxLines = 3,
            errorMessage = "Address is required"
        )

        InquiryOutlinedField(
            label = "Client City",
            enabled = formState.initialValues["city"]?.isEmpty() ?: true,
            value = formState.clientCity,
            isError = formState.clientCityError,
            onValueChange = { formState.clientCity = it },
            errorMessage = "City is required"
        )

        InquiryOutlinedField(
            label = "Client State",
            value = formState.clientState,
            isError = formState.clientStateError,
            onValueChange = { formState.clientState = it },
            errorMessage = "State is required"
        )

        InquiryOutlinedField(
            label = "Pincode",
            value = formState.pincode,
            isError = formState.pincodeError,
            onValueChange = { formState.pincode = it },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            errorMessage = when {
                formState.pincode.isEmpty() -> "Pincode is required"
                !formState.pincode.matches(Regex("\\d{6}")) -> "Must be 6 digits"
                else -> ""
            }
        )

        // Additional Information Section
        InquiryOutlinedField(
            label = "Profession",
            value = formState.profession,
            isError = formState.professionError,
            onValueChange = { formState.profession = it },
            errorMessage = "Profession is required"
        )

        InquiryOutlinedField(
            label = "Interest City",
            value = formState.interestedCity,
            isError = formState.interestedCityError,
            onValueChange = { formState.interestedCity = it },
            errorMessage = "Interest city is required"
        )

        InquiryOutlinedField(
            label = "Lead Remarks / Comments",
            value = formState.remarks,
            isError = formState.remarksError,
            onValueChange = { formState.remarks = it },
            maxLines = 4,
            errorMessage = "Remarks are required"
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Submit Button Section
        SubmitButtonSection(
            isLoading = isLoading,
            onValidate = formState::validateForm,
            onSubmit = {
                val inquiryData = InquiryEditRequest(
                    formState.initialValues["id"] ?: "",
                    empId,
                    formState.name,
                    formState.email,
                    formState.callStatus,
                    formState.initialValues["followup_date"] ?: "",
                    formState.initialValues["followup_time"] ?: "",
                    formState.leadSource,
                    formState.selectProject,
                    formState.clientAddress,
                    formState.clientCity,
                    formState.clientState,
                    formState.pincode,
                    formState.profession,
                    formState.mobile,
                    formState.budget,
                    formState.meetingAgenda,
                    if (formState.meetingDate.isNotEmpty()) formState.meetingDate else formState.followUpDate.toString(),
                    formState.meetingTiming ?: formState.followUpTime,
                    formState.meetingStatus,
                    "", "", "", "", ""
                )
                onUpdateInquiry(inquiryData)
            }
        )
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun FollowupFunnnn(formState: FormState, calendar: Calendar) {
    val contex = LocalContext.current

    val sdf = SimpleDateFormat("MM-dd-yyyy", Locale.getDefault())
    val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
    val formattedDateTime = sdf.format(calendar.time)
    formState.meetingDate = formattedDateTime
    formState.meetingTiming = currentTime

    OutlinedTextField(
        value = formState.meetingDate,
        onValueChange = {
        },
        readOnly = true,
        enabled = false,
        label = { Text("Follow Up Date") },
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                val datePickerDialog = DatePickerDialog(
                    contex,
                    { _, year, month, dayOfMonth ->
                        val selectedDate = Calendar.getInstance()
                        selectedDate.set(year, month, dayOfMonth)
                        formState.meetingDate = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
                            .format(selectedDate.time)
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                )
                datePickerDialog.datePicker.minDate = calendar.timeInMillis
                datePickerDialog.show()
            },
        colors = TextFieldDefaults.outlinedTextFieldColors(
            disabledTextColor = LocalContentColor.current, // <-- Important
            disabledLabelColor = LocalContentColor.current, // Label color also same
            disabledBorderColor = Color.Gray, // Optional: customize border
            disabledPlaceholderColor = LocalContentColor.current
        )
    )
    OutlinedTextField(
        value = formState.meetingTiming,
        onValueChange = {

        },
        readOnly = true,
        enabled = false,
        label = { Text("Meeting Timing") },
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                val calendar = Calendar.getInstance()
                val timePickerDialog = TimePickerDialog(
                    contex,
                    { _, hourOfDay, minute ->
                        formState.meetingTiming = String.format("%02d:%02d", hourOfDay, minute)
                    },
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE),
                    true
                )
                timePickerDialog.show()
            },
        colors = TextFieldDefaults.outlinedTextFieldColors(
            disabledTextColor = LocalContentColor.current, // <-- Important
            disabledLabelColor = LocalContentColor.current, // Label color also same
            disabledBorderColor = Color.Gray, // Optional: customize border
            disabledPlaceholderColor = LocalContentColor.current
        )
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun MeetingDetailsSection(formState: FormState, calendar: Calendar) {
    val context = LocalContext.current
    val sdf = SimpleDateFormat("MM-dd-yyyy", Locale.getDefault())
    val currentTime = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
    val formattedDateTime = sdf.format(calendar.time)
    formState.meetingDate = formattedDateTime
    formState.meetingTiming = currentTime

    InquiryOutlinedField(
        label = "Meeting Agenda",
        value = formState.meetingAgenda,
        isError = formState.meetingAgendaError,
        onValueChange = { formState.meetingAgenda = it },
        errorMessage = "Agenda is required"
    )

    OutlinedTextField(
        value = formState.meetingDate,
        onValueChange = {},
        readOnly = true,
        enabled = false,
        label = { Text("Meeting Date") },
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                val datePickerDialog = DatePickerDialog(
                    context,
                    { _, year, month, dayOfMonth ->
                        val selectedDate = Calendar.getInstance()
                        selectedDate.set(year, month, dayOfMonth)
                        formState.meetingDate = SimpleDateFormat("dd-MM-yyyy", Locale.getDefault())
                            .format(selectedDate.time)
                    },
                    calendar.get(Calendar.YEAR),
                    calendar.get(Calendar.MONTH),
                    calendar.get(Calendar.DAY_OF_MONTH)
                )
                datePickerDialog.datePicker.minDate = calendar.timeInMillis
                datePickerDialog.show()
            },
        colors = TextFieldDefaults.outlinedTextFieldColors(
            disabledTextColor = LocalContentColor.current, // <-- Important
            disabledLabelColor = LocalContentColor.current, // Label color also same
            disabledBorderColor = Color.Gray, // Optional: customize border
            disabledPlaceholderColor = LocalContentColor.current
        )
    )

    val interactionSource = remember { MutableInteractionSource() }
    OutlinedTextField(
        value = formState.meetingTiming,
        onValueChange = {},
        readOnly = true,
        enabled = false,
        label = { Text("Meeting Timing") },
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                val calendar = Calendar.getInstance()
                val timePickerDialog = TimePickerDialog(
                    context,
                    { _, hourOfDay, minute ->
                        formState.meetingTiming = String.format("%02d:%02d", hourOfDay, minute)
                    },
                    calendar.get(Calendar.HOUR_OF_DAY),
                    calendar.get(Calendar.MINUTE),
                    true
                )
                timePickerDialog.show()
            },
        colors = TextFieldDefaults.outlinedTextFieldColors(
            disabledTextColor = LocalContentColor.current, // <-- Important
            disabledLabelColor = LocalContentColor.current, // Label color also same
            disabledBorderColor = Color.Gray, // Optional: customize border
            disabledPlaceholderColor = LocalContentColor.current
        )
    )

    InquiryOutlinedField(
        label = "Meeting Status",
        value = formState.meetingStatus,
        isError = formState.meetingStatusError,
        onValueChange = { formState.meetingStatus = it },
        errorMessage = "Meeting Status required"
    )
    val MeetingStauslistof= listOf("Physical","Online")
    InquiryDropdown(
        label = "Call Status*",
        options =MeetingStauslistof,
        selectedOption = formState.callStatus,
        isError = formState.callStatusError,
        onOptionSelected = { formState.callStatus = it },
        errorMessage = "Call status is required"
    )
}

@Composable
private fun SubmitButtonSection(
    isLoading: Boolean,
    onValidate: () -> Boolean,
    onSubmit: () -> Unit
) {
    val context = LocalContext.current

    if (isLoading) {
        CircularProgressIndicator()
    }

    Button(
        onClick = {
            if (onValidate()) {
                onSubmit()
            } else {
                Toast.makeText(context, "Please fix the errors", Toast.LENGTH_SHORT).show()
            }
        },
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(Color(0xFF126A8B))
    ) {
        Text("Submit")
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InquiryDropdown(
    label: String,
    options: List<String>,
    selectedOption: String,
    isError: Boolean,
    onOptionSelected: (String) -> Unit,
    errorMessage: String = ""
) {
    var expanded by remember { mutableStateOf(false) }
    val customFont = FontFamily(Font(R.font.raleway_rold))

    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded }
    ) {
        OutlinedTextField(
            value = selectedOption,
            onValueChange = {},
            readOnly = true,
            label = { Text(label) },
            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(),
            shape = RoundedCornerShape(12.dp),
            isError = isError,
            colors = TextFieldDefaults.outlinedTextFieldColors(
                focusedTextColor = Color.Blue,
                unfocusedTextColor = Color.Blue,
                errorBorderColor = Color.Red,
                errorCursorColor = Color.Red
            ),
            textStyle = TextStyle(fontFamily = customFont),
            supportingText = {
                if (isError) {
                    Text(
                        text = errorMessage,
                        color = Color.Red,
                        style = TextStyle(fontFamily = customFont)
                    )
                }
            }
        )

        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = if (option.isEmpty()) "Select an option" else option,
                            style = TextStyle(fontFamily = customFont),
                            color = if (option.isEmpty()) Color.Gray else Color.Black
                        )
                    },
                    onClick = {
                        onOptionSelected(option)
                        expanded = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InquiryOutlinedField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isError: Boolean = false,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    maxLines: Int = 1,
    errorMessage: String = ""
) {
    val customFont = FontFamily(Font(R.font.raleway_rold))
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = modifier.fillMaxWidth(),
        enabled = enabled,
        singleLine = maxLines == 1,
        maxLines = maxLines,
        shape = RoundedCornerShape(12.dp),
        isError = isError,
        colors = TextFieldDefaults.outlinedTextFieldColors(
            focusedTextColor = Color.Blue,
            unfocusedTextColor = Color.Blue,
            errorBorderColor = Color.Red,
            errorCursorColor = Color.Red
        ),
        textStyle = TextStyle(fontFamily = customFont),
        keyboardOptions = keyboardOptions,
        supportingText = {
            if (isError && errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    style = TextStyle(fontFamily = customFont)
                )
            }
        }
    )
}

class FormState(initialValues: Map<String, String?>) {
    var name by mutableStateOf(initialValues["name"] ?: "")
    var mobile by mutableStateOf(initialValues["phone"] ?: "")
    var email by mutableStateOf(initialValues["email"] ?: "")
    var clientAddress by mutableStateOf("")
    var clientCity by mutableStateOf(initialValues["city"] ?: "")
    var clientState by mutableStateOf("")
    var pincode by mutableStateOf("")
    var profession by mutableStateOf("")
    var interestedCity by mutableStateOf("")
    var remarks by mutableStateOf("")
    var callStatus by mutableStateOf(initialValues["call_status"] ?: "")
    var assignTo by mutableStateOf("")
    var leadSource by mutableStateOf("")
    var selectProject by mutableStateOf("")
    var budget by mutableStateOf("")
    var meetingAgenda by mutableStateOf("")
    var meetingDate by mutableStateOf("")
    var meetingTiming by mutableStateOf("")
    var meetingStatus by mutableStateOf("")

    // Error states
    var nameError by mutableStateOf(false)
    var mobileError by mutableStateOf(false)
    var emailError by mutableStateOf(false)
    var clientAddressError by mutableStateOf(false)
    var clientCityError by mutableStateOf(false)
    var clientStateError by mutableStateOf(false)
    var pincodeError by mutableStateOf(false)
    var professionError by mutableStateOf(false)
    var interestedCityError by mutableStateOf(false)
    var remarksError by mutableStateOf(false)
    var callStatusError by mutableStateOf(false)
    var assignToError by mutableStateOf(false)
    var leadSourceError by mutableStateOf(false)
    var selectProjectError by mutableStateOf(false)
    var budgetError by mutableStateOf(false)
    var meetingAgendaError by mutableStateOf(false)
    var meetingStatusError by mutableStateOf(false)
    var datePickerDialog by mutableStateOf(false)
    var timePickerDialog by mutableStateOf(false)
    var followUpDateError by mutableStateOf(false)
    var followUpTimeError by mutableStateOf(false)

    var followUpDate by mutableStateOf("")
    var followUpTime by mutableStateOf("")
    val initialValues = initialValues

    fun validateForm(): Boolean {
        validateName()
        validateMobile()
        validateEmail()
        validateClientAddress()
        validateClientCity()
        validateClientState()
        validatePincode()
        validateProfession()
        validateInterestedCity()
        validateCallStatus()
        validateAssignTo()
        validateLeadSource()
        validateSelectProject()
        validateBudget()
        validateFollowUpDate()
        validateFollowUpTime()


        if (callStatus.equals("Meeting", ignoreCase = true)) {
            validateMeetingAgenda()
            validateMeetingStatus()
        }
        if (callStatus.equals("Follow Up")) {
            validateFollowUpTime()
            validateFollowUpDate()
        }

        return !nameError && !mobileError && !emailError && !clientAddressError &&
                !clientCityError && !clientStateError && !pincodeError &&
                !professionError && !interestedCityError && !callStatusError &&
                !assignToError && !leadSourceError && !selectProjectError &&
                !budgetError && (!callStatus.equals("Meeting", ignoreCase = true) ||
                (!meetingAgendaError && !meetingStatusError) && !callStatus.equals(
            "Follow-Up",
            ignoreCase = true
        ) || !followUpDateError && !followUpTimeError)
    }

    private fun validateName() {
        nameError = name.isEmpty()
    }

    private fun validateMobile() {
        mobileError = mobile.isEmpty() || !android.util.Patterns.PHONE.matcher(mobile).matches()
    }

    private fun validateEmail() {
        emailError =
            email.isNotEmpty() && !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun validateClientAddress() {
        clientAddressError = clientAddress.isEmpty()
    }

    private fun validateClientCity() {
        clientCityError = clientCity.isEmpty()
    }

    private fun validateClientState() {
        clientStateError = clientState.isEmpty()
    }

    private fun validatePincode() {
        pincodeError = pincode.isEmpty() || !pincode.matches(Regex("\\d{6}"))
    }

    private fun validateProfession() {
        professionError = profession.isEmpty()
    }

    private fun validateInterestedCity() {
        interestedCityError = interestedCity.isEmpty()
    }

    private fun validateCallStatus() {
        callStatusError = callStatus.isEmpty()
    }

    private fun validateAssignTo() {
        assignToError = assignTo.isEmpty()
    }

    private fun validateLeadSource() {
        leadSourceError = leadSource.isEmpty()
    }

    private fun validateSelectProject() {
        selectProjectError = selectProject.isEmpty()
    }

    private fun validateBudget() {
        budgetError = budget.isEmpty()
    }

    private fun validateMeetingAgenda() {
        meetingAgendaError = meetingAgenda.isEmpty()
    }

    private fun validateMeetingStatus() {
        meetingStatusError = meetingStatus.isEmpty()
    }

    private fun validateFollowUpTime() {
        followUpTimeError = followUpTime.isEmpty()
    }

    private fun validateFollowUpDate() {
        followUpDateError = followUpDate.isEmpty() || followUpDate.matches(Regex(".*[a-z].*"))
    }
}

class EditInquiryViewModelFactory(
    private val repository: InquiryRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(EditInquiryViewModel::class.java)) {
            return EditInquiryViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}