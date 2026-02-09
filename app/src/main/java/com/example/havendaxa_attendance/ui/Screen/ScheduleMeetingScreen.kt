package com.example.havendaxa_attendance.ui.Screen

import android.Manifest
import android.R.attr.maxLength
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.location.Location
import android.net.Uri
import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Done
import androidx.compose.material.icons.filled.EditCalendar
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import coil.compose.rememberAsyncImagePainter
import com.example.havendaxa_attendance.Data.Meeting
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.LocalTime
import java.time.YearMonth
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.ViewModel.MeetingViewModel
import com.example.havendaxa_attendance.adapters.CalendarCard
import com.example.havendaxa_attendance.adapters.PredefinedTimePicker
import com.google.android.gms.location.LocationServices
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ScheduleMeetingScreen(viewModel: MeetingViewModel = viewModel()) {

    val allMeetings by viewModel.meetings.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.error.collectAsState()

    var currentMonth by remember { mutableStateOf(YearMonth.now()) }
    var selectedDateForCalendar by remember { mutableStateOf(LocalDate.now()) }
    var showMeetingForm by remember { mutableStateOf(false) }

    // Form states
    var clientName by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var meetingDescription by remember { mutableStateOf("") }
    var meetingLink by remember { mutableStateOf("") }
    var meetingAddress by remember { mutableStateOf("") }
    var meetingTime by remember { mutableStateOf("") }
    var isOnlineMeeting by remember { mutableStateOf(true) }

    var meetingBeingEdited by remember { mutableStateOf<Meeting?>(null) }
    var dateForMeetingForm by remember { mutableStateOf(selectedDateForCalendar) }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val today = remember { LocalDate.now() }
    val isPastDateSelected = selectedDateForCalendar.isBefore(today)
    val canAddNewMeetingOnSelectedDate = !isPastDateSelected

    // Show error messages from the ViewModel
    LaunchedEffect(errorMessage) {
        errorMessage?.let {
            snackbarHostState.showSnackbar(it, duration = SnackbarDuration.Long)
        }
    }

    fun resetFormFieldsAndEditingState() {
        clientName = ""
        phoneNumber = ""
        meetingDescription = ""
        meetingLink = ""
        meetingAddress = ""
        meetingTime = ""
        isOnlineMeeting = true
        meetingBeingEdited = null
    }

    // Effect to pre-fill form when editing a meeting
    LaunchedEffect(meetingBeingEdited) {
        meetingBeingEdited?.let { meeting ->
            dateForMeetingForm = meeting.date
            clientName = meeting.clientName
            phoneNumber = meeting.phoneNumber
            meetingDescription = meeting.description
            meetingLink = meeting.link ?: ""
            meetingAddress = meeting.address ?: ""
            meetingTime = meeting.time.format(DateTimeFormatter.ofPattern("HH:mm"))
            isOnlineMeeting = meeting.isOnline
            showMeetingForm = true
        }
    }

    val displayedMeetings = remember(allMeetings, selectedDateForCalendar) {
        allMeetings
            .filter { it.date == selectedDateForCalendar }
            .sortedWith(compareBy({ it.isCompleted }, { it.time }))
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        content = { paddingValues ->
            Box(modifier = Modifier.fillMaxSize()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(rememberScrollState())
                        .background(Color(0xFFF0F2F5))
                        .padding(paddingValues)
                        .padding(horizontal = 16.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    MeetingHeader()
                    Spacer(modifier = Modifier.height(16.dp))

                    CalendarCard(
                        currentMonth = currentMonth,
                        selectedDate = selectedDateForCalendar,
                        onDateSelected = { date -> selectedDateForCalendar = date },
                        onMonthChanged = { newMonth -> currentMonth = newMonth }
                    )
                    Spacer(modifier = Modifier.height(16.dp))

                    // Add Meeting Button
                    AnimatedVisibility(
                        visible = !showMeetingForm && canAddNewMeetingOnSelectedDate,
                    ) {
                        Button(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(40.dp)
                                .clip(RoundedCornerShape(12.dp)),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF01567C)),
                            onClick = {
                                resetFormFieldsAndEditingState()
                                dateForMeetingForm = selectedDateForCalendar
                                showMeetingForm = true
                            },
                        ) {
                            Text("Add Meeting", color = Color.White, fontSize = 14.sp)
                        }
                    }

                    // Meeting Form
                    AnimatedVisibility(
                        visible = showMeetingForm && canAddNewMeetingOnSelectedDate,
                    ) {
                        MeetingDetailsForm(
                            dateOfMeeting = selectedDateForCalendar,
                            clientName = clientName,
                            onClientNameChanged = { clientName = it },
                            phoneNumber = phoneNumber,
                            onPhoneNumberChanged = { phoneNumber = it },
                            meetingDescription = meetingDescription,
                            onMeetingDescriptionChanged = { meetingDescription = it },
                            meetingLink = meetingLink,
                            onMeetingLinkChanged = { meetingLink = it },
                            meetingAddress = meetingAddress,
                            onMeetingAddressChanged = { meetingAddress = it },
                            meetingTime = meetingTime,
                            onMeetingTimeChanged = { meetingTime = it },
                            isOnlineMeeting = isOnlineMeeting,
                            onOnlineMeetingToggle = { isOnlineMeeting = it },
                            isEditing = meetingBeingEdited != null,

                            onCompleteMeeting = {
                                // Basic Validation
                                val parsedTime = try {
                                    LocalTime.parse(
                                        meetingTime,
                                        DateTimeFormatter.ofPattern("HH:mm")
                                    )
                                } catch (e: DateTimeParseException) {
                                    scope.launch { snackbarHostState.showSnackbar("Please enter time in HH:mm format.") }
                                    return@MeetingDetailsForm
                                }

                                // Conflict Check
                                val isConflict = allMeetings.any {
                                    it.id != meetingBeingEdited?.id && it.date == dateForMeetingForm && it.time == parsedTime
                                }
                                if (isConflict) {
                                    scope.launch { snackbarHostState.showSnackbar("A meeting already exists at this time.") }
                                    return@MeetingDetailsForm
                                }

                                val meetingData = mutableMapOf(
                                    "date" to dateForMeetingForm.format(DateTimeFormatter.ISO_LOCAL_DATE),
                                    "time" to meetingTime,
                                    "clientName" to clientName,
                                    "phone" to phoneNumber,
                                    "description" to meetingDescription,
                                    "meetingType" to if (isOnlineMeeting) "online" else "offline",
                                    "meetingLink" to if (isOnlineMeeting) meetingLink else "",
                                    "address" to if (!isOnlineMeeting) meetingAddress else ""
                                )

                                if (meetingBeingEdited != null) {
                                    meetingData["meetingId"] = meetingBeingEdited!!.id
                                    meetingData["status"] =
                                        if (meetingBeingEdited!!.isCompleted) "completed" else "scheduled"
                                }

                                viewModel.addOrUpdateMeeting(
                                    isEditing = meetingBeingEdited != null,
                                    meetingData = meetingData
                                )

                                // Reset UI state
                                showMeetingForm = false
                                resetFormFieldsAndEditingState()
                                val action =
                                    if (meetingBeingEdited != null) "Rescheduled" else "Scheduled"
                                scope.launch { snackbarHostState.showSnackbar("Meeting $action!") }
                            },
                            onCancel = {
                                showMeetingForm = false
                                resetFormFieldsAndEditingState()
                            }
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    // Meeting List
                    ScheduledMeetingsList(
                        selectedDate = selectedDateForCalendar,
                        meetingsToDisplay = displayedMeetings,
                        onRescheduleMeeting = { meetingToReschedule ->
                            meetingBeingEdited = meetingToReschedule
                        },
//
//                        onToggleCompleteMeeting = { meetingToMarkOrDelete ->
//                            // Implement confirmation dialog before deleting (recommended)
//                            scope.launch {
//                                val result = snackbarHostState.showSnackbar(
//                                    message = "Confirm deletion of meeting with ${meetingToMarkOrDelete.clientName}?",
//                                    actionLabel = "Delete",
//                                    withDismissAction = true // Allow dismiss
//                                )
//                                if (result == SnackbarResult.ActionPerformed) {
//                                     viewModel.deleteMeeting(meetingToMarkOrDelete)
//                                    snackbarHostState.showSnackbar("Meeting for ${meetingToMarkOrDelete.clientName} removed.")
//                                } else {
//                                    snackbarHostState.showSnackbar("Deletion cancelled.")
//                                   }
//                            }
//                        }

                        onToggleCompleteMeeting = { meetingToToggle ->
                            viewModel.toggleMeetingCompletion(meetingToToggle) // This is the core logic
                            val action =
                                if (!meetingToToggle.isCompleted) "marked Complete" else "marked Incomplete"
                            scope.launch { snackbarHostState.showSnackbar("Meeting $action.") }
                        }
                    )
                }
                if (isLoading) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
            }
        }
    )
}



@Composable
fun MeetingHeader() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Your Meetings",
            fontSize = 22.sp,
            fontFamily = FontFamily(Font(R.font.raleway_extrabold)),
            color = Color.Black
        )
        Image(
            painter = painterResource(id = R.drawable.logo),
            contentDescription = "Profile",
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(Color.White)
                .padding(6.dp)

        )
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun ScheduledMeetingsList(
    selectedDate: LocalDate,
    meetingsToDisplay: List<Meeting>,
    onRescheduleMeeting: (Meeting) -> Unit,
    onToggleCompleteMeeting: (Meeting) -> Unit
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.Start
    ) {
        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Meetings for ${selectedDate.format(DateTimeFormatter.ofPattern("dd MMMM yyyy"))}",
            fontSize = 14.sp,
            fontFamily = FontFamily(Font(R.font.raleway_semibold)),
            color = Color.Black,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        if (meetingsToDisplay.isEmpty()) {
            Text(
                text = "No meetings scheduled for this date.",
                fontSize = 16.sp,
                color = Color.Gray,
                modifier = Modifier
                    .padding(vertical = 8.dp)
                    .fillMaxWidth(),
                textAlign = TextAlign.Center
            )
        } else {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                meetingsToDisplay.forEach { meeting ->
                    MeetingItem(
                        meeting = meeting,
                        onRescheduleClick = { onRescheduleMeeting(meeting) },
                        onCompleteClick = { onToggleCompleteMeeting(meeting) }
                    )
                }
            }
        }
    }
}


@SuppressLint("MissingPermission")
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MeetingItem(
    meeting: Meeting,
    onRescheduleClick: () -> Unit,
    onCompleteClick: () -> Unit,
) {
    val context = LocalContext.current
    val itemAlpha = if (meeting.isCompleted) 0.6f else 1f
    val textDecoration =
        if (meeting.isCompleted) TextDecoration.LineThrough else TextDecoration.None

    var selectedImageUri by remember { mutableStateOf<Uri?>(null) }
    val locationText = remember { mutableStateOf("Fetching address...") }
    var showDialog by remember { mutableStateOf(false) }

    // Camera image URI
    val cameraImageUri = remember {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val imageFile = File(context.cacheDir, "camera_image_$timestamp.jpg")
        val authority = "${context.packageName}.fileprovider"
        FileProvider.getUriForFile(context, authority, imageFile)
    }

    val cameraLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.TakePicture()) { success ->
            if (success) {
                selectedImageUri = cameraImageUri
                location(context) { result -> locationText.value = result }
            } else {
                Toast.makeText(context, "Image capture failed", Toast.LENGTH_SHORT).show()
            }
        }

    val hasCameraPermission = remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }

    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasCameraPermission.value = granted
        if (granted) cameraLauncher.launch(cameraImageUri)
        else Toast.makeText(context, "Camera permission denied", Toast.LENGTH_SHORT).show()
    }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .alpha(itemAlpha)
            .padding(8.dp),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            // 📸 Camera Icon
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                IconButton(onClick = {
                    showDialog = true
                }) {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Camera",
                        tint = Color.Gray
                    )
                }
            }

            // 📸 Image & Address Section
            selectedImageUri?.let {
                Image(
                    painter = rememberAsyncImagePainter(it),
                    contentDescription = "Captured Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = locationText.value,
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    fontStyle = FontStyle.Italic
                )

                Spacer(modifier = Modifier.height(16.dp))
            }

            // 👤 Meeting Info
            Row(verticalAlignment = Alignment.CenterVertically) {
                Image(
                    painter = painterResource(id = if (meeting.isOnline) R.drawable.baseline_call_24 else R.drawable.baseline_person_off_24),
                    contentDescription = "Meeting Type",
                    modifier = Modifier.size(36.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        text = "${meeting.clientName} (${meeting.time})${if (meeting.isCompleted) " - Completed" else ""}",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (meeting.isCompleted) Color.Gray else Color.Black,
                        textDecoration = textDecoration
                    )
                    Text(
                        text = meeting.description,
                        fontSize = 14.sp,
                        color = if (meeting.isCompleted) Color.Gray else Color.DarkGray,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        textDecoration = textDecoration
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // 🔗 Link or Address
            if (meeting.isOnline) {
                meeting.link?.takeIf { it.isNotBlank() }?.let { link ->
                    Text(
                        text = "Link: $link",
                        fontSize = 12.sp,
                        color = Color.Blue,
                        textDecoration = TextDecoration.Underline,
                        modifier = Modifier.clickable {
                            try {
                                context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(link)))
                            } catch (e: Exception) {
                                Toast.makeText(context, "Invalid link", Toast.LENGTH_SHORT).show()
                            }
                        }
                    )
                }
            } else {
                meeting.address?.let { address ->
                    Text(
                        text = "Address: $address",
                        fontSize = 12.sp,
                        color = Color.DarkGray,
                        textDecoration = textDecoration
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ✅ Actions
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                if (!meeting.isCompleted) {
                    TextButton(onClick = onRescheduleClick) {
                        Icon(Icons.Default.EditCalendar, contentDescription = null)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Reschedule")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(
                        onClick = onCompleteClick,
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4CAF50))
                    ) {
                        Icon(Icons.Default.Done, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Complete", color = Color.White)
                    }
                } else {
                    TextButton(onClick = onCompleteClick) {
                        Text("Undo Complete")
                    }
                }
            }
        }
    }

    // 📦 Camera Dialog
    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Select Image Source") },
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                    if (hasCameraPermission.value) {
                        cameraLauncher.launch(cameraImageUri)
                    } else {
                        cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                    }
                }) {
                    Text("Open Camera")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}


fun location(context: Context, onResult: (String) -> Unit) {
    val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    if (ActivityCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) != PackageManager.PERMISSION_GRANTED
    ) {
        onResult("Permission not granted")
        return
    }

    fusedLocationClient.lastLocation
        .addOnSuccessListener { location: Location? ->
            if (location != null) {
                try {
                    val geocoder = Geocoder(context, Locale.getDefault())
                    val addresses: List<Address>? =
                        geocoder.getFromLocation(location.latitude, location.longitude, 1)

                    if (!addresses.isNullOrEmpty()) {
                        val address = addresses[0]
                        val fullAddress = address.getAddressLine(0) ?: "Address not found"
                        onResult(fullAddress)
                    } else {
                        onResult("Address not found")
                    }
                } catch (e: Exception) {
                    e.printStackTrace()
                    onResult("Geocoder error: ${e.message}")
                }
            } else {
                onResult("Location not available")
            }
        }
        .addOnFailureListener {
            onResult("Failed to get location")
        }
}


@SuppressLint("ContextCastToActivity")
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MeetingDetailsForm(
    dateOfMeeting: LocalDate,
    clientName: String,
    onClientNameChanged: (String) -> Unit,
    phoneNumber: String,
    onPhoneNumberChanged: (String) -> Unit,
    meetingDescription: String,
    onMeetingDescriptionChanged: (String) -> Unit,
    meetingLink: String,
    onMeetingLinkChanged: (String) -> Unit,
    meetingAddress: String,
    onMeetingAddressChanged: (String) -> Unit,
    meetingTime: String,
    onMeetingTimeChanged: (String) -> Unit,
    isOnlineMeeting: Boolean,
    onOnlineMeetingToggle: (Boolean) -> Unit,
    isEditing: Boolean,
    // initialImageUri: Uri? = null, // Passed from ScheduleMeetingScreen
    onCompleteMeeting: () -> Unit,
    onCancel: () -> Unit
) {
    val today = remember { LocalDate.now() }



    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "${dateOfMeeting.format(DateTimeFormatter.ofPattern("dd MMMM"))}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = if (dateOfMeeting.isBefore(today) && !isEditing) Color.Gray else Color.Black
                )
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Offline", fontSize = 12.sp, color = Color.Gray)
                    Spacer(modifier = Modifier.width(4.dp))
                    Switch(
                        checked = isOnlineMeeting,
                        onCheckedChange = onOnlineMeetingToggle,
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color(0xFF01567C),
                            checkedTrackColor = Color(0xFFB0BEC5),
                            uncheckedThumbColor = Color.Gray,
                            uncheckedTrackColor = Color.LightGray
                        )
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(text = "Online", fontSize = 12.sp, color = Color.Gray)
                }
            }

            MeetingInputField(
                value = clientName,
                onValueChange = onClientNameChanged,
                label = "Name of Client",
                keyboardType = KeyboardType.Text
            )
            MeetingInputField(
                value = phoneNumber,
                onValueChange = onPhoneNumberChanged,
                label = "Phone Number",
                keyboardType = KeyboardType.Phone
            )
            MeetingInputField(
                value = meetingDescription,
                onValueChange = onMeetingDescriptionChanged,
                label = "Description",
                keyboardType = KeyboardType.Text,
                singleLine = false,
                minLines = 3
            )

            if (isOnlineMeeting) {
                MeetingInputField(
                    value = meetingLink,
                    onValueChange = onMeetingLinkChanged,
                    label = "Meeting Link",
                    keyboardType = KeyboardType.Uri
                )
            } else {
                MeetingInputField(
                    value = meetingAddress,
                    onValueChange = onMeetingAddressChanged,
                    label = "Address",
                    keyboardType = KeyboardType.Text,
                    singleLine = false,
                    minLines = 2,
//                    trailingIcon = {
//                        GetCurrentAddressIcon(onAddressFound = onMeetingAddressChanged)
//                    }
                )
                // New Image Input Field for Offline Meetings (ONLY CAMERA)
//                MeetingInputField(
//                    value = selectedImageUri?.lastPathSegment ?: "", // Display file name or empty
//                    onValueChange = {}, // Read-only for direct input
//                    label = "Meeting Image (Optional)",
//                    keyboardType = KeyboardType.Text,
//                    singleLine = false,
//                    minLines = 2,
//                    readOnly = true, // Make it read-only
//                    trailingIcon = {
//                        IconButton(onClick = {
//                            showDialog.value = true
//
//
//                        }) {
//                            Icon(
//                                imageVector = Icons.Default.CameraAlt, // Camera icon
//                                contentDescription = "Open Camera"
//                            )
//                        }
//                    },
//
//                    )
            }


            PredefinedTimePicker(
                selectedTime = meetingTime,
                onTimeSelected = onMeetingTimeChanged,
                label = "Select Meeting Time",
                modifier = Modifier.fillMaxWidth()
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(
                    onClick = onCancel,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(1.dp, Color.Gray),
                ) {
                    Text(
                        "Cancel",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color.Gray
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Button(
                    onClick = onCompleteMeeting,
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF01567C))
                ) {
                    Text(
                        if (isEditing) "Update" else "Add",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }
        }
    }
}


@Composable
fun MeetingInputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    keyboardType: KeyboardType,
    singleLine: Boolean = true,
    minLines: Int = 1,
    readOnly: Boolean = false,
    trailingIcon: @Composable (() -> Unit)? = null,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = singleLine,
        minLines = minLines,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        readOnly = readOnly,
        trailingIcon = trailingIcon
    )
}



