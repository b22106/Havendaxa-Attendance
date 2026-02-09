package com.example.havendaxa_attendance.ui.Screen // Ensure this matches your package name

import android.Manifest // Required for permission constants
import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager // Required for permission check
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.Person // Example icon for "Payment To"
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat // Required for permission check
import androidx.core.content.FileProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.ViewModel.ExpenseViewModel
import com.example.havendaxa_attendance.ViewModel.TransactionViewModel
import com.example.havendaxa_attendance.objectt.RetrofitClient
import com.example.havendaxa_attendance.objectt.RetrofitClientApi
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@SuppressLint("ContextCastToActivity")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TransferScreen(navController: NavController) {
    val transactionViewModel: TransactionViewModel = viewModel()

    val context = LocalContext.current
    val currentActivity = LocalContext.current as? Activity // For finish() if needed

    val people = listOf("Akhilesh Sharma", "Priyanka Sharma", "Ravi Kumar")
    var selectedPerson by remember { mutableStateOf<String?>(null) }
    var expandedPerson by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()
    var selectedTab by remember { mutableStateOf("Transfer") }
    val tabs = listOf("Expense", "Advance", "Transfer")

    var amount by remember { mutableStateOf(TextFieldValue("")) }
    var expandedPaymentMode by remember { mutableStateOf(false) }
    var selectedPaymentMode by remember { mutableStateOf("Cash") }
    val paymentModes = listOf("Cash", "Any UPI", "Debit/Credit Card")

    var selectedImageUripay by remember { mutableStateOf<Uri?>(null) }
    val showDialog = remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() } // For displaying messages

    // Observe ViewModel states
    val isLoading by transactionViewModel.isLoading.collectAsState()
    val snackbarMessage by transactionViewModel.message.collectAsState()
    val addExpenseSuccess by transactionViewModel.addTransactionSuccess.collectAsState()
    val scope = rememberCoroutineScope() // For launching coroutines for snackbar
    val currentDate = remember {
        val formatter = SimpleDateFormat(" dd MMMM yyyy", Locale.getDefault())
        formatter.format(Date())
    }

    // Handle Snackbar messages from ViewModel
    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { message ->
            scope.launch {
                snackbarHostState.showSnackbar(message, duration = SnackbarDuration.Short)
                transactionViewModel.clearMessage() // Consume the message
            }
        }
    }

    // Handle successful expense addition
    LaunchedEffect(addExpenseSuccess) {
        if (addExpenseSuccess) {
            Toast.makeText(context, "Transaction Added Successfully!", Toast.LENGTH_SHORT).show()
          // navController?.navigate("Expenses") // Navigate back on success
            transactionViewModel.resetAddExpenseSuccess() // Reset the flag
        }
    }


    // --- Camera and File Logic ---
    // Ensure unique filename for camera images
    val cameraImageUri: Uri = remember {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val imageFile = File(context.cacheDir, "camera_image_$timestamp.jpg").apply {
            createNewFile() // Ensure file exists
        }
        val authority = "${context.packageName}.fileprovider"
        FileProvider.getUriForFile(context, authority, imageFile)
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            selectedImageUripay = cameraImageUri
        } else {
            Toast.makeText(context, "Failed to capture image", Toast.LENGTH_SHORT).show()
        }
    }

    val galleryLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUripay = uri
    }

    // --- Runtime Camera Permission Handling ---
    var hasCameraPermission by remember {
        mutableStateOf(
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED
        )
    }
    val cameraPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted: Boolean ->
        hasCameraPermission = isGranted
        if (isGranted) {
            // Permission granted, now launch the camera
            try {
                cameraLauncher.launch(cameraImageUri)
            } catch (e: Exception) { // Catch potential errors like FileUriExposedException or ActivityNotFoundException
                Toast.makeText(context, "Error launching camera: ${e.message}", Toast.LENGTH_LONG)
                    .show()
                e.printStackTrace()
            }
        } else {
            Toast.makeText(
                context,
                "Camera permission denied. Please enable it in app settings.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    // --- UI ---
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(scrollState)
            .background(Color(0xFFF2F2F2))
            .padding(horizontal = 20.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Add Transaction",
            fontSize = 22.sp,
            fontFamily = FontFamily(Font(R.font.raleway_extrabold)),
            modifier = Modifier.align(Alignment.CenterHorizontally),
            color = Color.Black
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Tabs (Expense, Advance, Transfer)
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
                            selectedTab = tab
                            when (tab) {
                                "Expense" -> navController.navigate("Expense Amount")
                                "Advance" -> navController.navigate("Advance Amount")
//                                "Transfer" ->navController.navigate("Transfer Amount")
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

        // Display Amount and Date (Static for now)
        Text(
            text = "₹150.00",
            fontSize = 32.sp,
            fontFamily = FontFamily(Font(R.font.poppins_bold)),
            modifier = Modifier.align(Alignment.CenterHorizontally),
            color = Color.Black
        )
        Text(
            text = currentDate,
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(24.dp))

        // Amount Input TextField
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .padding(horizontal = 16.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFFF0F0F0)),
                contentAlignment = Alignment.Center
            ) {
                Text("₹", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.DarkGray)
            }
            Spacer(modifier = Modifier.width(8.dp))
            TextField(
                value = amount,
                onValueChange = { amount = it },
                placeholder = { Text("Amount") },
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White,
                    disabledContainerColor = Color.White,
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    cursorColor = Color.Black,
                    focusedTextColor = Color.Black,
                    unfocusedTextColor = Color.Black
                ),
                modifier = Modifier.weight(1f),
                textStyle = LocalTextStyle.current.copy(fontSize = 16.sp) // Ensure text size is good
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Payment To (Dropdown)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .clickable { expandedPerson = !expandedPerson }
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF0F0F0)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person, // Using a standard person icon
                        contentDescription = "Person icon",
                        modifier = Modifier.size(24.dp),
                        tint = Color.DarkGray
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = selectedPerson ?: "Payment To",
                    color = if (selectedPerson == null) Color.Gray else Color.Black,
                    fontSize = 16.sp, fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    imageVector = if (expandedPerson) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                    contentDescription = if (expandedPerson) "Collapse" else "Expand",
                    tint = Color.Gray
                )
            }
            AnimatedVisibility(visible = expandedPerson) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    people.forEach { name ->
                        Text(
                            text = name,
                            fontSize = 15.sp,
                            color = if (selectedPerson == name) MaterialTheme.colorScheme.primary else Color.Black,
                            fontWeight = if (selectedPerson == name) FontWeight.SemiBold else FontWeight.Normal,
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable {
                                    selectedPerson = name
                                    expandedPerson = false
                                }
                                .padding(vertical = 10.dp, horizontal = 12.dp)
                        )
                        if (people.last() != name) {
                            HorizontalDivider(
                                color = Color(0xFFE0E0E0),
                                thickness = 0.5.dp,
                                modifier = Modifier.padding(horizontal = 12.dp)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Payment Mode (Dropdown)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .clickable { expandedPaymentMode = !expandedPaymentMode }
                .padding(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF0F0F0)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.CreditCard,
                        contentDescription = "Payment Mode Icon",
                        modifier = Modifier.size(24.dp),
                        tint = Color.DarkGray
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    "Payment Mode",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color.Black
                )
                Spacer(modifier = Modifier.weight(1f))
                Icon(
                    imageVector = if (expandedPaymentMode) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                    contentDescription = if (expandedPaymentMode) "Collapse" else "Expand",
                    tint = Color.Gray
                )
            }
            AnimatedVisibility(visible = expandedPaymentMode) {
                Column(modifier = Modifier.padding(top = 8.dp)) {
                    paymentModes.forEach { mode ->
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (selectedPaymentMode == mode) Color(0xFFE0E0E0) else Color(
                                        0xFFF9F9F9
                                    )
                                )
                                .clickable { selectedPaymentMode = mode }
                                .padding(vertical = 12.dp, horizontal = 16.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = mode,
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = Color.Black
                                )
                                if (mode == "Any UPI" || mode == "Debit/Credit Card") {
                                    Icon(
                                        imageVector = Icons.Default.AttachFile,
                                        contentDescription = "Attach Receipt for $mode",
                                        modifier = Modifier
                                            .rotate(90f)
                                                .clickable { showDialog.value = true },
                                        tint = Color.Black
                                    )
                                }
                            }
                        }
                        if (paymentModes.last() != mode) {
                            HorizontalDivider(
                                color = Color(0xFFEEEEEE),
                                thickness = 0.5.dp,
                                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 4.dp)
                            )
                        }
                    }
                }
            }

            // Image Source Selection Dialog
            if (showDialog.value) {
                AlertDialog(
                    onDismissRequest = { showDialog.value = false },
                    title = { Text("Select Image Source", color = Color.Black) },
                    confirmButton = {
                        TextButton(onClick = {
                            showDialog.value = false
                            if (hasCameraPermission) {
                                try {
                                    cameraLauncher.launch(cameraImageUri)
                                } catch (e: Exception) {
                                    Toast.makeText(
                                        context,
                                        "Could not launch camera: ${e.message}",
                                        Toast.LENGTH_LONG
                                    ).show()
                                    e.printStackTrace()
                                }
                            } else {
                                // Request permission
                                cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                            }
                        }) { Text("Camera") }
                    },
                    dismissButton = {
                        TextButton(onClick = {
                            showDialog.value = false
                            try {
                                galleryLauncher.launch("image/*")
                            } catch (e: Exception) {
                                Toast.makeText(
                                    context,
                                    "Could not launch gallery: ${e.message}",
                                    Toast.LENGTH_LONG
                                ).show()
                                e.printStackTrace()
                            }
                        }) { Text("Gallery") }
                    }
                )
            }

            // Display Selected Image
            selectedImageUripay?.let { uri ->
                Spacer(modifier = Modifier.height(16.dp))
                Image(
                    painter = rememberAsyncImagePainter(model = uri), // Coil's rememberAsyncImagePainter
                    contentDescription = "Selected Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Cancel and Complete Buttons
        Row(modifier = Modifier.fillMaxWidth()) {
            Button(
                onClick = {
                    if (navController.previousBackStackEntry != null) {
                        navController.popBackStack()
                        Toast.makeText(context, "Transaction Cancelled", Toast.LENGTH_SHORT).show()
                    } else {
                        // If no back stack, you might want to close the activity or show a different message
                        currentActivity?.finish() // Example: Close activity
                        Toast.makeText(
                            context,
                            "Cancelled. No previous screen.",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC7C8CF)),
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Cancel", color = Color.Black) }

            Spacer(modifier = Modifier.width(16.dp))

            Button(
                onClick = {
                    if (amount.text.isBlank()) {
                        scope.launch {
                            snackbarHostState.showSnackbar(
                                "Amount cannot be empty.",
                                duration = SnackbarDuration.Short
                            )
                        }
                    } else {
                        transactionViewModel.addTransaction(
                            context = context,
                            amount = amount.text,
                            paymentto = selectedPerson.toString(),
                            paymentMode = selectedPaymentMode,
                            paymentAttachmentUri = selectedImageUripay,
                        )
                    }

                },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                modifier = Modifier.weight(1f),
                shape = RoundedCornerShape(12.dp)
            ) {
                if (isLoading) {
                    CircularProgressIndicator(
                        color = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                } else {

                    Text("Complete", color = Color.White)
                }
            }
        }
        Spacer(modifier = Modifier.height(16.dp)) // Space at the bottom
    }

}



