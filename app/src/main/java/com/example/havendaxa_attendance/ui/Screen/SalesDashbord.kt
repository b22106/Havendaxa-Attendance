package com.example.havendaxa_attendance.ui.Screen

import android.app.DatePickerDialog
import android.net.Uri
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyItemScope
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Event
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material.icons.filled.Inbox
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PhoneCallback
import androidx.compose.material.icons.filled.PhoneDisabled
import androidx.compose.material.icons.filled.PhoneForwarded
import androidx.compose.material.icons.filled.PowerSettingsNew
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.ThumbDown
import androidx.compose.material.icons.filled.ThumbUp
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.VolumeOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.havendaxa_attendance.Model.DashboardStaticsResponse
import com.example.havendaxa_attendance.Model.LoginRecordModel
import com.example.havendaxa_attendance.Repository.DurationRepository
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.ViewModel.DashBoardStaticsViewModel
import com.example.havendaxa_attendance.ViewModel.DurationViewModel
import com.example.havendaxa_attendance.ViewModel.LoginRecordViewModel
import com.example.havendaxa_attendance.ViewModelFactory.DurationViewModelFactory
import com.example.havendaxa_attendance.objectt.RetrofitClient
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

// Cached date formatters to avoid recreation
private val inputDateFormat by lazy { SimpleDateFormat("yy-MM-dd HH:mm:ss", Locale.getDefault()) }
private val dayOfWeekFormat by lazy { SimpleDateFormat("EEEE", Locale.getDefault()) }

// Cached dashboard icons mapping
private val dashboardIcons = mapOf(
    "Not Called" to Icons.Default.PhoneCallback,
    "Interested" to Icons.Default.ThumbUp,
    "Not Picked" to Icons.Default.CallEnd,
    "Follow Up" to Icons.Default.Call,
    "Number Busy" to Icons.Default.PhoneForwarded,
    "Meeting" to Icons.Default.Event,
    "Switch Off" to Icons.Default.PowerSettingsNew,
    "Visit" to Icons.Default.LocationOn,
    "Invalid" to Icons.Default.Cancel,
    "Broker" to Icons.Default.VolumeOff,
    "Not Interested" to Icons.Default.ThumbDown,
    "Booked" to Icons.Default.Star,

    )

@Composable
fun SalesDashboardPreview(
    navController: NavController
) {
    val context = LocalContext.current
    val sharepref = PreferenceManager(context)
    val loginRecordViewModel: LoginRecordViewModel = viewModel()
    val dashboardViewModel: DashBoardStaticsViewModel = viewModel()
    val userName = sharepref.getString("name").toString()
    val listState = rememberLazyListState()
    val isCardVisible by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            layoutInfo.visibleItemsInfo.any { it.index == 3 }
        }
    }

    val staticList = remember { mutableStateListOf<Static>() }
    // Fetch data only once when the screen is first displayed

    LaunchedEffect(Unit) {
        loginRecordViewModel.getLoginRecords(sharepref.getString("empid").toString())
        dashboardViewModel.getDashboardStatics(sharepref.getString("empid").toString())
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F6F6))
            .padding(16.dp),
        state = listState,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item { HeaderCard(userName, navController) }
        item { MainScreen() }
        item { StatisticsCard(staticList, dashboardViewModel, navController) }
        item {
            BottomStatusSection(navController, staticList, dashboardViewModel)
        }
        item {
            AnimatedGoalOverviewCard(
                progress = if (isCardVisible) 0.83f else 0f,
                booked = 0,
                inProgress = 6
            )
        }
        item { LoginRecordsSection(loginRecordViewModel) }
    }

}

@Composable
fun MainScreen() {
    val repository = remember { DurationRepository(RetrofitClient.apiService) }
    val viewModel: DurationViewModel = viewModel(
        factory = DurationViewModelFactory(repository)
    )
    val context = LocalContext.current
    val FromTo = remember { mutableStateOf("") }
    val ids = remember { mutableStateOf("") }
    val sharedPreferences = PreferenceManager(context)

    LaunchedEffect(Unit) {
        FromTo.value = sharedPreferences.getString("contact", "") ?: ""
        ids.value = sharedPreferences.getString("empid", "") ?: ""
    }
    CallDurationScreen(viewModel = viewModel, empId = ids.value, empNum = FromTo.value)
}


@Composable
fun CallDurationScreen(
    viewModel: DurationViewModel, empId: String, empNum: String
) {
    val dateFormat = remember { SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()) }
    val context = LocalContext.current
    val calendar = remember { Calendar.getInstance() }
    var selectedDate by remember { mutableStateOf(dateFormat.format(Date())) }



    LaunchedEffect(selectedDate) {
        viewModel.loadTotalDuration(empId, empNum, selectedDate)
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        colors = CardDefaults.cardColors(Color.White),
        modifier = Modifier
            .fillMaxWidth()
            .padding(0.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Call Log",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.clickable {
                        DatePickerDialog(
                            context,
                            { _, year, month, dayOfMonth ->
                                calendar.set(year, month, dayOfMonth)
                                selectedDate = dateFormat.format(calendar.time)
                            },
                            calendar.get(Calendar.YEAR),
                            calendar.get(Calendar.MONTH),
                            calendar.get(Calendar.DAY_OF_MONTH)
                        ).show()
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Select Date",
                        tint = Color.Gray,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = selectedDate,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            if (viewModel.isLoading) {
                CircularProgressIndicator()
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround
                ) {
                    StatisticBox(
                        icon = Icons.Default.Call,
                        count = viewModel.totalCalls.toString(),
                        label = "Total Calls",
                        bgColor = Color(0xFFE8DAF8)
                    )
                    StatisticBox(
                        icon = Icons.Default.PhoneCallback,
                        count = viewModel.talkTime,
                        label = "Talk Time",
                        bgColor = Color(0xFFB3E5FC)
                    )
                    StatisticBox(
                        icon = Icons.Default.PhoneForwarded,
                        count = viewModel.ringingTime,
                        label = "Ringing Time",
                        bgColor = Color(0xFFFFCDD2)
                    )
                }
            }
        }
    }
}

@Composable
fun StatisticBox(icon: ImageVector, count: String, label: String, bgColor: Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(50.dp)
                .background(bgColor, CircleShape)
        ) {
            Icon(icon, contentDescription = label, tint = Color.Black)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(text = count, fontWeight = FontWeight.Bold)
        Text(text = label, style = MaterialTheme.typography.bodySmall)
    }
}


@Composable
private fun LoginRecordsSection(viewModel: LoginRecordViewModel) {
    when {
        viewModel.isLoading -> LoadingPlaceholder()
        viewModel.errorMessage != null -> ErrorPlaceholder(viewModel.errorMessage)
        else -> LogActivityCard(viewModel.loginRecords)
    }
}

@Composable
private fun LoadingPlaceholder() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .background(Color.LightGray.copy(0.1f)),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
private fun ErrorPlaceholder(errorMessage: String?) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp),
        contentAlignment = Alignment.Center
    ) {
        Text("Error: ${errorMessage ?: "Unknown error"}", color = Color.Red)
    }
}

@Composable
fun HeaderCard(userName: String, navController: NavController) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    "You Are Doing Great",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    "Welcome Back",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    userName,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF5F33E1)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { navController.navigate("AddEnquiry") },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE15C33))
                ) {
                    Text("Sales Inquiry", color = Color.White)
                }
            }
            Icon(
                imageVector = Icons.Default.EmojiEvents,
                contentDescription = "Medal",
                tint = Color(0xFFFFA726),
                modifier = Modifier.size(60.dp)
            )
        }
    }
}


@Composable
fun StatisticsCard(
    staticList: SnapshotStateList<Static>,
    viewModel: DashBoardStaticsViewModel,
    navController: NavController
) {
    if (staticList.isEmpty() && viewModel.dashboardStatics.isNotEmpty()) {
        viewModel.dashboardStatics.take(3).forEach { item ->
            staticList.add(Static(name = item.name, count = item.num.toString()))
        }
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Statistics",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    "Updated 1 min ago",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color.Gray
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                staticList.take(3).forEachIndexed { index, static ->
                    when (index) {
                        0 -> StatisticItem(
                            icon = Icons.Default.TrendingUp,
                            label = static.name,
                            value = static.count,
                            color = Color(0xFFD6CFFF),
                            navController = navController
                        )

                        1 -> StatisticItem(
                            icon = Icons.Default.Person,
                            label = static.name,
                            value = static.count,
                            color = Color(0xFFD9FBFF),
                            navController = navController
                        )

                        2 -> StatisticItem(
                            icon = Icons.Default.Inbox,
                            label = static.name,
                            value = static.count,
                            color = Color(0xFFFFE3E3),
                            navController = navController
                        )

                    }
                }
            }
        }
    }
}

@Composable
fun StatisticItem(
    icon: ImageVector,
    label: String,
    value: String,
    color: Color,
    navController: NavController
) {
    val contentColor = remember { Color.Black }
    val textStyle = MaterialTheme.typography.bodySmall

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(40.dp)
                .background(color, CircleShape)
                .clickable {
                    if (label.equals("Total Leads", ignoreCase = true)) {
                        navController.navigate("ViewEnquiry/All")
                    }
                }
        ) {
            Icon(icon, contentDescription = label, tint = contentColor)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(value, fontWeight = FontWeight.Bold)
        Text(label, style = textStyle)
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun BottomStatusSection(
    navController: NavController,
    staticList: SnapshotStateList<Static>,
    viewModel: DashBoardStaticsViewModel
) {
    val context = LocalContext.current
    val columns = getResponsiveColumnCount()
    var visible by remember { mutableStateOf(false) }

    when {
        viewModel.isLoading -> LoadingPlaceholder()

        viewModel.errorMessage?.isNotEmpty() == true -> {
            Toast.makeText(context, "Error: ${viewModel.errorMessage}", Toast.LENGTH_LONG).show()
        }

        viewModel.dashboardStatics.isNotEmpty() -> {
            LaunchedEffect(Unit) { visible = true }

            val filteredList = viewModel.dashboardStatics.drop(3)

            LazyVerticalGrid(
                columns = GridCells.Fixed(columns),
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 1000.dp), // Height badha dein agar cards jyada hain
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                userScrollEnabled = false // Agar bahar LazyColumn hai to ise false rakhein
            ) {
                itemsIndexed(
                    items = filteredList, // Filtered list pass karein
                    key = { _, item -> item.name ?: "" }
                ) { index, item ->
                    // Ab index 0 se shuru hoga, isliye "Not Called" automatically Left side aayega
                    AnimatedVisibility(
                        visible = visible,
                        enter = fadeIn(
                            animationSpec = tween(
                                durationMillis = 300,
                                delayMillis = index * 100 // Delay ko index ke hisaab se set karein
                            )
                        ) + slideInVertically { it / 2 }
                    ) {
                        BottomStatusCard(
                            index = index,
                            item = item,
                            navController = navController,
                            modifier = Modifier
                                .fillMaxWidth()
                                .animateItemPlacement()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun LogActivityCard(logs: List<LoginRecordModel>) {
    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()
            .padding(8.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Log Activity",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF4A4A4A)
            )
            Spacer(modifier = Modifier.height(16.dp))

            logs.forEachIndexed { index, loginRecordModel ->
                if (index < 5) {
                    LogActivityItem(loginRecordModel)
                }
            }
        }
    }
}

@Composable
private fun LogActivityItem(log: LoginRecordModel) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Icon(
            imageVector = Icons.Default.CheckCircle,
            contentDescription = null,
            tint = Color(0xFF9272F3),
            modifier = Modifier
                .background(Color(0xFFF4F0FE), shape = CircleShape)
                .padding(8.dp)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Column {
            Text(
                text = getDayOfWeekOptimized(log.logintime),
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Medium
            )
            Text(
                text = log.logintime,
                style = MaterialTheme.typography.bodySmall,
                color = Color.Gray
            )
        }
    }
}

private fun getDayOfWeekOptimized(inputDate: String): String {
    return try {
        val date = inputDateFormat.parse(inputDate) ?: return "Invalid Date"
        dayOfWeekFormat.format(date)
    } catch (e: Exception) {
        "Invalid Date"
    }
}

@Composable
fun AnimatedGoalOverviewCard(
    progress: Float,  // expected range: 0.0 to 1.0
    booked: Int,
    inProgress: Int
) {
    val percent = (progress * 100).toInt()

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(5.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    "Goal Overview",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF44475B)
                )
                Icon(Icons.Default.HelpOutline, contentDescription = "Info", tint = Color.Gray)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Circular Progress
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(180.dp)
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val stroke = 12.dp.toPx()
                    val sweepAngle = progress * 360f

                    // Background circle
                    drawArc(
                        color = Color(0xFFF0F0F0),
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )

                    // Foreground progress arc
                    drawArc(
                        brush = Brush.linearGradient(
                            colors = listOf(Color(0xFF00C775), Color(0xFF00C0FF))
                        ),
                        startAngle = -90f,
                        sweepAngle = sweepAngle,
                        useCenter = false,
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                }

                Text(
                    "$percent%",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF44475B)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Bottom Stats Row
            Row(
                Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF9F9F9)),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem("Booked", booked.toString())
                StatItem("In Progress", inProgress.toString())
            }
        }
    }
}


@Composable
private fun StatItem(label: String, value: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(12.dp)
    ) {
        Text(label, color = Color.Gray)
        Text(value, fontWeight = FontWeight.Bold, color = Color(0xFF44475B))
    }
}

@Composable
fun BottomStatusCard(
    index: Int,
    item: DashboardStaticsResponse,
    navController: NavController,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val uiConfig = remember(item.name) {
        getDashboardUIConfig(item.name)
    }

    Card(
        modifier = modifier
            .width(160.dp)
            .height(130.dp)
            .padding(5.dp)
            .clickable {
                if (item.num == 0) {
                    Toast.makeText(context, "There is No any Lead", Toast.LENGTH_LONG).show()
                    return@clickable
                }
                val name = getOriginalText(item)
                val encodedName = Uri.encode(name) // "Not Called" becomes "Not%20Called"
                navController.navigate("ViewEnquiry/${encodedName}")
              //  navController.navigate("ViewEnquiry/Interested")

            },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        colors = CardDefaults.cardColors(Color.White)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(36.dp)
                    .background(uiConfig.bgColor, CircleShape)
            ) {
                Icon(uiConfig.icon, contentDescription = item.name, tint = uiConfig.textColor)
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(item.num.toString(), fontWeight = FontWeight.Bold)
            Text(item.name, color = uiConfig.textColor)
        }
    }
}

data class DashboardItemUI(
    val icon: ImageVector,
    val textColor: Color,
    val bgColor: Color
)

fun getDashboardUIConfig(name: String): DashboardItemUI {
    val icon = dashboardIcons[name] ?: Icons.Default.Info
    return when (name) {
        "Not Called" -> DashboardItemUI(icon, Color.Cyan, Color(0xFFE91E63))
        "Interested" -> DashboardItemUI(icon, Color.Red, Color(0xFFFFEBEE))
        "Not Picked" -> DashboardItemUI(icon, Color(0xFFFFA726), Color(0xFFFFF3E0))
        "Follow Up" -> DashboardItemUI(icon, Color(0xFF4CAF50), Color(0xFFE8F5E9))
        "Number Busy" -> DashboardItemUI(icon, Color.Cyan, Color(0xFFE1F5FE))
        "Meeting" -> DashboardItemUI(icon, Color.Red, Color(0xFFFFEBEE))
        "Switch Off" -> DashboardItemUI(icon, Color(0xFFFFA726), Color(0xFFFFF3E0))
        "Visit" -> DashboardItemUI(icon, Color(0xFF43A047), Color(0xFFE8F5E9))
        "Invalid" -> DashboardItemUI(icon, Color.Cyan, Color(0xFFE0F7FA))
        "Broker" -> DashboardItemUI(icon, Color.Red, Color(0xFFFFEBEE))
        "Not Interested" -> DashboardItemUI(icon, Color(0xFFFFA726), Color(0xFFFFF3E0))
        "Booked" -> DashboardItemUI(icon, Color(0xFF43A047), Color(0xFFE8F5E9))

        else -> DashboardItemUI(icon, Color.Gray, Color.LightGray)
    }
}

fun getOriginalText(item: DashboardStaticsResponse): String {
    return when (item.name) {
        "Total Leads" -> "Total Leads"
        "Not Called" -> "Not Called"
        "Interested" -> "Interested"
        "Not Picked" -> "Not-Picked"
        "Follow Up" -> "Follow-Up"
        "Number Busy" -> "Number-Busy"
        "Meeting" -> "Meeting"
        "Switch Off" -> "Switch-off"
        "Visit" -> "Visit"
        "Invalid" -> "Invalid"
        "Broker" -> "Broker"
        "Not Interested" -> "Not-Interested"
        "Booked" -> "Booked"
        else -> ""
    }
}

@Composable
fun getResponsiveColumnCount(): Int {
    val configuration = LocalConfiguration.current
    return when (configuration.screenWidthDp) {
        in 0..599 -> 2
        in 600..839 -> 3
        else -> 4
    }
}

data class Static(val name: String, val count: String)


