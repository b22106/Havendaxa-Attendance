package com.example.havendaxa_attendance.ui.Screen

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.ViewModel.AdvanceViewModel
import com.example.havendaxa_attendance.ViewModel.ExpenseViewModel
import kotlinx.coroutines.launch


// --- Data Classes ---
data class Transaction(
    val logoResId: Int,
    val amount: String,
    val title: String,
    val date: String,
    val iconResId: Int
)

// --- Dummy Data ---
val sampleExpense = 0.0
val sampleAdvance = 0.00

// --- Theme Colors ---
val ScreenBackground = Color(0xFFF2F2F2)
val ItemCardBackground = Color(0xFFFFFFFF)
val TextSecondaryLightBg = Color(0xFF757575)
val AccentBlue = Color(0xFF0A84FF)
val ExpenseOrange = Color(0xFFFF9F0A)
val AdvanceGreen = Color(0xFF34C759)

@Preview(showBackground = true)
@Composable
fun ExpensesMainScreen(navController: NavController) {
    // val expenseViewModel: ExpenseViewModel = viewModel()
//        val advanceViewModel: AdvanceViewModel = viewModel()
//    val totalAdvanceAmount by advanceViewModel.totalAdvanceAmount.collectAsState()

    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    val sharedPreference = remember { PreferenceManager(context) }
    val empId = remember { mutableStateOf("") }
    val name = remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        coroutineScope.launch {
            empId.value = sharedPreference.getString("empid", "") ?: ""
            name.value = sharedPreference.getString("name", "") ?: ""
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .padding(horizontal = 8.dp)

    ) {
        HeaderSection(userName = name.value)
        BalanceCardSection()
        Spacer(modifier = Modifier.height(16.dp))
        MonthSummaryHeader(navController)
        Spacer(modifier = Modifier.height(16.dp))
        MonthlySummaryRow(
            expenseAmount = String.format("%.1f", sampleExpense),
            advanceAmount = String.format("%.1f", sampleAdvance),
            navController
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Recent Transactions",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF000000),
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(8.dp))

        // TransactionListScreen()
    }
}

@SuppressLint("SuspiciousIndentation")
@Composable
fun BalanceCardSection(totalBalance: Double = sampleAdvance - sampleExpense) {
    val gradientBrush = Brush.horizontalGradient(
        listOf(Color(0xFF0A84FF), Color(0xFF1F1F1F))
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(220.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.card),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )

        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 24.dp)
                .fillMaxSize()
        ) {
            Text(
                text = "₹${"%.2f".format(totalBalance)}",
                color = Color.White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,

                )
            Text(
                text = "Total Balance Amount",
                color = Color(0xFFB0B0B0),
                fontSize = 14.sp
            )
            Spacer(modifier = Modifier.height(16.dp))

            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Color(0xFF3A3A3A))
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(0.5f)
                        .fillMaxHeight()
                        .background(brush = gradientBrush)
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "****   ****   ****  ****",
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = "VISA",
                    color = Color.White,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}


@Composable
fun HeaderSection(userName: String) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = "Good Morning!", fontSize = 12.sp, color = Color.Gray)
            Text(
                text = userName,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF000000)
            )
        }


    }
}


@Composable
fun MonthSummaryHeader(navController: NavController) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = "Month of May 2025",
            color = Color(0xFF464444),
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Icon(
            painter = painterResource(id = R.drawable.transfer),
            contentDescription = "Profile",
            modifier = Modifier
                .size(25.dp)
                .clickable {
                    navController.navigate("Transfer Amount")
                    // Toast.makeText(context, "Transaction Clicked!", Toast.LENGTH_SHORT).show()
                }
        )
    }

}

@Composable
fun MonthlySummaryRow(
    expenseAmount: String, advanceAmount: String,
    navController: NavController
) {
    val context = LocalContext.current

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        SummaryCardItem(
            iconPainter = painterResource(id = R.drawable.expense),
            iconTint = ExpenseOrange,
            amount = "₹$expenseAmount",
            label = "Expense",
            amountColor = ExpenseOrange,
            modifier = Modifier
                .weight(1f)
                .clickable() {
                    navController.navigate("Expense Amount")

                    Toast.makeText(context, "expenseAmount Clicked!", Toast.LENGTH_SHORT).show()

                }
        )
        Spacer(modifier = Modifier.width(16.dp))
        SummaryCardItem(
            iconPainter = painterResource(id = R.drawable.advance),
            iconTint = AdvanceGreen,
            amount = "₹$advanceAmount",
            label = "Advance",
            amountColor = AdvanceGreen,
            modifier = Modifier
                .weight(1f)
                .clickable() {
                    navController.navigate("Advance Amount")

                    Toast.makeText(context, "advanceAmount Clicked!", Toast.LENGTH_SHORT).show()

                }
        )
    }
}

@Composable
fun SummaryCardItem(
    iconPainter: Painter,
    iconTint: Color,
    amount: String,
    label: String,
    amountColor: Color,
    modifier: Modifier = Modifier

) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = ItemCardBackground),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 20.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .background(iconTint.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = iconPainter,
                    contentDescription = label,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = amount,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = amountColor
                )
                Text(text = label, fontSize = 13.sp, color = TextSecondaryLightBg)
            }
        }
    }
}

@Composable
fun TransactionListScreen() {
    val transactions = remember {
        listOf(
            Transaction(R.drawable.cash, "₹85.00", "Lamp Bulb", "02/05/25", R.drawable.expense),
            Transaction(R.drawable.cash, "₹150.00", "Recharge", "04/05/25", R.drawable.advance),
            Transaction(R.drawable.cash, "₹65.00", "Grocery", "06/05/25", R.drawable.advance)
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp),
    ) {
        items(transactions.size) { index ->
            TransactionCard(transaction = transactions[index])
        }
    }
}

@Composable
fun TransactionCard(transaction: Transaction) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = transaction.logoResId),
                contentDescription = "Logo",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(45.dp)
                    .clip(RoundedCornerShape(10.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(text = transaction.amount, fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
                Text(text = transaction.title, fontSize = 13.sp, color = Color.Gray)
            }
            Column(horizontalAlignment = Alignment.End) {
                Image(
                    painter = painterResource(id = transaction.iconResId),
                    contentDescription = null,
                    modifier = Modifier.size(20.dp)
                )
                Text(text = transaction.date, fontSize = 12.sp, color = Color.Gray)
            }
        }
    }
}
