package com.example.havendaxa_attendance.ui.Screen
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.havendaxa_attendance.Model.AdvanceTransaction
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.ViewModel.AdvanceViewModel // Import the new ViewModel
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdvanceAmount(
    navController: NavController,
) {
    val advanceViewModel: AdvanceViewModel = viewModel()
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var selectedTab by remember { mutableStateOf("Advance") } // Keep as var if you want to change it
    val tabs = listOf("Expense", "Advance", "Transfer")

    // Observe data from ViewModel
    val advanceTransactions by advanceViewModel.advanceTransactions.collectAsState()
    val totalAdvanceAmount by advanceViewModel.totalAdvanceAmount.collectAsState()
    val isLoading by advanceViewModel.isLoading.collectAsState()
    val snackbarMessage by advanceViewModel.message.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val currentDate = remember {
        val formatter = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
        formatter.format(Date())
    }
    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { message ->
            scope.launch {
                snackbarHostState.showSnackbar(message, duration = SnackbarDuration.Short)
                advanceViewModel.clearMessage() // Consume the message after showing
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF2F2F2))
                .padding(horizontal = 20.dp)
                .padding(paddingValues) // Apply padding from Scaffold
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Transactions",
                fontSize = 22.sp,
                fontFamily = FontFamily(Font(R.font.raleway_extrabold)),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                tabs.forEach { tab ->
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .padding(horizontal = 4.dp)
                            .clip(RoundedCornerShape(20.dp))
                            .background(if (selectedTab == tab) Color.Black else Color.White)
                            .clickable {
                                selectedTab = tab // Update selected tab state
                                when (tab) {
                                    "Expense" -> navController.navigate("Expense Amount")
                                    "Transfer" -> navController.navigate("Transfer Amount")
                                }
                            }
                            .padding(vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = tab,
                            color = if (selectedTab == tab) Color.White else Color.Black,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = totalAdvanceAmount, // Display total from ViewModel
                fontSize = 32.sp,
                fontFamily = FontFamily(Font(R.font.poppins_bold)),
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )
            // You might want to get the month dynamic from the API response or current date
            Text(
                text = "on the month of ${currentDate }", // Dynamic year
                color = Color.Gray,
                fontSize = 14.sp,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            )

            Spacer(modifier = Modifier.height(24.dp))

            if (isLoading) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            } else if (advanceTransactions.isEmpty()) {
                Text(
                    text = "No advance transactions found",
                    color = Color.Gray,
                    fontSize = 14.sp,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

            }
            else {
                LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(advanceTransactions) { transaction ->
                        TransactionCard(transaction = transaction)
                    }
                }
            }
        }
    }
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun TransactionCard(transaction: AdvanceTransaction) { // Changed to accept AdvanceTransaction directly
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(Color(0xFFF0F0F0)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.rs),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )
        }

        Spacer(modifier = Modifier.width(16.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = transaction.paymentto.toString(),
                fontSize = 16.sp,
                color = Color.Black
            )
            // Use DateTimeFormatter to display the date
            Row {
                Text(
                    text = transaction.entrydate.toString(),
                    fontSize = 14.sp,
                    color = Color.Gray
                )
                Spacer(modifier = Modifier.width(5.dp))

                Text(
                    text = transaction.entrytime.toString(),
                    fontSize = 14.sp,
                    color = Color.Gray
                )
            }
        }

        Text(
            text = transaction.amount,
            color = Color(0xFF2DB964),
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}
