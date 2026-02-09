package com.example.havendaxa_attendance.ui.Screen

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.havendaxa_attendance.Data.Task
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.ViewModel.TaskStatus
import com.example.havendaxa_attendance.ViewModel.TaskViewModel
import com.example.havendaxa_attendance.loader.AnimatedLoadingScreen

@Composable
fun Operation(navController: NavController) {
    val viewModel: TaskViewModel = viewModel()
    val context = LocalContext.current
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
    val isLoading by viewModel.isLoading.observeAsState()
    val sharedPreferences = remember { PreferenceManager(context) }
    val empid = sharedPreferences.getString("empid", "No Emp ID")

    val assigntoid = "HDVS01"
    val assigntoname = "Vikas"

    val colors = listOf(
        Color(0xFFE8EAFE), Color(0xFFE6ECEC),
        Color(0xFFFFE6E6), Color(0xFFFFF3D6)
    )
    LaunchedEffect(Unit) {
        viewModel.loadTasks(empid.toString())
    }
//    Box(modifier = Modifier.fillMaxSize()) {
//        if (isLoading == true) {
//            CircularProgressIndicator(
//                modifier = Modifier.align(Alignment.Center),
//                color = Color.White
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
                            viewModel.loadTasks(assigntoid)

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
            tasks!!.forEachIndexed { index, task ->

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
                initialAssignee = assigntoname,
                initialStatus = TaskStatus.Pending,
                initialDate = null,
                initialTime = null,
                onConfirm = { title, description, newAssignee, newStatus, newDate, newTime ->
                    viewModel.saveTask(
                        title,
                        description,
                        status,
                        assigntoid,
                        assigntoname,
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
                initialAssignee = assigntoname,
                initialStatus = TaskStatus.Reschedule,
                initialDate = taskToEdit!!.startdate,
                initialTime = taskToEdit!!.starttime,
                onConfirm = { newTitle, newDesc, newAssignee, newStatus, newDate, newTime ->
                    viewModel.saveTask(
                        newTitle,
                        newDesc,
                        newStatus.toString(),
                        assigntoid,
                        assigntoname,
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
    if (isLoading == true) {
        AnimatedLoadingScreen(message = "Loading Tasks...")
    }

}


