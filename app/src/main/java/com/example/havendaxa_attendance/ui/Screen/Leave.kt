package com.example.havendaxa_attendance.ui.Screen

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.havendaxa_attendance.Model.LeaveData
import com.example.havendaxa_attendance.R

@Preview(showBackground = true)
@Composable
fun Leave()
{

    Column(modifier = Modifier.
          fillMaxSize()
        .padding(10.dp)
        .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Row(horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "leaves",
                modifier = Modifier
                    .padding(10.dp)
                    ,
                fontSize = 22.sp,
                fontFamily = FontFamily(Font(R.font.raleway_rold))
            )

           Icon(imageVector = Icons.Default.AccountCircle,
               contentDescription = "Profile",
                modifier = Modifier.size(30.dp)
            )
        }

        Card(modifier = Modifier.
            padding(15.dp).
            clickable {

            }
            .height(400.dp)
            .fillMaxWidth()
            ,
           shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White), // 👈 Set card background to white


        ) {
            Column (modifier = Modifier.
                padding(16.dp)
                .fillMaxSize()
           ){
                Text("Dashboard", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Summary", color = Color.Gray, fontSize = 14.sp)

                Spacer(modifier = Modifier.height(12.dp))

                Box (contentAlignment = Alignment.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.CenterHorizontally)
                    ){
//                    CircularProgressIndicator(
//                        progress = 2.0f,
//                        strokeWidth = 12.dp,
//                        color = Color(0xFF02B3E4),
//                        modifier = Modifier.fillMaxSize()
//                    )
//                    CircularProgressIndicator(
//                        progress = 4f,
//                        strokeWidth = 12.dp,
//                        color = Color(0xFFEFEFEF),
//                        modifier = Modifier.fillMaxSize()
//                    )
//                    Text(
//                        text = "72",
//                        fontSize = 24.sp,
//                        fontWeight = FontWeight.Bold,
//                        color = Color.Black
//                    )
                    CircularProgressRing(
                        targetPercentage =  (25f / 72f),
                        number = 72,
                        used=25,
                        modifier = Modifier.size(160.dp)
                    )

                }
                Spacer(modifier = Modifier.height(18.dp))
                UsedBalanceLegend()
                Spacer(modifier = Modifier.height(18.dp))
                Divider()
                Spacer(modifier = Modifier.height(12.dp))

                LeaveBar(
                    label = "Casual",
                    used = 10,
                    total = 48,
                    barColor = Color(0xFF00C781) // Green
                )
                LeaveBar(
                    label = "Sick",
                    used = 6,
                    total = 24,
                    barColor = Color(0xFFFFA500) // Orange
                )
            }
        }
        Card(modifier = Modifier.
        padding(15.dp).
        clickable {

        }
            .height(500.dp)
            .fillMaxWidth()
            ,
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White), // 👈 Set card background to white


        ) {
            LeaveRequestScreen()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaveRequestScreen() {

    var selectedFilter by remember { mutableStateOf("All") }
    val sheetState = rememberModalBottomSheetState()
    val scope = rememberCoroutineScope()
    var showSheet by remember { mutableStateOf(false) }


    if (showSheet) {
        ModalBottomSheet(
            onDismissRequest = { showSheet = false },
            sheetState = sheetState,
            shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
            containerColor = Color.White
        ) {
            LeaveFilter (
                onReset = { /* Handle Reset */ },
                onApply = { status, type -> /* Handle Apply */ },
                onDismiss = { showSheet = false }
            )
        }
    }
    val leaveList = listOf(
        LeaveData("20th Jan 2025", "Sick", "Pending", Color(0xFFFFC107)),
        LeaveData("20th Jan 2025", "Casual", "Rejected", Color(0xFFFF4C4C)),
        LeaveData("20th Jan 2025", "Casual", "Approved", Color(0xFF4CAF50)),
        LeaveData("20th Jan 2025", "Sick", "Pending", Color(0xFFFFC107)),
        LeaveData("20th Jan 2025", "Casual", "Approved", Color(0xFF4CAF50))
    )
    var filtername=when(selectedFilter){
        "All"-> leaveList
        else ->leaveList.filter { it.leaveType==selectedFilter }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text("Leave Request", fontWeight = FontWeight.Bold, fontSize = 20.sp)
            Icon(imageVector = Icons.Default.FilterList, contentDescription = "Filter",
                modifier = Modifier.clickable {
                          showSheet=true
                }
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Filter Buttons
        Row(
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier.fillMaxWidth()
                .horizontalScroll(rememberScrollState())

        ) {
            FilterButton(
                text = "All",
                selected = selectedFilter == "All",
                onClick = { selectedFilter = "All" }
            )
            Spacer(modifier = Modifier.width(10.dp))
            FilterButton(
                text = "Casual",
                selected = selectedFilter == "Casual",
                onClick = { selectedFilter = "Casual" }
            )
            Spacer(modifier = Modifier.width(10.dp))
            FilterButton(
                text = "Sick",
                selected = selectedFilter == "Sick",
                onClick = { selectedFilter = "Sick" }
            )
//            FilterButton(text = "Casual", selected = selectedFilter="All")
//            FilterButton(text = "Sick", selected = false)
        }

        Spacer(modifier = Modifier.height(16.dp))

        // LazyColumn for Leave Cards
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            itemsIndexed(leaveList) {index,leave ->
                LeaveCard(
                    date = leave.date,
                    leaveType = leave.leaveType,
                    status = leave.status,
                    statusColor = leave.statusColor
                )
            }
        }
    }
}
@Composable
fun FilterButton(text: String, selected: Boolean, onClick: () -> Unit) {
    val backgroundColor = if (selected) Color(0xFF026AA7) else Color(0xFFE0E0E0)
    val textColor = if (selected) Color.White else Color.Black

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(backgroundColor)
            .clickable { onClick() }
            .padding(horizontal = 28.dp, vertical = 10.dp)
    ) {
        Text(text = text, color = textColor, fontWeight = FontWeight.SemiBold)
    }
}
@Composable
fun LeaveCard(date: String, leaveType: String, status: String, statusColor: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = date, fontWeight = FontWeight.Bold)
                Box(
                    modifier = Modifier
                        .background(
                            color = statusColor.copy(alpha = 0.2f),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = status,
                        color = statusColor,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do eiusmod...",
                fontSize = 12.sp,
                color = Color.Gray,
            )

            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(
                            if (leaveType == "Sick") Color(0xFF00BCD4) else Color(0xFFFFC107)
                        )
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(text = leaveType, fontSize = 14.sp)
            }
        }
    }
}
@Composable
fun UsedBalanceLegend() {
    Row(
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        LegendItem(color = Color(0xFF02B3E4), label = "Used")      // Cyan dot
        LegendItem(color = Color(0xFFEFEFEF), label = "Balance")   // Grey dot
    }
}

@Composable
fun LegendItem(color: Color, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(10.dp)
                .clip(CircleShape)
                .background(color)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text(text = label, fontSize = 14.sp, color = Color.Black)
    }
}

@Composable
fun CircularProgressRing(
    targetPercentage: Float,
    number: Int,
    used: Int,
    modifier: Modifier = Modifier,
    strokeWidth: Dp = 12.dp,
    usedColor: Color = Color(0xFF02B3E4),
    bgColor: Color = Color(0xFFEFEFEF),
    animationDuration: Int = 1000
) {
    var progress by remember { mutableStateOf(0f) }
    var animatedNumberTarget by remember { mutableStateOf(0) }

    // Trigger animation when composable is shown
    LaunchedEffect(Unit) {
        progress = targetPercentage
//        animatedNumberTarget = number
        animatedNumberTarget = used
    }

    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = tween(
            durationMillis = animationDuration,
            easing = FastOutSlowInEasing
        ),
        label = "progressAnimation"
    )

    val animatedNumber by animateIntAsState(
        targetValue = animatedNumberTarget,
        animationSpec = tween(
            durationMillis = animationDuration,
            easing = FastOutSlowInEasing
        ),
        label = "numberAnimation"
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val size = size.minDimension
            val radius = size / 2
            val center = Offset(x = size / 2, y = size / 2)

            // Background circle
            drawArc(
                color = bgColor,
                startAngle = -90f,
                sweepAngle = 360f,
                useCenter = false,
                topLeft = Offset(
                    (size - radius * 2) / 2,
                    (size - radius * 2) / 2
                ),
                size = Size(radius * 2, radius * 2),
                style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            )

            // Foreground arc
            drawArc(
                color = usedColor,
                startAngle = -90f,
                sweepAngle = 360 * animatedProgress,
                useCenter = false,
                topLeft = Offset(
                    (size - radius * 2) / 2,
                    (size - radius * 2) / 2
                ),
                size = Size(radius * 2, radius * 2),
                style = Stroke(width = strokeWidth.toPx(), cap = StrokeCap.Round)
            )
        }

        // Animated Number Text
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(
                text = "$animatedNumber",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.width(4.dp))

            // Custom styled / separator
            Text(
                text = "/",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color.Gray,
                modifier = Modifier.graphicsLayer {
                    rotationZ = 15f // Rotate the slash for style
                }
            )

            Spacer(modifier = Modifier.width(4.dp))

            Text(
                text = "$number",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = Color.Gray
            )
        }

    }
}
//@Composable
//fun LeaveBar(label: String, used: Int, total: Int, barColor: Color) {
//    Column(modifier = Modifier.fillMaxWidth()) {
//        Row(
//            verticalAlignment = Alignment.CenterVertically,
//            horizontalArrangement = Arrangement.SpaceBetween,
//            modifier = Modifier.fillMaxWidth()
//        ) {
//            Text(
//                text = label,
//                fontSize = 14.sp,
//                fontWeight = FontWeight.SemiBold
//            )
//            Text(
//                text = "${String.format("%02d", used)}/${total}",
//                fontSize = 12.sp,
//                color = Color.Gray
//            )
//        }
//        Spacer(modifier = Modifier.height(4.dp))
//        Box(
//            modifier = Modifier
//                .fillMaxWidth()
//                .height(8.dp)
//                .clip(RoundedCornerShape(4.dp))
//                .background(Color(0xFFEFEFEF))
//        ) {
//            Box(
//                modifier = Modifier
//                    .fillMaxWidth(fraction = used.toFloat() / total)
//                    .height(8.dp)
//                    .clip(RoundedCornerShape(4.dp))
//                    .background(barColor)
//            )
//        }
//        Spacer(modifier = Modifier.height(12.dp))
//    }
//}
@Composable
fun LeaveBar(label: String, used: Int, total: Int, barColor: Color) {
    val targetFraction = if (total > 0) used.toFloat() / total else 0f

    // Animate the fill fraction
    val animatedFraction by animateFloatAsState(
        targetValue = targetFraction,
        animationSpec = tween(
            durationMillis = 1000,
            easing = FastOutSlowInEasing
        ),
        label = "BarFillAnimation"
    )

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = label,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = "${String.format("%02d", used)}/$total",
                fontSize = 12.sp,
                color = Color.Gray
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(Color(0xFFEFEFEF))
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedFraction)
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(barColor)
            )
        }
        Spacer(modifier = Modifier.height(12.dp))
    }
}


