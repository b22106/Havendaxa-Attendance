package com.example.havendaxa_attendance.ui.Screen

import AttendanceViewModel
import android.os.Build
import android.widget.CalendarView
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.loader.AnimatedLoadingScreen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.time.LocalDate
import java.time.Month
import java.time.format.TextStyle
import java.util.*
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import com.example.havendaxa_attendance.ViewModel.AttendanceStatic_ViewModel



@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun Attendance() {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    val viewModel: AttendanceViewModel = viewModel()
    val attendance by viewModel.attendance.observeAsState()
    val isLoading by viewModel.isLoading.observeAsState(false)
    var showBottomSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    val department = remember { mutableStateOf("") }
    val currentDates = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
    var selectedMonthYear by remember {
        mutableStateOf(LocalDate.of(LocalDate.now().year, LocalDate.now().month, 1))
    }
    val month = selectedMonthYear.month.getDisplayName(TextStyle.SHORT, Locale.ENGLISH) // "Aug"
    val year = selectedMonthYear.year.toString() // "2025"
    val formattedMonthYear = "$month $year"
    val viewModelstatic: AttendanceStatic_ViewModel = viewModel()
    val sharedPreference = remember { PreferenceManager(context) }
    val empid = sharedPreference.getString("empid", "No Emp ID")
    val name = sharedPreference.getString("name", "No Name")
    val stats by viewModelstatic.stats.collectAsState()
    val loading by viewModelstatic.loading.collectAsState()

    val present = stats.find { it.name.equals("Present", true) }?.num ?: 0
    val absent = stats.find { it.name.equals("Absent", true) }?.num ?: 0
    val leave = stats.find { it.name.equals("Leave", true) }?.num ?: 0
    val lateIn = stats.find { it.name.equals("Late In", true) }?.num ?: 0

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            viewModel.fetchAttendance(empId = empid.toString(), date = currentDates)
            //  viewModelstatic.fetchStats(empId,month,year)

        }
    }
    LaunchedEffect(month,year) {
        viewModelstatic.fetchStats(empid.toString(),month,year)

    }
//    var selectedMonthYear by remember {
//        mutableStateOf(LocalDate.of(LocalDate.now().year, LocalDate.now().month, 1))
//    }

    val scrollState = rememberScrollState()
    var showDialog by remember { mutableStateOf(false) }
    var selectedDate by remember { mutableStateOf("") }
    val time = remember { mutableStateOf(currentTime()) }
    LaunchedEffect(Unit) {
        while (true) {
            time.value = currentTime()
            delay(1000L)
        }
    }
    val currentDate = SimpleDateFormat("MMMM dd, yyyy - EEEE", Locale.getDefault()).format(Date())
    attendance?.let { it ->
        Spacer(modifier = Modifier.height(16.dp))
        // Attendance List
        val attendanceList = listOf(
            AttendanceItem((it.TimeClk1N ?: "-").toString(), "check in", Color(0xFF2ECC71)),
            AttendanceItem((it.TimeClk2N ?: "-").toString(), "check out", Color(0xFFE74C3C)),
            AttendanceItem((it.TimeClk3N ?: "-").toString(), "check in", Color(0xFF2ECC71)),
            AttendanceItem((it.TimeClk4N ?: "-").toString(), "check out", Color(0xFFE74C3C)),
            AttendanceItem((it.TimeClk5N ?: "-").toString(), "check in", Color(0xFF2ECC71)),
            AttendanceItem((it.TimeClk6N ?: "-").toString(), "check out", Color(0xFFE74C3C)),
            AttendanceItem((it.TimeClk7N ?: "-").toString(), "check in", Color(0xFF2ECC71)),
//          AttendanceItem((it.TimeOutN ?: "-").toString(), "check out", Color(0xFFE74C3C)),
            AttendanceItem(formatHoursAndMinutes(it.Total_working), "total time", Color.Black)
        )
        val validPunches = attendanceList.filter {
            it.time != "-" && it.time != "0.0" && it.time != "0" && it.label != "total time"
        }
        val lastValidPunch = validPunches.lastOrNull()
        val isCheckIn = lastValidPunch?.label?.trim()?.lowercase() == "check in"
        val statusImageRes = if (isCheckIn) R.drawable.checkin else R.drawable.outs
        val statusLabelText = if (isCheckIn) "Check In" else "Check Out"
        val statusLabelColor = if (isCheckIn) Color(0xFFDD6A00) else Color(0xFFDD6A00)
        val statusLabelBg = Color(0xFFFFE6CC)


        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF2F2F2))
                .verticalScroll(scrollState)
                .padding(16.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "${name}(${empid})",
                    fontSize = 22.sp,
                    fontFamily = FontFamily(Font(R.font.raleway_extrabold))
                )

                Image(
                    painter = painterResource(id = R.drawable.havendaxa),
                    contentDescription = "Profile",
                    modifier = Modifier
                        .size(40.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .padding(6.dp)
                )
            }

            Column(
                modifier = Modifier
                    .padding(12.dp)
                    .fillMaxWidth()
                    .background(Color.White, RoundedCornerShape(24.dp))
                    .padding(all = 20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = statusImageRes),
                    contentDescription = null,
                    modifier = Modifier.size(185.dp)
                )
                Box(
                    modifier = Modifier
                        .offset(y = -11.dp)
                        .background(statusLabelBg, RoundedCornerShape(10.dp))
                        .padding(horizontal = 60.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = statusLabelText,
                        color = statusLabelColor,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))

                lastValidPunch?.let {
                    Text(
                        text = "Last Punch Time: ${attendance?.TimeOutN}",
                        color = Color.DarkGray,
                        fontSize = 14.sp
                    )
                }
                Text(
                    text = "Total Break: ${attendance?.Total_break}",
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = formatHoursAndMinutes(attendance?.Total_working ?: "-"),
                    fontSize = 26.sp,
                    color = Color.Black,
                    fontFamily = FontFamily(Font(R.font.poppins_extrabold)),
                )

                Text(
                    text = currentDate,
                    fontSize = 14.sp,
                    color = Color.Gray
                )

                Spacer(modifier = Modifier.height(20.dp))
                Divider()
                Spacer(modifier = Modifier.height(16.dp))

                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(20.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(attendanceList) { item ->
                        AttendanceTime(item)
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(30.dp)
                    )
                    .padding(12.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                Row(
                    modifier = Modifier
                        .padding(horizontal = 8.dp, vertical = 8.dp)
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${formattedMonthYear}",
                        fontSize = 17.5.sp,
                        fontFamily = FontFamily(Font(R.font.raleway_rold)),
                    )
                    Icon(
                        imageVector = Icons.Default.CalendarMonth,
                        contentDescription = null,
                        modifier = Modifier
                            .padding(2.dp)
                            .clickable {
                                showBottomSheet = true
                            }
                    )
                }

                if (showBottomSheet) {
                    ModalBottomSheet(
                        onDismissRequest = { showBottomSheet = false },
                        sheetState = sheetState,
                        containerColor = Color.White,
                        content = {
                            MonthSelectionBottomSheetContent(
                                onMonthSelected = { year, month ->
                                    selectedMonthYear = LocalDate.of(year, month, 1)
                                    scope.launch { sheetState.hide() }.invokeOnCompletion {
                                        if (!sheetState.isVisible) {
                                            showBottomSheet = false
                                        }
                                    }
                                },
                                currentSelectedMonth = selectedMonthYear.month,
                                currentSelectedYear = selectedMonthYear.year
                            )
                        }
                    )
                }
                Spacer(modifier = Modifier.height(20.dp))

                // Summary Section
                Text(
                    "Summary",
                    fontSize = 10.5.sp,
                    color = Color(0xFFB4B4B4),
                    fontFamily = FontFamily(Font(R.font.raleway_semibold)),
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(8.dp)
                ) {
                    val cardHeight = 60.dp
                    val cardSpacing = 7.dp

                    // First row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(cardSpacing)
                    ) {
                        SummaryCard(
                            count = present.toString(),
                            label = "Present Days",
                            strokeColor = Color(0xFFCBC3F9),
                            backgroundColor = Color(0xFFF5F3FF),
                            textColor = Color(0xFF9C8CF7),
                            modifier = Modifier
                                .weight(1f)
                                .height(cardHeight)
                        )
                        SummaryCard(
                            count = absent.toString(),
                            label = "Absent Days",
                            strokeColor = Color(0xFFC8D9DE),
                            backgroundColor = Color(0xFFF1F6F7),
                            textColor = Color(0xFF80A5AE),
                            modifier = Modifier
                                .weight(1f)
                                .height(cardHeight),
                        )
                    }

                    Spacer(modifier = Modifier.height(cardSpacing))

                    // Second row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(cardSpacing)
                    ) {
                        SummaryCard(
                            count = lateIn.toString(),
                            label = "Late In",
                            strokeColor = Color(0xFFFFCFCF),
                            backgroundColor = Color(0xFFFFF2F2),
                            textColor = Color(0xFFFF8080),
                            modifier = Modifier
                                .weight(1f)
                                .height(cardHeight),
                        )
                        SummaryCard(
                            count = leave.toString(),
                            label = "Total Leaves",
                            strokeColor = Color(0xFFFFE4B3),
                            backgroundColor = Color(0xFFFFF8EB),
                            textColor = Color(0xFFFFB347),
                            modifier = Modifier
                                .weight(1f)
                                .height(cardHeight),
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
                    .background(
                        color = Color.White,
                        shape = RoundedCornerShape(30.dp)
                    )
                    .padding(12.dp),
                verticalArrangement = Arrangement.Center,

                ) {

                AndroidView(
                    factory = { ctx ->
                        CalendarView(ctx).apply {
                            // 📆 Min Date = 6 months ago
                            val minDate = Calendar.getInstance().apply { add(Calendar.MONTH, -6) }
                            val maxDate = Calendar.getInstance()

                            this.minDate = minDate.timeInMillis
                            this.maxDate = maxDate.timeInMillis

                            setOnDateChangeListener { _, year, month, dayOfMonth ->
                                val dateStr =
                                    String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year)
                                // selectedDate = dateStr
                                viewModel.fetchAttendance(empId = empid.toString(), date = dateStr)
                                showDialog = true
                            }
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Text("Selected Date: $selectedDate", style = MaterialTheme.typography.bodyMedium)
            }
        }
        // 🧾 Attendance Dialog
        if (attendance != null && showDialog) {
            AlertDialog(
                onDismissRequest = { showDialog = false },
                confirmButton = {
                    TextButton(onClick = { showDialog = false }) {
                        Text("Close")
                    }
                },
                title = {
                    Text(
                        "Attendance Summary",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                },
                text = {
                    val it = attendance!!
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .fillMaxWidth()
                    ) {
                        InfoRows("👤 Name", it.EmpNameC)
                        InfoRows("📅 Date", it.ClockDateD)
                        InfoRows("🏢 Department", department.value)
                        InfoRows("⏳ Actual Hours", "${it.ActlWrkHrsN} hrs")
                        InfoRows("🕒 Time In", if (it.TimeInN > 0) "${it.TimeInN}" else "N/A")
                        InfoRows("🕔 Time Out", if (it.TimeOutN > 0) "${it.TimeOutN}" else "N/A")
                        InfoRows(
                            "🕔 Break Time",
                            if (it.Total_break > 0.toString()) "${it.Total_break}" else "N/A"
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        Divider()
                        Spacer(modifier = Modifier.height(8.dp))

                        // 🔹 Punch Times
                        Text("🔁 Punch Times", fontWeight = FontWeight.Bold)
                        val punches = listOf(
                            it.TimeClk1N to "TimeClk1N",
                            it.TimeClk2N to "TimeClk2N",
                            it.TimeClk3N to "TimeClk3N",
                            it.TimeClk4N to "TimeClk4N",
                            it.TimeClk5N to "TimeClk5N",
                            it.TimeClk6N to "TimeClk6N",
                            it.TimeClk7N to "TimeClk7N"
                        )

                        val validPunches = punches.filter { p -> p.first > 0.0 }
                        val punchValues = validPunches.map { it.first }

                        if (validPunches.isNotEmpty()) {
                            validPunches.forEach { (value, label) ->
                                InfoRows("🔹 $label", "$value")
                            }

                            val totalOfficeTime = calculateTotalOfficeTime(punchValues)
                            Spacer(modifier = Modifier.height(16.dp))
                            Divider()

                            val totalMinutes = (totalOfficeTime * 60).toInt()
                            val hours = totalMinutes / 60
                            val minutes = totalMinutes % 60
                            val formattedTime = "${hours} hrs ${minutes} mins"

                            val workingIcon = if (totalOfficeTime >= 8.0) "✅" else "🔴"
                            val workingColor =
                                if (totalOfficeTime >= 8.0) Color(0xFF2ECC71) else Color.Red

                            InfoRows(
                                label = "$workingIcon Total Working",
                                value = formattedTime,
                                valueColor = workingColor
                            )

                            Divider()
                        } else {
                            Text(
                                "No punch data available.",
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            )
        }
    }

    if (isLoading) {
        AnimatedLoadingScreen("Loading attendance data...")
    }

}

fun formatHoursAndMinutes(timeStr: String?): String {
    val time = timeStr?.toDoubleOrNull() ?: return "-"
    val hours = time.toInt()
    val minutes = ((time - hours) * 60).toInt()
    return "${hours}h ${minutes}m"
}

@Composable
fun InfoRows(label: String, value: String, valueColor: Color = Color.Black) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp, horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            fontWeight = FontWeight.Bold,
            fontSize = 14.sp
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = value,
            fontWeight = FontWeight.Bold,
            fontSize = 12.sp,
            color = valueColor
        )
    }
}

fun calculateTotalOfficeTime(punches: List<Double>): Double {
    var total = 0.0
    for (i in punches.indices step 2) {
        if (i + 1 < punches.size) {
            val checkIn = punches[i]
            val checkOut = punches[i + 1]
            if (checkIn > 0 && checkOut > checkIn) {
                total += checkOut - checkIn
            }
        }
    }
    return total
}


@Composable
fun AttendanceTime(item: AttendanceItem) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(
            imageVector = Icons.Default.AccessTime,
            contentDescription = null,
            tint = item.color
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(item.time, fontWeight = FontWeight.Bold)
        Text(item.label, fontSize = 12.sp, color = Color.Gray)
    }
}


data class AttendanceItem(val time: String, val label: String, val color: Color)

fun currentTime(): String {
    return SimpleDateFormat("hh:mm:ss a", Locale.getDefault()).format(Date())
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MonthSelectionBottomSheetContent(
    onMonthSelected: (Int, Month) -> Unit,
    currentSelectedMonth: Month,
    currentSelectedYear: Int
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Select Month",
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(16.dp)
        )

        val currentYear = LocalDate.now().year
        val years = remember { (2024..currentYear).toList().reversed() }

        var expandedYear by remember { mutableStateOf<Int?>(currentSelectedYear) }

        LazyColumn(
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            years.forEach { year ->
                item {
                    YearHeader(
                        year = year,
                        isExpanded = year == expandedYear,
                        onToggleExpand = {
                            expandedYear = if (expandedYear == year) null else year
                        }
                    )
                }
                if (year == expandedYear) {
                    items(Month.entries.toList().take(12)) { month ->
                        MonthItem(
                            year = year,
                            month = month,
                            isSelected = month == currentSelectedMonth && year == currentSelectedYear,
                            onMonthSelected = onMonthSelected
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun YearHeader(year: Int, isExpanded: Boolean, onToggleExpand: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggleExpand() }
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = year.toString(),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
        Icon(
            imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
            contentDescription = if (isExpanded) "Collapse" else "Expand"
        )
    }
    if (isExpanded) {
        Divider(
            color = Color.LightGray,
            thickness = 1.dp,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MonthItem(
    year: Int,
    month: Month,
    isSelected: Boolean,
    onMonthSelected: (Int, Month) -> Unit
) {
    val backgroundColor =
        if (isSelected) Color(0xFF1E88E5) else Color.Transparent
    val textColor = if (isSelected) Color.White else Color.Black
    val numberColor = if (isSelected) Color.White else Color.Black

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onMonthSelected(year, month) }
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .clip(RoundedCornerShape(8.dp))
            .background(backgroundColor),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .background(if (isSelected) Color.Transparent else Color(0xFFE0E0E0)),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = month.value.toString(),
                color = numberColor,
                fontWeight = FontWeight.Medium
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = month.getDisplayName(
                TextStyle.FULL,
                Locale.getDefault()
            ),
            color = textColor,
            fontSize = 16.sp
        )
    }
}

@Composable
fun SummaryCard(
    count: String,
    label: String,
    strokeColor: Color,
    backgroundColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(10.dp))
            .background(backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            Spacer(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
                    .background(strokeColor)
                    .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp),
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = count,
                    fontSize = 15.5.sp,
                    color = Color.Black,
                    fontFamily = FontFamily(Font(R.font.poppins_semibold)),

                    )
                Text(
                    text = label,
                    fontSize = 10.sp,
                    color = textColor,
                    fontFamily = FontFamily(Font(R.font.raleway_semibold)),


                    )
            }
        }
    }
}

