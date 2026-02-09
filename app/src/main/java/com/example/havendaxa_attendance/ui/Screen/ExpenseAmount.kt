package com.example.havendaxa_attendance.ui.Screen

import android.Manifest
import android.app.Activity
import android.content.pm.PackageManager
import android.net.Uri
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AttachFile
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.ViewModel.ExpenseViewModel // Import your new ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel // Import for viewModel()
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ExpenseAmount(navController: NavController? = null) { // Inject ViewModel
    val context = LocalContext.current
    val expenseViewModel: ExpenseViewModel = viewModel()
    val scope = rememberCoroutineScope() // For launching coroutines for snackbar
    val scrollState = rememberScrollState()
    var selectedTab by remember { mutableStateOf("Expense") }
    val tabs = listOf("Expense", "Advance", "Transfer")
    var amount by remember { mutableStateOf(TextFieldValue("")) }
    var description by remember { mutableStateOf(TextFieldValue("")) }
    var expandedPaymentMode by remember { mutableStateOf(false) }
    var selectedPaymentMode by remember { mutableStateOf("Cash") }
    val paymentModes = listOf("Cash", "Any UPI", "Debit/Credit Card")
    var selectedImageUriDescription by remember { mutableStateOf<Uri?>(null) }
    var selectedImageUriPayment by remember { mutableStateOf<Uri?>(null) }
    val showDescriptionImageSourceDialog = remember { mutableStateOf(false) }
    val showPaymentImageSourceDialog = remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() } // For displaying messages
    // Observe ViewModel states
    val isLoading by expenseViewModel.isLoading.collectAsState()
    val snackbarMessage by expenseViewModel.message.collectAsState()
    val addExpenseSuccess by expenseViewModel.addExpenseSuccess.collectAsState()
    val currentDate = remember {
        val formatter = SimpleDateFormat(" dd MMMM yyyy", Locale.getDefault())
        formatter.format(Date())
    }

    // Handle Snackbar messages from ViewModel
    LaunchedEffect(snackbarMessage) {
        snackbarMessage?.let { message ->
            scope.launch {
                snackbarHostState.showSnackbar(message, duration = SnackbarDuration.Short)
                expenseViewModel.clearMessage() // Consume the message
            }
        }
    }

    // Handle successful expense addition
    LaunchedEffect(addExpenseSuccess) {
        if (addExpenseSuccess) {
            Toast.makeText(context, "Expense Added Successfully!", Toast.LENGTH_SHORT).show()
           // navController?.navigate("Expenses") // Navigate back on success
            expenseViewModel.resetAddExpenseSuccess() // Reset the flag
        }
    }

    // --- Camera and File Logic for Description Attachment ---
    val cameraImageUriDescription: Uri = remember {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val imageFile = File(context.cacheDir, "expense_description_image_$timestamp.jpg").apply {
            createNewFile()
        }
        val authority = "${context.packageName}.fileprovider"
        FileProvider.getUriForFile(context, authority, imageFile)
    }

    val cameraLauncherDescription = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            selectedImageUriDescription = cameraImageUriDescription
        } else {
            Toast.makeText(context, "Failed to capture description image", Toast.LENGTH_SHORT)
                .show()
        }
    }

    val galleryLauncherDescription = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUriDescription = uri
    }

    // --- Camera and File Logic for Payment Attachment ---
    val cameraImageUriPayment: Uri = remember {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val imageFile = File(context.cacheDir, "expense_payment_image_$timestamp.jpg").apply {
            createNewFile()
        }
        val authority = "${context.packageName}.fileprovider"
        FileProvider.getUriForFile(context, authority, imageFile)
    }

    val cameraLauncherPayment = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) {
            selectedImageUriPayment = cameraImageUriPayment
        } else {
            Toast.makeText(context, "Failed to capture payment image", Toast.LENGTH_SHORT).show()
        }
    }

    val galleryLauncherPayment = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        selectedImageUriPayment = uri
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
        if (!isGranted) {
            Toast.makeText(
                context,
                "Camera permission denied. Please enable it in app settings.",
                Toast.LENGTH_LONG
            ).show()
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .background(Color(0xFFF2F2F2))
                .padding(paddingValues) // Apply padding from Scaffold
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
                                    "Advance" -> navController?.navigate("Advance Amount")
                                    "Transfer" -> navController?.navigate("Transfer Amount")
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

            // Display Amount and Date (Static for now, you might want to make these dynamic)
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
                    Icon(
                        painter = painterResource(id = R.drawable.rs),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                TextField(
                    value = amount,
                    onValueChange = { newValue ->
                        // Basic validation for numeric input
                        if (newValue.text.matches(Regex("^\\d*\\.?\\d{0,2}$"))) {
                            amount = newValue
                        }
                    },
                    placeholder = { Text("Amount") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword), // Or Number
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
                    textStyle = LocalTextStyle.current.copy(fontSize = 16.sp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Description Input and Add Bill Button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White)
                    .padding(horizontal = 16.dp, vertical = 16.dp),
                verticalAlignment = Alignment.Top
            ) {
                // Icon Box
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFF0F0F0)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        painter = painterResource(id = R.drawable.desc),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                // Description Field
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Description",
                        color = Color.Gray,
                        fontSize = 14.sp
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    OutlinedTextField(
                        value = description,
                        onValueChange = { description = it },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(100.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedBorderColor = Color.LightGray,
                            focusedBorderColor = Color.Black,
                            focusedContainerColor = Color.White, // Ensure background is white
                            unfocusedContainerColor = Color.White
                        ),
                        maxLines = 3,
                        shape = RoundedCornerShape(8.dp)
                    )

                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Add Attachments Button (for description)
            Button(
                onClick = { showDescriptionImageSourceDialog.value = true },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.AttachFile,
                    contentDescription = "Attach",
                    tint = Color.White,
                    modifier = Modifier.rotate(45f)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Add Attachments", color = Color.White)
            }

            selectedImageUriDescription?.let { uri ->
                Spacer(modifier = Modifier.height(16.dp))
                Image(
                    painter = rememberAsyncImagePainter(uri),
                    contentDescription = "Selected Description Image",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(150.dp)
                        .clip(RoundedCornerShape(12.dp))
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Payment Mode Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.White)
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
                            imageVector = Icons.Default.CreditCard,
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
                    IconButton(onClick = { expandedPaymentMode = !expandedPaymentMode }) {
                        Icon(
                            imageVector = if (expandedPaymentMode) Icons.Filled.KeyboardArrowUp else Icons.Filled.KeyboardArrowDown,
                            contentDescription = if (expandedPaymentMode) "Collapse" else "Expand",
                            tint = Color.Gray
                        )
                    }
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
                                    .clickable {
                                        selectedPaymentMode = mode
                                    }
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
                                                .clickable {
                                                    showPaymentImageSourceDialog.value = true
                                                },
                                            tint = Color.Black
                                        )
                                    }
                                }
                            }
                            if (paymentModes.last() != mode) {
                                HorizontalDivider(
                                    color = Color(0xFFEEEEEE),
                                    thickness = 0.5.dp,
                                    modifier = Modifier.padding(
                                        start = 16.dp,
                                        end = 16.dp,
                                        top = 4.dp
                                    )
                                )
                            }
                        }
                    }
                }
                selectedImageUriPayment?.let { uri ->
                    Spacer(modifier = Modifier.height(16.dp))
                    Image(
                        painter = rememberAsyncImagePainter(uri),
                        contentDescription = "Selected Payment Image",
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
                        navController?.popBackStack()
                        Toast.makeText(context, "Transaction Cancelled", Toast.LENGTH_SHORT).show()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC7C8CF)),
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text("Cancel", color = Color.Black)
                }
                Spacer(modifier = Modifier.width(16.dp))
                Button(
                    onClick = {
                        // Call ViewModel function to add expense
                        if (amount.text.isBlank()) {
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    "Amount cannot be empty.",
                                    duration = SnackbarDuration.Short
                                )
                            }
                        } else {
                            expenseViewModel.addExpense(
                                context = context,
                                amount = amount.text,
                                description = description.text,
                                paymentMode = selectedPaymentMode,
                                descriptionAttachmentUri = selectedImageUriDescription,
                                paymentAttachmentUri = selectedImageUriPayment
                            )
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Black),
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(12.dp),
                    enabled = !isLoading // Disable button while loading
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
            Spacer(modifier = Modifier.height(16.dp))
        }

        // --- Image Source Selection Dialogs ---
        if (showDescriptionImageSourceDialog.value) {
            AlertDialog(
                onDismissRequest = { showDescriptionImageSourceDialog.value = false },
                title = { Text("Select Image Source", color = Color.Black) },
                confirmButton = {
                    TextButton(onClick = {
                        showDescriptionImageSourceDialog.value = false
                        if (hasCameraPermission) {
                            try {
                                cameraLauncherDescription.launch(cameraImageUriDescription)
                            } catch (e: Exception) {
                                Toast.makeText(
                                    context,
                                    "Could not launch camera: ${e.message}",
                                    Toast.LENGTH_LONG
                                ).show()
                                e.printStackTrace()
                            }
                        } else {
                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    }) { Text("Camera") }
                },
                dismissButton = {
                    TextButton(onClick = {
                        showDescriptionImageSourceDialog.value = false
                        try {
                            galleryLauncherDescription.launch("image/*")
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

        if (showPaymentImageSourceDialog.value) {
            AlertDialog(
                onDismissRequest = { showPaymentImageSourceDialog.value = false },
                title = { Text("Select Image Source", color = Color.Black) },
                confirmButton = {
                    TextButton(onClick = {
                        showPaymentImageSourceDialog.value = false
                        if (hasCameraPermission) {
                            try {
                                cameraLauncherPayment.launch(cameraImageUriPayment)
                            } catch (e: Exception) {
                                Toast.makeText(
                                    context,
                                    "Could not launch camera: ${e.message}",
                                    Toast.LENGTH_LONG
                                ).show()
                                e.printStackTrace()
                            }
                        } else {
                            cameraPermissionLauncher.launch(Manifest.permission.CAMERA)
                        }
                    }) { Text("Camera") }
                },
                dismissButton = {
                    TextButton(onClick = {
                        showPaymentImageSourceDialog.value = false
                        try {
                            galleryLauncherPayment.launch("image/*")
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
    }
}