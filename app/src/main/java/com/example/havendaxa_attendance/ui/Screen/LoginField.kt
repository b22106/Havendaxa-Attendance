package com.example.havendaxa_attendance.ui.Screen

// Required imports
import android.content.Intent
import android.net.Uri
import android.util.Log
import android.util.Patterns
import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.UiState.ForgotPasswordUiState
import com.example.havendaxa_attendance.ViewModel.ForgotPasswordViewNodel
import com.example.havendaxa_attendance.ViewModel.LoginViewModel
import java.util.regex.Pattern
import kotlin.math.log
// Replace with your actual package name

@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true, name = "SignUp Screen")
@Composable
fun LoginField(navController: NavController) {
    val viewModel: LoginViewModel = viewModel()
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val passwordVisible = remember { mutableStateOf(false) }
    var iserror = remember { mutableStateOf(false) }
    var loginerror = remember { mutableStateOf(false) }
    val context = LocalContext.current
    val loginResponse by viewModel.loginState.collectAsState()
    var isLoginDone by remember { mutableStateOf(false) }
    val sharedPreferences = PreferenceManager(context)
    var isLoading by remember {
        mutableStateOf(
            false
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    )
    {
        Column {
            Spacer(modifier = Modifier.height(100.dp))

            Text(
                text = "Login Account",
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.raleway_extrabold)),
                fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp)

            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Enter your details to login account",
                fontSize = 14.sp,
                fontFamily = FontFamily(Font(R.font.raleway_semibold)),
                color = Color.Gray, modifier = Modifier.padding(horizontal = 8.dp)
            )

            Spacer(modifier = Modifier.height(25.dp))

            // Email field
            OutlinedTextField(
                value = email.value,
                onValueChange = {
                    email.value = it
                    iserror.value = false
                },
                label = {
                    Text(
                        "Email Address", fontFamily = FontFamily(Font(R.font.raleway_medium))
                    )
                },
                trailingIcon = {
                    if (email.value.isNotBlank()) {
                        Image(
                            painter = painterResource(R.drawable.check),
                            contentDescription = "Valid",Modifier.size(20.dp))
                    }
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                shape = RoundedCornerShape(15.dp),
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Email
                ),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    errorBorderColor = if (iserror.value) Color.Red else Color.Gray,
                    unfocusedBorderColor = if (iserror.value) Color.Red else Color.Gray,
                    focusedBorderColor = if (iserror.value) Color.Red else Color(0xFF126A8B),
                )
            )
            if (iserror.value) {
                Text(
                    text = "Please enter Email Address",
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }
            if (loginerror.value) {
                Text(
                    text = "Please enter Correct Email Address & Password",
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))

            // Password field
            OutlinedTextField(
                value = password.value,
                onValueChange = {
                    password.value = it
                    iserror.value = false
                    loginerror.value = false
                },
                label = { Text("Password") },
                trailingIcon = {
                    IconButton(onClick = {
                        passwordVisible.value = !passwordVisible.value
                    }) {
                        Icon(
                            imageVector = if (passwordVisible.value)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,
                            contentDescription = "Toggle password"
                        )
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(15.dp),
                visualTransformation = if (passwordVisible.value)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    errorBorderColor = if (iserror.value) Color.Red else Color.Gray,
                    unfocusedBorderColor = if (iserror.value) Color.Red else Color.Gray,
                    focusedBorderColor = if (iserror.value) Color.Red else Color(0xFF126A8B),
                )
            )

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "Forgot Password?",
                color = Color(0xFF126A8B),
                fontSize = 13.sp,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(horizontal = 8.dp)
                    .clickable {
                         navController.navigate("forget")
                    },
                fontFamily = FontFamily(Font(R.font.raleway_semibold))
            )

            Spacer(modifier = Modifier.height(40.dp))
            val sharepref = PreferenceManager(context)
            Button(
                onClick = {
                    if (email.value.isNotEmpty() && password.value.isNotEmpty()) {
                        iserror.value = false
                        loginerror.value = false
                        viewModel.login(email.value.trim(), password.value.trim())
                        isLoading = true
                        sharepref.putBoolean("isLogin", true)
                    } else {
                        iserror.value = true
                        Toast.makeText(
                            context,
                            "Please enter valid email and password",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp)
                    .height(60.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF126A8B),
                    contentColor = Color.White
                )
//                        colors = ButtonDefaults.buttonColors(
//                    backgroundColor = Color(0xFF0B5B7D),
//                    contentColor = Color.White
//                )

            ) {
                Text(text = "Login", fontSize = 16.sp)
            }

        }

        Text(
            text = "www.havendaxa.com",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 26.dp)
                .clickable {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.havendaxa.com"))
                    context.startActivity(intent)
                },
            color = Color(0xFF126A8B),
            fontSize = 14.sp,
        )
    }
    if (isLoading) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.3f)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(color = Color.White)
        }
    }
    val trigger by viewModel.loginTrigger.collectAsState()

    LaunchedEffect(trigger) {
        loginResponse?.let {
            if (it.status == "success") {
                isLoginDone = true
                sharedPreferences.apply {
                    putString("name", "${it.name}")
                    putString("empid", "${it.empid}")
                    putString("department", "${it.department}")
                    putString("contact", "${it.contact}")

                }
                isLoading = false
                navController.navigate("home_screen")
                Toast.makeText(context, "Welcome ${it.name}", Toast.LENGTH_SHORT).show()
            } else {
                isLoginDone = false
                loginerror.value = true
                isLoading = false
                Toast.makeText(context, "Login failed", Toast.LENGTH_SHORT).show()
                Log.d("LoginError", it.toString())
            }
        }
    }
    BackHandler {
        isLoginDone = false // Reset the flag when the user goes back to the login screen
         navController.navigate("login_screen") { popUpTo("home_screen") }
    }
}

fun validationemail(email: MutableState<String>, password: MutableState<String>): Boolean {
    if (email.value.contains("@") && email.value.contains("havendaxa"))
        return true
    return false
}
