package com.example.havendaxa_attendance.ui.Screen

import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.navigation.NavController
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.core.net.toUri
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.havendaxa_attendance.Data.Task
import com.example.havendaxa_attendance.ViewModel.TaskStatus
import com.example.havendaxa_attendance.ViewModel.TaskViewModel
import com.example.havendaxa_attendance.loader.AnimatedLoadingScreen
import kotlinx.coroutines.launch
import java.util.Calendar
import kotlin.toString



val DarkTeal = Color(0xFF007B8A)
val LightOrange = Color(0xFFFFD394)
val LightGreyButton = Color(0xFFBDBDBD)
val TextFieldBorder = Color(0xFFE0E0E0)
val ConfirmButtonBlue = Color(0xFF01567C)



@Composable
fun AttendanceHomeScreen(navController: NavController? = null) {
    val coroutineScope = rememberCoroutineScope()
    val viewModel: TaskViewModel = viewModel()
    val isLoading by viewModel.isLoading.observeAsState(false)

    val context = LocalContext.current
    val sharedPreference = remember { PreferenceManager(context) }
    var showQrDialog by remember { mutableStateOf(false) }
    val empId = remember { mutableStateOf("") }
    val name = remember { mutableStateOf("") }
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            empId.value = sharedPreference.getString("empid", "") ?: ""
            name.value = sharedPreference.getString("name", "") ?: ""
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF2F2F2))
    ) {
        // Background Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            Image(
                painter = painterResource(id = R.drawable.blue), // replace with your image
                contentDescription = null,
                contentScale = ContentScale.Crop, // fit the image nicely
                modifier = Modifier.height(260.dp)
            )
            Row(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = empId.value,
                        color = Color.White,
                        fontSize = 24.sp,   
                        fontFamily = FontFamily(Font(R.font.poppins_bold))

                    )
                    Text(
                        text = "Your Employee Id",
                        color = Color.White.copy(alpha = 0.8f),
                        fontSize = 10.sp,
                        fontFamily = FontFamily(Font(R.font.raleway_medium))

                    )
                }
                Spacer(modifier = Modifier.weight(1f))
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

        // Scrollable content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            // Centered Image (positioned relative to the top of the scrollable column)
            // Adjust the top padding for this image to position it correctly below the header
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 50.dp), // Adjust this value to move the image up/down
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(R.drawable.ayushman),
                    contentDescription = "",
                    modifier = Modifier
                        .size(280.dp)
                )
            }

            // User Card (now directly below the image, using its own top padding)
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 25.dp)
                    .offset(y = (-24).dp) // This offset pulls it up over the image slightly
                    .background(
                        color = Color(0xFF01567C),
                        shape = RoundedCornerShape(50.dp)
                    )
                    .padding(12.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 28.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = name.value,
                        fontSize = 25.sp,
                        color = Color.White,
                        fontFamily = FontFamily(Font(R.font.raleway_rold)),
                        modifier = Modifier.weight(1f)
                    )
                    Image(
                        painter = painterResource(R.drawable.share),
                        contentDescription = "print",
                        modifier = Modifier
                            .size(30.dp)
                            .clip(CircleShape)
                            .background(Color.White)
                            .padding(5.dp)
                            .clickable {
                                showQrDialog = true

                            }
                    )
                }
            }

            if (showQrDialog) {
                QrCodeShareDialog(
                    onDismissRequest = { showQrDialog = false } // Dismiss dialog when requested
                )
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 28.dp)
                    .offset(y = -8.dp)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(20.dp)
                    )
                    .padding(12.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally

            ) {

                Spacer(modifier = Modifier.height(8.dp))

                RealTimeClock()
                CurrentDateText()
                Spacer(modifier = Modifier.height(20.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    CircleButton("Expenses", Color(0xFF01567C), navController)
                    Spacer(modifier = Modifier.width(24.dp))
                    CircleButton("Schedule", Color(0xFF01567C), navController)

                }
                Spacer(modifier = Modifier.height(14.dp))

            }

            Spacer(modifier = Modifier.height(8.dp))

            // Dashboard: Daily Task + Sale
            DashboardScreen()

            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (isLoading) {
        AnimatedLoadingScreen("Loading Home data...")
    }
}

@Composable
fun QrCodeShareDialog(onDismissRequest: () -> Unit) {
    val whatsappPhoneNumber = "7351351555"
    val context = LocalContext.current


    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(usePlatformDefaultWidth = false) // Allows custom width
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth(0.8f) // Set width to 80% of screen width
                .wrapContentHeight(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(44.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // QR Code Image
                Image(
                    painter = painterResource(id = R.drawable.qr), // Replace with your actual QR code image
                    contentDescription = "QR Code",
                    modifier = Modifier
                        .size(150.dp)
                        .clip(RoundedCornerShape(8.dp)), // Slight rounded corners for QR image
                    contentScale = ContentScale.Fit
                )

                // Scan Me Button
                Button(
                    onClick = { /* Handle scan action, e.g., open QR scanner */ },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF01567C)) // Deep blue color
                ) {
                    Text(
                        "SCAN ME",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }

                // Subtext
                Text(
                    text = "Scan for my further\ncontact details",
                    textAlign = TextAlign.Center,
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                // Share QR Text
                Text(
                    text = "SHARE QR",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.Black
                )

                // Social Media Share Icons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Spacer(modifier = Modifier.weight(1f)) // Push icons to center

                    SocialMediaIcon(
                        iconResId = R.drawable.whatsapp,
                        contentDescription = "WhatsApp"
                    ) {
                        val uri = "https://wa.me/$whatsappPhoneNumber".toUri()
                        val intent = Intent(Intent.ACTION_VIEW, uri)
                        context.startActivity(intent)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    SocialMediaIcon(
                        iconResId = R.drawable.social,
                        contentDescription = "Instagram"
                    ) {
                        val uri = Uri.parse("https://www.instagram.com/havendaxa/")
                        val intent = Intent(Intent.ACTION_VIEW, uri)
                        context.startActivity(intent)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    SocialMediaIcon(
                        iconResId = R.drawable.linkedin,
                        contentDescription = "LinkedIn"
                    ) {
                        val uri =
                            Uri.parse("https://www.linkedin.com/company/havendaxa-pvt-ltd/posts/?feedView=all")
                        val intent = Intent(Intent.ACTION_VIEW, uri)
                        context.startActivity(intent) /* Handle LinkedIn share */
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    SocialMediaIcon(
                        iconResId = R.drawable.facebook,
                        contentDescription = "Facebook"
                    ) {
                        val uri = Uri.parse("https://www.facebook.com/Havendaxa")
                        val intent = Intent(Intent.ACTION_VIEW, uri)
                        context.startActivity(intent) /* Handle Facebook share */
                    }

                    Spacer(modifier = Modifier.weight(1f)) // Push icons to center
                }
            }
        }
    }
}

@Composable
fun SocialMediaIcon(iconResId: Int, contentDescription: String, onClick: () -> Unit) {
    Image(
        painter = painterResource(id = iconResId),
        contentDescription = contentDescription,
        modifier = Modifier
            .size(30.dp) // Size as per image
            .clip(CircleShape)
            .background(Color.Transparent) // No explicit background, let the parent handle it
            .clickable(onClick = onClick),
        contentScale = ContentScale.Fit // Adjust content scale
    )
}


@Composable
fun DashboardScreen() {
    Column(
        modifier = Modifier
            .padding(horizontal = 20.dp)
    ) {
        DailyTaskSection()
        Spacer(modifier = Modifier.height(16.dp))
        // SaleSection()
    }
}

@Composable
fun DailyTaskSection() {
    val context = LocalContext.current
    val sharedPreference = remember { PreferenceManager(context) }
    val coroutineScope = rememberCoroutineScope()
    val viewModel: TaskViewModel = viewModel()
    // State is now managed locally within the Composable
    val tasks by viewModel.tasks.observeAsState()
    var title by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("") }
    var startDate by remember { mutableStateOf("2025-06-13") }
    var startTime by remember { mutableStateOf("04:32") }
    // val tasks = remember { getInitialTasks() }
    var showAddTaskDialog by remember { mutableStateOf(false) }
    var showEditTaskDialog by remember { mutableStateOf(false) }
    var taskToEdit by remember { mutableStateOf<Task?>(null) }
    val isLoading by viewModel.isLoading.observeAsState(false)
    val empid = sharedPreference.getString("empid", "No Emp ID")
    val name = sharedPreference.getString("name", "No Name")



    val colors = listOf(
        Color(0xFFE8EAFE), Color(0xFFE6ECEC),
        Color(0xFFFFE6E6), Color(0xFFFFF3D6)
    )
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            viewModel.loadTasks(empid.toString())
        }
    }
//    Box(modifier = Modifier.fillMaxSize()) {
//        if (isLoading) {
//            CircularProgressIndicator(
//                modifier = Modifier.align(Alignment.Center),
//                color = Color.Blue
//            )
//        } else {
//            viewModel
//        }
//    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(
                color = Color.White,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(12.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                "Daily Task",
                fontSize = 19.sp,
                // Replace with your actual font resource
                // fontFamily = FontFamily(Font(R.font.raleway_rold)),
                fontWeight = FontWeight.Bold
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.End
            ) {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Refresh",
                    modifier = Modifier
                        .size(24.dp)
                        .clickable {
                            viewModel.loadTasks(empid.toString())

                        }
                        .padding(end = 8.dp)
                )
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Add",
                    modifier = Modifier.clickable {
                        showAddTaskDialog = true
                    }
                )
            }

        }
        Spacer(modifier = Modifier.height(10.dp))

        if (tasks!!.isEmpty()) {
            Text(
                "No tasks found. Click '+' to add a new task.",
                modifier = Modifier.padding(16.dp),
                color = Color.Gray
            )
        } else {
            tasks?.forEachIndexed { index, task ->

                ExpandableTaskItem(
                    title = task.title,
                    description = task.description,
                    backgroundColor = colors[index % colors.size],
                    date = task.startdate,
                    time = task.starttime,
                    onEditClick = {
                        taskToEdit = task
                        title = task.title
                        description = task.description
                        startDate = task.startdate
                        startTime = task.starttime
                        status = task.status
                        showEditTaskDialog = true
                    }
                )

            }
        }
    }

    // --- Dialogs ---

    if (showAddTaskDialog) {
        Dialog(onDismissRequest = { showAddTaskDialog = false }) {
            TaskDialogContent(
                title = "Add New Task",
                initialTaskTitle = title,
                initialTaskDesc = description,
                initialAssignee = name.toString(),
                initialStatus = TaskStatus.Pending,
                initialDate = null,
                initialTime = null,
                onConfirm = { title, description, newAssignee, newStatus, newDate, newTime ->
                    viewModel.saveTask(
                        title,
                        description,
                        status,
                        empid.toString(),
                        name.toString(),
                        startDate,
                        startTime
                    )
                    showAddTaskDialog = false
                    Toast.makeText(context, "Add Task", Toast.LENGTH_SHORT).show()
                },
                onDismiss = { showAddTaskDialog = false }
            )
        }
    }

    if (showEditTaskDialog && taskToEdit != null) {
        Dialog(onDismissRequest = { showEditTaskDialog = false }) {
            TaskDialogContent(
                title = "Edit Task",
                initialTaskTitle = title,
                initialTaskDesc = description,
                initialAssignee = name.toString(),
                initialStatus = TaskStatus.Reschedule,
                initialDate = taskToEdit!!.startdate,
                initialTime = taskToEdit!!.starttime,
                onConfirm = { newTitle, newDesc, newAssignee, newStatus, newDate, newTime ->
                    viewModel.saveTask(
                        newTitle,
                        newDesc,
                        newStatus.toString(),
                        empid.toString(),
                        name.toString(),
                        newDate ?: startDate,
                        newTime ?: startTime
                    )

                    showEditTaskDialog = false
                    Toast.makeText(context, "Task Updated!", Toast.LENGTH_SHORT).show()
                },
                onDismiss = { showEditTaskDialog = false }
            )
        }
    }
}


@Composable
fun ExpandableTaskItem(
    title: String,
    description: String,
    backgroundColor: Color,
    date: String?,
    time: String?,
    onEditClick: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    Spacer(modifier = Modifier.height(10.dp))

    Card(
        shape = RoundedCornerShape(20.dp), // Adjusted for better aesthetics
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
    ) {
        Column(
            modifier = Modifier
                .clickable { expanded = !expanded }
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = title,
                    fontSize = 16.sp,
                    // fontFamily = FontFamily(Font(R.font.raleway_semibold)),
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.weight(1f)
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    Icon(
                        imageVector = Icons.Default.Edit,
                        contentDescription = "Edit",
                        modifier = Modifier
                            .size(24.dp)
                            .clickable(onClick = onEditClick)
                            .padding(end = 8.dp)
                    )
                    Icon(
                        imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                        contentDescription = if (expanded) "Collapse" else "Expand",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = description,
                    fontSize = 14.sp,
                    color = Color.DarkGray,
                    modifier = Modifier.fillMaxWidth()
                )

                if (!date.isNullOrEmpty() || !time.isNullOrEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    val dateTimeString = listOfNotNull(date, time).joinToString(" at ")
                    Text(dateTimeString, fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskDialogContent(
    title: String,
    initialTaskTitle: String,
    initialTaskDesc: String,
    initialAssignee: String,
    initialStatus: TaskStatus,
    initialDate: String?,
    initialTime: String?,
    onConfirm: (String, String, String, TaskStatus, String?, String?) -> Unit,
    onDismiss: () -> Unit
) {
    var taskTitle by remember { mutableStateOf(initialTaskTitle) }
    var taskDesc by remember { mutableStateOf(initialTaskDesc) }
    var assignSearchName by remember { mutableStateOf(initialAssignee) }
    var selectedTaskStatus by remember { mutableStateOf(initialStatus) }

    // Logic to show/hide fields based on the selected status
    var showAssigneeSearchBox by remember(selectedTaskStatus) {
        mutableStateOf(selectedTaskStatus == TaskStatus.AssignTo)
    }
    var showRescheduleFields by remember(selectedTaskStatus) {
        mutableStateOf(selectedTaskStatus == TaskStatus.Reschedule)
    }

    var selectedDate by remember { mutableStateOf(initialDate) }
    var selectedTime by remember { mutableStateOf(initialTime) }
    var showDatePicker by remember { mutableStateOf(false) }
    var showTimePicker by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontFamily = FontFamily(Font(R.font.raleway_rold)),
                modifier = Modifier.padding(bottom = 16.dp)
            )

            SolidBackgroundInputField(
                value = taskTitle,
                onValueChange = { taskTitle = it },
                hint = "Title of project"
            )

            Spacer(modifier = Modifier.height(20.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 120.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .border(1.dp, TextFieldBorder, RoundedCornerShape(10.dp))
                    .padding(12.dp)
            ) {
                BasicTextField(
                    value = taskDesc,
                    onValueChange = { taskDesc = it },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = TextStyle(fontSize = 16.sp, color = Color.Black),
                    decorationBox = { innerTextField ->
                        if (taskDesc.isEmpty()) {
                            Text(
                                text = "Description",
                                style = TextStyle(color = Color.Gray, fontSize = 16.sp)
                            )
                        }
                        innerTextField()
                    }
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                val buttonShape = RoundedCornerShape(50)

                Button(
                    onClick = {
                        selectedTaskStatus = TaskStatus.Pending
                        showAssigneeSearchBox = false
                        showRescheduleFields = false
                        selectedDate = null
                        selectedTime = null
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp),
                    shape = buttonShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFFFFD394),
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    Text(text = "Pending", color = Color(0xFFFF9800), textAlign = TextAlign.Center)
                }

                Button(
                    onClick = {
                        selectedTaskStatus = TaskStatus.AssignTo
                        showAssigneeSearchBox = true
                        showRescheduleFields = false
                        selectedDate = null
                        selectedTime = null
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp),
                    shape = buttonShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedTaskStatus == TaskStatus.AssignTo) DarkTeal else LightGreyButton,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    Text(text = "Assign to", textAlign = TextAlign.Center)
                }

                Button(
                    onClick = {
                        selectedTaskStatus = TaskStatus.Reschedule
                        showAssigneeSearchBox = false
                        showRescheduleFields = true
                    },
                    modifier = Modifier
                        .weight(1f)
                        .padding(horizontal = 4.dp),
                    shape = buttonShape,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (selectedTaskStatus == TaskStatus.Reschedule) DarkTeal else LightGreyButton,
                        contentColor = Color.White
                    ),
                    contentPadding = PaddingValues(vertical = 12.dp)
                ) {
                    Text(text = "Re-schedule", textAlign = TextAlign.Center)
                }
            }


            Spacer(modifier = Modifier.height(20.dp))

            if (showAssigneeSearchBox) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .border(1.dp, TextFieldBorder, RoundedCornerShape(10.dp))
                        .padding(horizontal = 12.dp, vertical = 5.dp)
                ) {
                    BasicTextField(
                        value = assignSearchName,
                        onValueChange = { assignSearchName = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 5.dp)
                            .height(48.dp),
                        textStyle = TextStyle(fontSize = 16.sp, color = Color.Black),
                        singleLine = true,
                        decorationBox = { innerTextField ->
                            if (assignSearchName.isEmpty()) {
                                Text(
                                    text = "Search name for assign",
                                    style = TextStyle(color = Color.Gray, fontSize = 16.sp)
                                )
                            }
                            innerTextField()
                        }
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))
            }

            if (showRescheduleFields) {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Button(
                        onClick = { showDatePicker = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightGreyButton,
                            contentColor = Color.Black
                        ),
                        contentPadding = PaddingValues(12.dp)
                    ) {
                        Text(
                            text = selectedDate ?: "Select Date",
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center
                        )
                    }

                    Button(
                        onClick = { showTimePicker = true },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        shape = RoundedCornerShape(10.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = LightGreyButton,
                            contentColor = Color.Black
                        ),
                        contentPadding = PaddingValues(12.dp)
                    ) {
                        Text(
                            text = selectedTime ?: "Select Time",
                            fontSize = 16.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                    Spacer(modifier = Modifier.height(20.dp))
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Button(
                    onClick = { onDismiss() },
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ConfirmButtonBlue,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    Text(
                        text = "Cancel",
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Button(
                    onClick = {
                        onConfirm(
                            taskTitle,
                            taskDesc,
                            assignSearchName,
                            selectedTaskStatus,
                            selectedDate,
                            selectedTime
                        )
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ConfirmButtonBlue,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(12.dp),
                    contentPadding = PaddingValues(vertical = 8.dp)
                ) {
                    Text(
                        text = if (title == "Edit Task") "Update" else "Add",
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }

    if (showDatePicker) {
        val datePickerState = rememberDatePickerState()
        val confirmEnabled = remember {
            derivedStateOf { datePickerState.selectedDateMillis != null }
        }
        DatePickerDialog(
            onDismissRequest = { showDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDatePicker = false
                        selectedDate = datePickerState.selectedDateMillis?.let {
                            val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                            formatter.format(Date(it))
                        }
                    },
                    enabled = confirmEnabled.value
                ) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDatePicker = false }
                ) {
                    Text("Cancel")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    if (showTimePicker) {
        val pickerState = rememberTimePickerState()
        AlertDialog(
            onDismissRequest = { showTimePicker = false },
            confirmButton = {
                TextButton(onClick = {
                    val calendar = Calendar.getInstance().apply {
                        set(Calendar.HOUR_OF_DAY, pickerState.hour)
                        set(Calendar.MINUTE, pickerState.minute)
                    }
                    val formatter = SimpleDateFormat("HH:mm", Locale.getDefault())
                    selectedTime = formatter.format(calendar.time)
                    showTimePicker = false
                }) {
                    Text("OK")
                }
            },
            dismissButton = {
                TextButton(onClick = { showTimePicker = false }) {
                    Text("Cancel")
                }
            },
            title = { Text(text = "Select Time") },
            text = { TimePicker(state = pickerState) }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SolidBackgroundInputField(
    value: String,
    onValueChange: (String) -> Unit,
    hint: String,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(Color(0xFF01567C))
            .padding(horizontal = 20.dp, vertical = 16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        BasicTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = Modifier.fillMaxWidth(),
            textStyle = TextStyle(
                color = Color.White,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            ),
            singleLine = true,
            decorationBox = { innerTextField ->
                if (value.isEmpty()) {
                    Text(
                        text = hint,
                        style = TextStyle(
                            color = Color.White.copy(alpha = 0.7f),
                            fontSize = 14.sp,
                            fontFamily = FontFamily(Font(R.font.raleway_semibold)),
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                innerTextField()
            }
        )
    }
}

@Composable
fun CurrentDateText() {
    val currentDate = remember {
        val formatter = SimpleDateFormat(" MMMM dd,yyyy - EEEE", Locale.getDefault())
        formatter.format(Date())
    }

    Text(
        currentDate, fontSize = 14.sp,
        textAlign = TextAlign.Center,
        color = Color.Gray,
        fontFamily = FontFamily(Font(R.font.raleway_medium)),
        modifier = Modifier
            .fillMaxWidth()
            .offset(y = -2.dp)
            .padding(horizontal = 8.dp)
    )
}

@Composable
fun RealTimeClock() {
    var currentTime by remember { mutableStateOf(getCurrentTime()) }

    LaunchedEffect(Unit) {
        while (true) {
            currentTime = getCurrentTime()
            delay(1000L)
        }
    }

    Text(
        text = currentTime, fontSize = 34.sp,
        fontFamily = FontFamily(Font(R.font.poppins_extrabold)),
        textAlign = TextAlign.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
    )
}

fun getCurrentTime(): String {
    val formatter = SimpleDateFormat("hh:mm:ss a", Locale.getDefault())
    return formatter.format(Date()).uppercase()
}

