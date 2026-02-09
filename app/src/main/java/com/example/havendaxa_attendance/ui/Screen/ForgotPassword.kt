package com.example.havendaxa_attendance.ui.Screen

import android.content.Intent
import android.net.Uri
import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.UiState.ForgotPasswordUiState
import com.example.havendaxa_attendance.ViewModel.ForgotPasswordViewNodel


@OptIn(ExperimentalMaterial3Api::class)
@Preview(showBackground = true)
@Composable
fun ForgotPassword(navController: NavController) {
    val email= remember { mutableStateOf("") }
    var iserror= remember { mutableStateOf(false) }
    var isStart by remember { mutableStateOf(false) }
    var context= LocalContext.current

    val viemodel: ForgotPasswordViewNodel = viewModel()
    val state = viemodel.responseState.value

    if (isStart) {
        when (state) {
            is ForgotPasswordUiState.Idle -> {
                // Show input UI
                Toast.makeText(context, "Check your internet connection", Toast.LENGTH_LONG)
                    .show()
            }

            is ForgotPasswordUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.3f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = Color.White
                    )
                }
            }

            is ForgotPasswordUiState.Success -> {
                Text("Password reset link sent: ${state.data.message}")
                Toast.makeText(context, "Password sent via WhatsApp", Toast.LENGTH_LONG).show()
                navController.popBackStack()

            }

            is ForgotPasswordUiState.Error -> {
                Text("Error: ${state.message}", color = Color.Red)
            }
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween

    ) {
        Column {
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "Forgot Password", modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 22.sp,
                color = Color(0xFF126A8B),
                fontFamily = FontFamily(Font(R.font.raleway_rold))
            )
            Spacer(modifier = Modifier.fillMaxHeight(0.1f))

            Text(
                text = "Enter Your Employee ID",
                color = Color.Black,
                fontFamily = FontFamily(Font(R.font.raleway_rold)),
                fontSize = 18.sp
            )
            Spacer(modifier = Modifier.fillMaxHeight(0.005f))
            Text(text="Please enter your Employee ID. we will send new password to your whatsapp.",
                 color = Color.Gray,
                 modifier = Modifier.fillMaxWidth(0.8f),
                fontSize = 12.sp,
                fontFamily = FontFamily(Font(R.font.raleway_medium))
                )
           Spacer(modifier = Modifier.fillMaxHeight(0.03f))

            OutlinedTextField(
                value = email.value,
                onValueChange = {
                    email.value = it
                    iserror.value=false
                },
                label = { Text("Employee ID") },
                trailingIcon = {
                    if (email.value.isNotBlank()) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Valid",
                            tint = Color.Green
                        )
                    }
                },
                shape = RoundedCornerShape(15.dp),
                singleLine = true,
                modifier = Modifier.fillMaxWidth(),
                keyboardOptions = KeyboardOptions.Default.copy(
                    keyboardType = KeyboardType.Email
                ),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    errorBorderColor = if (iserror.value)Color.Red else Color.Gray,
                    unfocusedBorderColor = if (iserror.value) Color.Red else Color(0xFF126A8B),
                    focusedBorderColor = if (iserror.value) Color.Red else Color(0xFF126A8B),
                )
            )
            if (iserror.value) {
                Text(
                    text = "Please enter Employee ID",
                    color = Color.Red,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                )
            }
            Spacer(modifier = Modifier.fillMaxHeight(0.07f))
            val sharePref=PreferenceManager(context)
            Button(
                onClick = {
                    if (email.value.isNotEmpty()
                    ) {
                        viemodel.forgotPassword(sharePref.getString("empid").toString())
                        isStart=true
                        iserror.value = false
                    } else {
                        iserror.value = true
                        Toast.makeText(context, "Enter Employee ID", Toast.LENGTH_LONG).show()
                    }

                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(60.dp)
                    .padding(horizontal = 10.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF126A8B),
                    contentColor = Color.White
                ),

                ){
                Text(text = "Send",
                      fontSize = 17.sp
                     )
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
}