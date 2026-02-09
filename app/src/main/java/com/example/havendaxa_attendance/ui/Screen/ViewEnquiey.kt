package com.example.havendaxa_attendance.ui.Screen

import android.content.Intent
import android.net.Uri
import android.util.Log
import android.widget.Toast
import androidx.annotation.DrawableRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.*
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.havendaxa_attendance.R
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.havendaxa_attendance.Model.FlterResponse
import com.example.havendaxa_attendance.Repository.EnquiryRepo
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.ViewModel.EquiryViewModel
import com.example.havendaxa_attendance.ViewModelFactory.EnquiryViewModelFactory
import androidx.compose.material.Icon
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import com.example.havendaxa_attendance.ViewModel.CallViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import java.net.HttpURLConnection
import java.net.URL

@Composable
fun ViewEnquiey(navController: NavController, status: String?) {
    var searchQuery by remember { mutableStateOf("") }
    val context = LocalContext.current
    val sharedPreference = remember { PreferenceManager(context) }
    val contact = remember { mutableStateOf("") }
    val callModel: CallViewModel = viewModel()
    val repository = remember { EnquiryRepo() }
    val viewModel: EquiryViewModel = viewModel(
        factory = EnquiryViewModelFactory(repository)
    )
    val sharedPreferences = PreferenceManager(context)

    val data = viewModel.enquiryList
    val filteredList = data.filter {
        it.fullname.contains(searchQuery, ignoreCase = true) ||
                it.city.trim().contains(searchQuery, ignoreCase = true) ||
                it.callstatus.trim().contains(searchQuery, ignoreCase = true) ||
                it.phone.trim().contains(searchQuery, ignoreCase = true)
    }

    LaunchedEffect(status) { // Unit ki jagah status dalein
        val finalCallStatus = if (status == "Not Called") "" else status.toString()
        viewModel.getFollowUps(
            empId = sharedPreferences.getString("empid").toString(),
            callStatus = finalCallStatus
        )
        contact.value = sharedPreference.getString("contact", "") ?: ""
        callModel.fetchAndCheck(
            contact.value,
            "${callModel.callDetails?.destinationnumber}",
            "${callModel.callDetails?.answerSTime}"
        )

    }
    when {
        callModel.loading -> {
          //  Text("Loading...")
        }

        callModel.matched -> {
            Column {
                Text("✅ Number matched!")
                Text("Caller: ${callModel.callDetails?.callernumber}")
                Text("Destination: ${callModel.callDetails?.destinationnumber}") // dynamic
                Text("Time: ${callModel.callDetails?.answerSTime}")
            }
        }
        else -> {
           // Toast.makeText(context, "❌ Number not matched!", Toast.LENGTH_SHORT).show()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {
        SearchWithPageSelector(onSearchQueryChange = { searchQuery = it })
        Spacer(modifier = Modifier.height(4.dp))

        when {
            viewModel.isLoading -> {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            viewModel.errorMessage.isNotEmpty() -> {
                Text("Error: ${viewModel.errorMessage}")
            }

            else -> {
                ContactListScreen(filteredList, searchQuery, navController)
            }
        }
    }
}

@Composable
fun SearchWithPageSelector(
    onSearchQueryChange: (String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }

    OutlinedTextField(
        value = searchQuery,
        onValueChange = {
            searchQuery = it
            onSearchQueryChange(it)
        },
        modifier = Modifier
            .fillMaxWidth()
            .height(55.dp)
            .padding(horizontal = 18.dp),
        placeholder = {
            Text(
                "Search by name, city, status, or phone",
                fontFamily = FontFamily(Font(R.font.raleway_rold)),
                fontSize = 14.sp,
                color = Color.Gray
            )
        },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = "Search Icon")
        },
        shape = RoundedCornerShape(28.dp),
        singleLine = true,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = MaterialTheme.colorScheme.primary,
            unfocusedBorderColor = Color.LightGray,
            cursorColor = MaterialTheme.colorScheme.primary,
            focusedLeadingIconColor = MaterialTheme.colorScheme.primary
        )
    )
}

@Composable
fun ContactListScreen(data: List<FlterResponse>, query: String, navController: NavController) {
    LaunchedEffect(Unit) {
        delay(1000)  // Delay 1 second
        data
    }
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
            .padding(4.dp)
    ) {
        Log.d("data>>>", "ContactListScreen: $data")

        items(data.size) { index ->
            LeadDetailCard(contact = data[index], index = index + 1, query = query, navController)
            //ContactCard(contact = data[index], index = index + 1, query = query, navController)
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
fun LeadDetailCard(
    contact: FlterResponse,
    index: Int,
    query: String,
    navController: NavController
) {
    val FromTo = remember { mutableStateOf("") }
    val coroutineScope = rememberCoroutineScope()
    var show = remember { mutableStateOf(false) }
    val context = LocalContext.current
    val sharedPreferences = PreferenceManager(context)
    var expanded by remember { mutableStateOf(false) }
    val options = listOf(
        "Not Called",
        "Interested",
        "Follow Up",
        "Number Busy",
        "Not Picked",
        "Meeting Online",
        "Meeting Offline",
        "Switch Off",
        "Booked",
        "Not Interested",
        "Broker",
        "Invalid",
    )
    var selectedOption by remember { mutableStateOf(options[0]) }

    var remarklist = mutableListOf(
        Remark("abc", "12/12/2024", "10:20PM"),
        Remark("abc", "12/12/2024", "10:20PM"),
        Remark("abc", "12/12/2024", "10:20PM"),
    )
    if (show.value) {
        RemarkBottomSheetHost(
            show = show,
            remarkList = remarklist,
            onSubmit = { newRemark ->
                remarklist.add(newRemark)
            },
            contact.id
        )
    }
    LaunchedEffect(Unit) {
        coroutineScope.launch {
            FromTo.value = sharedPreferences.getString("contact", "") ?: ""
        }
    }
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Name and Follow
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "$index",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp
                )
                Spacer(modifier = Modifier.width(8.dp))
                HighlightedText(text = contact.fullname, highlight = query)
                Spacer(modifier = Modifier.weight(1f))

                Column(horizontalAlignment = Alignment.End) {
                    Box {
                        Button(
                            onClick = { expanded = !expanded }, // Toggle dropdown
                            shape = RoundedCornerShape(12.dp),
                            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFF5F5F5),
                                contentColor = Color.Black
                            )
                        ) {
                            Text(text = selectedOption, fontSize = 12.sp, color = Color.Black)
                            Spacer(modifier = Modifier.width(15.dp))
                            Icon(
                                Icons.Default.KeyboardArrowDown, contentDescription = "Dropdown",
                                Modifier.size(10.dp)
                            )
                        }

                        DropdownMenu(
                            expanded = expanded,
                            onDismissRequest = { expanded = false }
                        ) {
                            options.forEach { option ->
                                DropdownMenuItem(
                                    text = { Text(option) },
                                    onClick = {
                                        selectedOption = option
                                        expanded = false
                                    }
                                )
                            }
                        }
                    }
                    Text(text = "02-05-2025 | 03:25 pm", fontSize = 12.sp, color = Color.Gray)
                }
            }

            Spacer(modifier = Modifier.height(38.dp))

            // Info Grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    InfoItem(title = "TNC :", value = "15")
                }
                Box(modifier = Modifier.weight(1f)) {
                    InfoItem(title = "LCT :", value = "00:25 min")
                }
                Box(modifier = Modifier.weight(1f)) {
                    InfoItem(title = "LCR :", value = "05")
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    InfoItem(title = "TCH :", value = "02:55 hrs")
                }
                Box(modifier = Modifier.weight(1f)) {
                    InfoItem(title = "", value = "02/07/25 03:00")
                }
                Box(modifier = Modifier.weight(1f)) {
                    InfoItem(title = "TAR :", value = "08")
                }
            }


            Spacer(modifier = Modifier.height(35.dp))
            // Action Icons Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconBox(
                    iconRes = R.drawable.remark,
                    background = Color(0xFFFFE0B2),
                    onClick = {
                        show.value = true
                        Toast.makeText(context, "Remark Clicked", Toast.LENGTH_SHORT).show()
                    })
                IconBox(iconRes = R.drawable.summry, background = Color(0xFFB2EBF2), onClick = {

                })
                IconBox(iconRes = R.drawable.call, background = Color(0xFFEEEDBA), onClick = {
                    CoroutineScope(Dispatchers.IO).launch {
                        val apiUrl =
                            "https://sales.havendaxa.com/api_clicktocall.php?from=${FromTo.value}&to=${contact.phone}"
                        try {
                            val url = URL(apiUrl)
                            val connection = url.openConnection() as HttpURLConnection
                            connection.requestMethod = "GET"
                            val responseCode = connection.responseCode

                            // Switch to Main thread to show Toast
                            CoroutineScope(Dispatchers.Main).launch {
                                if (responseCode == HttpURLConnection.HTTP_OK) {
                                    Toast.makeText(
                                        context,
                                        "Call triggered successfully",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Calling...",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            }
                            connection.disconnect()
                        } catch (e: Exception) {
                            CoroutineScope(Dispatchers.Main).launch {
                                Toast.makeText(
                                    context,
                                    "Error: ${e.message}",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        }
                    }
                })
                IconBox(iconRes = R.drawable.rec, background = Color(0xFFFFCDD2), onClick = {
//                    navController.navigate("recordings")
                    navController.navigate("recordings/${contact.id}")


                })
                IconBox(iconRes = R.drawable.whatsa, background = Color(0xFFB2EBF2), onClick = {
                    val phoneNumber =
                        contact.phone // Replace with the actual number (with country code)
                    val message =
                        "Hi, I'm contacting you from the Havendaxa!" // Optional pre-filled message
                    val uri = Uri.parse(
                        "https://wa.me/${phoneNumber.removePrefix("+")}?text=${
                            Uri.encode(message)
                        }"
                    )
                    val intent = Intent(Intent.ACTION_VIEW, uri)
                    try {
                        context.startActivity(intent)
                    } catch (e: Exception) {
                        Toast.makeText(context, "App is not installed!", Toast.LENGTH_LONG).show()
                    }
                })
            }

        }
    }
}

@Composable
fun InfoItem(title: String, value: String) {
    Box(
        modifier = Modifier
            .background(Color(0xFFF5F5F5), shape = RoundedCornerShape(8.dp))
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp, horizontal = 2.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (title.isNotEmpty()) {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
            Text(
                text = value,
                fontSize = 12.sp
            )
        }
    }
}

@Composable
fun IconBox(
    @DrawableRes iconRes: Int,
    background: Color,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(50.dp)
            .padding(vertical = 5.dp)
            .background(color = background, shape = RoundedCornerShape(12.dp))
            .clickable { onClick() },  // Click action here
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painter = painterResource(id = iconRes),
            contentDescription = null,
            tint = Color.Unspecified,
            modifier = Modifier.size(24.dp)
        )
    }
}


//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun ContactCard(contact: FlterResponse, index: Int, query: String, navController: NavController) {
//    val FromTo = remember { mutableStateOf("") }
//    val coroutineScope = rememberCoroutineScope()
//    var show = remember { mutableStateOf(false) }
//    val context = LocalContext.current
//    val sharedPreferences = PreferenceManager(context)
//    val sheetState = rememberModalBottomSheetState(
//        skipPartiallyExpanded = false // this ensures full expansion
//    )
//
//    var remarklist = mutableListOf(
//        Remark("abc", "12/12/2024", "10:20PM"),
//        Remark("abc", "12/12/2024", "10:20PM"),
//        Remark("abc", "12/12/2024", "10:20PM"),
//    )
//    Card(
//        shape = RoundedCornerShape(16.dp),
//        elevation = CardDefaults.cardElevation(6.dp),
//        modifier = Modifier.fillMaxWidth(),
//        colors = CardDefaults.cardColors(Color.White)
//    ) {
//
//
//        if (show.value) {
//            RemarkBottomSheetHost(
//                show = show,
//                remarkList = remarklist,
//                onSubmit = { newRemark ->
//                    remarklist.add(newRemark)
//                },
//                contact.id
//            )
//        }
//        LaunchedEffect(Unit) {
//            coroutineScope.launch {
//                FromTo.value = sharedPreferences.getString("contact", "") ?: ""
//            }
//        }
//        Column(modifier = Modifier.padding(16.dp)) {
//            Row(verticalAlignment = Alignment.CenterVertically) {
//                Text(
//                    text = "$index.",
//                    fontWeight = FontWeight.Bold,
//                    modifier = Modifier.width(28.dp),
//                    fontSize = 16.sp
//                )
//                Spacer(modifier = Modifier.width(8.dp))
//                HighlightedText(text = contact.fullname, highlight = query)
//                Spacer(modifier = Modifier.weight(1f))
//                Text(
//                    "✏ Edit",
//                    color = Color(0xFFFF8A00),
//                    fontWeight = FontWeight.SemiBold,
//                    modifier = Modifier.clickable {
//                        val sharepre = PreferenceManager(context)
//                        sharepre.apply {
//                            putString("e_name", contact.fullname)
//                            putString("e_email", contact.email)
//                            putString("e_phone", contact.phone)
//                            putString("e_city", contact.city)
//                            putString("e_id", contact.id)
//                            putString("e_call_status", contact.callstatus)
//                            putString("e_followup_time", contact.followuptime)
//                            putString("e_followup_date", contact.followupdate)
//                        }
//                        navController.navigate("EditEnquiry")
//                    })
//            }
//
//            Spacer(modifier = Modifier.height(8.dp))
//            Row(verticalAlignment = Alignment.CenterVertically) {
//                Icon(
//                    Icons.Default.Phone,
//                    contentDescription = "Phone",
//                    tint = Color(0xFF7F61FF),
//                    modifier = Modifier
//                        .clickable {
//                            CoroutineScope(Dispatchers.IO).launch {
//                                val apiUrl =
//                                    "https://sales.havendaxa.com/api_clicktocall.php?from=${FromTo.value}&to=${contact.phone}"
//                                try {
//                                    val url = URL(apiUrl)
//                                    val connection = url.openConnection() as HttpURLConnection
//                                    connection.requestMethod = "GET"
//                                    val responseCode = connection.responseCode
//
//                                    // Switch to Main thread to show Toast
//                                    CoroutineScope(Dispatchers.Main).launch {
//                                        if (responseCode == HttpURLConnection.HTTP_OK) {
//                                            Toast.makeText(
//                                                context,
//                                                "Call triggered successfully",
//                                                Toast.LENGTH_SHORT
//                                            ).show()
//                                        } else {
//                                            Toast.makeText(
//                                                context,
//                                                "Calling...",
//                                                Toast.LENGTH_SHORT
//                                            ).show()
//                                        }
//                                    }
//                                    connection.disconnect()
//                                } catch (e: Exception) {
//                                    CoroutineScope(Dispatchers.Main).launch {
//                                        Toast.makeText(
//                                            context,
//                                            "Error: ${e.message}",
//                                            Toast.LENGTH_SHORT
//                                        ).show()
//                                    }
//                                }
//                            }
//                        }
//                        .size(18.dp)
//                )
//                Spacer(modifier = Modifier.width(4.dp))
//                HighlightedText(text = contact.phone, highlight = query, color = Color(0xFF7F61FF))
//            }
//            Spacer(modifier = Modifier.height(8.dp))
//            Row(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(vertical = 8.dp, horizontal = 8.dp),
//                horizontalArrangement = Arrangement.SpaceBetween
//            ) {
////                TextItem("City", contact.city, query)
////                TextItem("Call", contact.callstatus, query)
////                TextItem("Follow", contact.followuptime, query)
//            }
//            Spacer(modifier = Modifier.height(12.dp))
//            Row(
//                modifier = Modifier.fillMaxWidth(),
//                horizontalArrangement = Arrangement.SpaceBetween
//            ) {
//                Text("📄 Remark", color = Color(0xFF00BCD4), modifier = Modifier.clickable {
//                    show.value = true
//                })
//                Text("💬 Chat", color = Color(0xFF00C853), modifier = Modifier.clickable {
//                    val phoneNumber =
//                        contact.phone // Replace with the actual number (with country code)
//                    val message =
//                        "Hi, I'm contacting you from the Havendaxa!" // Optional pre-filled message
//                    val uri = Uri.parse(
//                        "https://wa.me/${phoneNumber.removePrefix("+")}?text=${
//                            Uri.encode(message)
//                        }"
//                    )
//                    val intent = Intent(Intent.ACTION_VIEW, uri)
//                    try {
//                        context.startActivity(intent)
//                    } catch (e: Exception) {
//                        Toast.makeText(context, "App is not installed!", Toast.LENGTH_LONG).show()
//                    }
//
//
//                })
//            }
//        }
//    }
//}

//@Composable
//fun Text(label: String, value: String, highlight: String) {
//    Column(
////        modifier = Modifier.weight(1f),
//        verticalArrangement = Arrangement.spacedBy(4.dp)
//    ) {
//        Text(label, fontSize = 12.sp, color = Color.Gray)
//        HighlightedText(text = value, highlight = highlight)
//    }
//}

@Composable
fun HighlightedText(
    text: String, highlight: String, color: Color = Color.Black, modifier: Modifier = Modifier
) {
    if (highlight.isBlank()) {
        Text(
            text = text,
            fontSize = 18.sp,
            fontWeight = FontWeight.Medium,
            color = color,
            modifier = modifier
                .width(130.dp), // Text max width same as parent
            maxLines = Int.MAX_VALUE,
            overflow = TextOverflow.Ellipsis // Long text shows "..." if still overflows
        )
    } else {
        val annotatedString = buildAnnotatedString {
            val regex = Regex("(?i)(${Regex.escape(highlight)})")
            var lastIndex = 0
            for (match in regex.findAll(text)) {
                append(text.substring(lastIndex, match.range.first))
                withStyle(SpanStyle(color = Color.Red, fontWeight = FontWeight.Bold)) {
                    append(match.value)
                }
                lastIndex = match.range.last + 1
            }
            append(text.substring(lastIndex))
        }
        Text(
            text = annotatedString,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = color
        )
    }
}

//data class ContactInfo(
//    val name: String,
//    val phone: String,
//    val interestedCity: String,
//    val callStatus: String,
//    val followUp: String
//)
