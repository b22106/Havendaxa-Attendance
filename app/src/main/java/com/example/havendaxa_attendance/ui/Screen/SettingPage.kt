package com.example.havendaxa_attendance.ui.Screen

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Whatsapp
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import androidx.compose.material.AlertDialog
import androidx.compose.material.TextButton
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.res.painterResource

import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingPage(navController: NavController) {
    val context = LocalContext.current
    val sharedPreferences = remember { PreferenceManager(context) }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    var showLogoutDialog by remember { mutableStateOf(false) }
    var showChangePasswordDialog by remember { mutableStateOf(false) }


    val name = sharedPreferences.getString("name", "No Name")
    val empid = sharedPreferences.getString("empid", "No Emp ID")
    val department = sharedPreferences.getString("department", "No Department")
    val contact = sharedPreferences.getString("contact", "No Contact")


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        Text(
            text = "Profile",
            fontFamily = FontFamily(Font(R.font.poppins_bold)),
            fontSize = 22.sp,
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(vertical = 16.dp)
        )

        SettingsCard(
            title = "Personal Information",
            subtitle = "here is your details",
            items = listOf(
                SettingsItem(Icons.Default.Person, "Name", name),
                SettingsItem(Icons.Default.Phone, "Contact Number", contact),
                SettingsItem(Icons.Default.Email, "Emp Id", empid)
            )
        )

        Spacer(modifier = Modifier.height(20.dp))
//
        SettingsCard(
            title = "Security",
            subtitle = "here is your details",
            items = listOf(
                SettingsItem(Icons.Default.Lock, "Change Your Password") {
                    showChangePasswordDialog = true
                },
                SettingsItem(Icons.Default.Logout, "Log Out", onClick = {
                    showLogoutDialog = true
                })


            )
        )
        if (showChangePasswordDialog) {
            var currentPassword by remember { mutableStateOf("") }
            var newPassword by remember { mutableStateOf("") }
            var confirmPassword by remember { mutableStateOf("") }
            var passwordMismatch by remember { mutableStateOf(false) }

            AlertDialog(
                onDismissRequest = { showChangePasswordDialog = false },
                containerColor = Color(0xFFF4ECFF), // light lavender/purple
                shape = RoundedCornerShape(24.dp),
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            painter = painterResource(id = R.drawable.logo),
                            contentDescription = "Change Password Icon",
                            modifier = Modifier.size(24.dp),
                            tint = Color.Unspecified
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Change Password",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        )
                    }
                },
                text = {
                    Column(
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // TextField Style
                        val textFieldColors = TextFieldDefaults.textFieldColors(
                            containerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent,
                            disabledIndicatorColor = Color.Transparent
                        )

                        TextField(
                            value = currentPassword,
                            onValueChange = { currentPassword = it },
                            placeholder = { Text("Current Password") },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            colors = textFieldColors,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        TextField(
                            value = newPassword,
                            onValueChange = { newPassword = it },
                            placeholder = { Text("New Password") },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            colors = textFieldColors,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        TextField(
                            value = confirmPassword,
                            onValueChange = {
                                confirmPassword = it
                                passwordMismatch = newPassword != it
                            },
                            placeholder = { Text("Confirm Password") },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            isError = passwordMismatch,
                            colors = textFieldColors,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth()
                        )

                        if (passwordMismatch) {
                            Text(
                                text = "Passwords do not match",
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                },
                confirmButton = {
                    Row(
                        horizontalArrangement = Arrangement.End,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        TextButton(onClick = {
                            showChangePasswordDialog = false
                        }) {
                            Text("Cancel", color = Color(0xFF6A1B9A)) // Purple
                        }

                        Spacer(modifier = Modifier.width(8.dp))

                        TextButton(onClick = {
                            if (newPassword == confirmPassword && currentPassword.isNotBlank()) {
                                showChangePasswordDialog = false
                                sharedPreferences.clearAll()
                                navController.navigate("change password")
                            } else {
                                passwordMismatch = true
                            }
                        }) {
                            Text("Change", color = Color(0xFF6A1B9A)) // Purple
                        }
                    }
                },
                modifier = Modifier.padding(16.dp)
            )
        }



        if (showLogoutDialog) {
            AlertDialog(
                onDismissRequest = { showLogoutDialog = false },
                title = { Text("Log Out") },
                text = { Text("Are you sure you want to log out?") },
                confirmButton = {
                    TextButton(onClick = {
                        showLogoutDialog = false
                        sharedPreferences.clearAll()
                        navController.navigate("login") {
                            popUpTo(0) { inclusive = true }
                        }
                    }) {
                        Text("Yes")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showLogoutDialog = false }) {
                        Text("No")
                    }
                }
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        SaleSection()
        Spacer(modifier = Modifier.height(20.dp))

        SettingsCard(
            title = "",
            subtitle = "",
        )


    }
}

@Composable
fun SaleSection() {
    val salesPeople = listOf(
        SalesPerson("Akhilesh Sharma", "9876543210", "Founder"),
        SalesPerson("Priyanka Sharma", "9123456789", "Co-Founder"),
        SalesPerson("Sukrati R Ambol", "9123456789", "CFO"),
        SalesPerson("Anant Gaur", "9123456789", "CTO"),
        SalesPerson("Gaurav Rawat", "9123456789", "Legal Advisor"),
        SalesPerson("Ashish Chaudhary", "9123456789", "Acquisition"),
        SalesPerson("Tanuj Gupta", "9123456789", "Digital Marketing"),
        SalesPerson("Roshan Thakur", "9123456789", "Sales Head")
    )

    var expanded by remember { mutableStateOf(false) }
    val rotationAngle by animateFloatAsState(if (expanded) 180f else 0f, label = "expansionAngle")
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            // This offset pulls it up over the image slightly
            .background(
                color = Color.White,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(12.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = !expanded },
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Our Team",
                    fontWeight = FontWeight.Medium,
                    fontSize = 18.sp, fontFamily = FontFamily(Font(R.font.poppins_bold)),
                    modifier = Modifier.weight(1f)
                )
                Icon(
                    imageVector = Icons.Default.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    modifier = Modifier.rotate(rotationAngle)
                )
            }

            if (expanded) {
                Spacer(modifier = Modifier.height(20.dp))
                salesPeople.forEach { person ->
                    SalesPersonItem(person)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}


data class SalesPerson(
    val name: String,
    val phone: String,
    val designation: String
)

@SuppressLint("SuspiciousIndentation")
@Composable
fun SalesPersonItem(person: SalesPerson) {
    val context = LocalContext.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            .background(
                color = Color(0xFFF5F5F5),
                shape = RoundedCornerShape(20.dp)
            )
            .padding(20.dp), // outer padding inside background
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f), // takes all horizontal space left
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = person.name,
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.raleway_semibold))
            )

            Text(
                text = person.designation,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }

        // Action Icons aligned to right
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Icon(
                imageVector = Icons.Filled.Call,
                contentDescription = "Call",
                modifier = Modifier
                    .size(24.dp)
                    .clickable {
                        val uri = Uri.parse("tel:${person.phone}")
                        val intent = Intent(Intent.ACTION_DIAL, uri)
                        context.startActivity(intent)
                    },
                tint = Color(0xFF0FB049)
            )

            Icon(
                imageVector = Icons.Default.Whatsapp,
                contentDescription = "WhatsApp",
                modifier = Modifier
                    .size(24.dp)
                    .clickable {
                        val uri = Uri.parse("https://wa.me/${person.phone}")
                        val intent = Intent(Intent.ACTION_VIEW, uri)
                        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                        context.startActivity(intent)
                    },
                tint = Color(0xFF0FB049)
            )
        }
    }
}


data class SettingsItem(
    val icon: ImageVector,
    val title: String,
    val value: String? = "",
    val onClick: (() -> Unit)? = null

)

@Composable
fun SettingsCard(title: String, subtitle: String, items: List<SettingsItem>) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            // This offset pulls it up over the image slightly
            .background(
                color = Color.White,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(12.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = title,
                fontSize = 18.sp,
                fontFamily = FontFamily(Font(R.font.poppins_bold)),
            )
            Text(text = subtitle, color = Color.Gray, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(20.dp))

            items.forEach { item ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { item.onClick?.invoke() }
                        .padding(vertical = 6.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(Color.White)
                        .border(
                            width = 1.dp,
                            color = Color(0xFFE0E0E0),
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(12.dp)
                ) {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = null,
                        tint = Color(0xFF01567C),
                        modifier = Modifier.size(24.dp)
                    )

                    Spacer(modifier = Modifier.width(20.dp))

                    Column {
                        Text(text = item.title, fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
                        if (item.value?.isNotEmpty() == true) {
                            item.value?.let {
                                Text(
                                    text = it,
                                    fontSize = 14.sp,
                                    color = Color.DarkGray
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsCard(title: String, subtitle: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp)
            // This offset pulls it up over the image slightly
            .background(
                color = Color.White,
                shape = RoundedCornerShape(20.dp)
            )
            .padding(12.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Company Policy",
                fontSize = 18.sp,
                fontFamily = FontFamily(Font(R.font.poppins_bold)),
            )
            Spacer(modifier = Modifier.height(5.dp))

            Text(text = "here is your details", color = Color.Gray, fontSize = 14.sp)
            Spacer(modifier = Modifier.height(20.dp))

            Text(
                text = "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Sed ornare tempor tellus, ut mattis turpis malesuada a. Vestibulum metus urna, lobortis pellentesque maximus non, tempor quis nulla. Quisque ut sem diam. Nam urna nisi, dictum nec gravida sit amet, sagittis non leo. Mauris vel laoreet tellus. Duis sit amet luctus nulla. In vitae nisi nec leo placerat dignissim vitae at nulla. Nulla ullamcorper vel leo a pretium. Praesent nec leo in augue egestas fermentum. Donec molestie tellus in ullamcorper euismod.\n" +
                        "\n" +
                        "Fusce cursus ornare convallis. In fringilla placerat facilisis. In ac nibh diam. Ut semper turpis in metus lacinia blandit. Morbi eu leo consectetur, mollis tortor id, auctor neque. Nulla vel orci ac nunc rutrum dictum. Fusce sagittis, ex sed pellentesque sodales, enim dui pharetra nulla, at porta nibh ante vel mi. Aliquam quis metus condimentum dolor fringilla tincidunt eu vitae ex. Vivamus fringilla pretium felis, accumsan rutrum felis luctus non.",
                color = Color.Gray,
                fontSize = 12.sp
            )
            Spacer(modifier = Modifier.height(20.dp))

        }
    }
}








