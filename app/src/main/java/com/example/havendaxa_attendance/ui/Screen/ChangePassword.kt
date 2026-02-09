package com.example.havendaxa_attendance.ui.Screen

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Space
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.havendaxa_attendance.R


@OptIn(ExperimentalMaterial3Api::class)
@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true)
@Composable
fun ChangePassword() {
    var password = remember { mutableStateOf("") }
    var cnfpassword = remember { mutableStateOf("") }
    var passworerror = remember { mutableStateOf(false) }
    var cnfpassworerror = remember { mutableStateOf("") }
    var errormessage = remember { mutableStateOf("") }
    val passwordVisible = remember { mutableStateOf(false) }
    val cnfpasswordVisible = remember { mutableStateOf(false) }
    var shouldShake= remember { mutableStateOf(false) }
     var context= LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween

    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {

            Text(
                text = "Confirmation Code",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF126A8B),
                fontFamily = FontFamily(Font(R.font.raleway_rold)),
                modifier = Modifier.padding(top = 40.dp, bottom = 24.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "Create Your New Password",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp),
                fontFamily = FontFamily(Font(R.font.raleway_rold))
            )
            Spacer(modifier = Modifier.height(7.dp))
            Text(
                text = "Your new password must different from previously \nused passwords",
                fontSize = 14.sp,
                color = Color.Gray,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 8.dp)

            )
       Spacer(modifier = Modifier.height(18.dp))
            OutlinedTextField(
                value = password.value,
                onValueChange = { password.value = it
                                 errormessage.value=""
                },
                label = {
                    Text(
                        text = "New Password",
                        modifier = Modifier.padding(start = 15.dp),
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.raleway_regular)),
                        fontSize = 14.sp
                    )
                },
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
                modifier = Modifier.fillMaxWidth(),
               colors = TextFieldDefaults.outlinedTextFieldColors(
                   errorBorderColor = if (errormessage.value.isNotEmpty())Color.Red else Color.Gray,
                   unfocusedBorderColor = if (errormessage.value.isNotEmpty()) Color.Red else Color(0xFF126A8B),
                   focusedBorderColor = if (errormessage.value.isNotEmpty()) Color.Red else Color(0xFF126A8B),
                   )
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = cnfpassword.value,
                onValueChange = { cnfpassword.value = it
                                  errormessage.value=""
                                },
                label = {
                    Text(
                        text = "Confirm New Password",
                        modifier = Modifier.padding(start = 15.dp),
                        color = Color.Gray,
                        fontFamily = FontFamily(Font(R.font.raleway_regular)),
                        fontSize = 14.sp
                    )
                },
                trailingIcon = {
                    IconButton(onClick = {
                        cnfpasswordVisible.value = !cnfpasswordVisible.value
                    }) {
                        Icon(
                            imageVector = if (cnfpasswordVisible.value)
                                Icons.Default.Visibility
                            else
                                Icons.Default.VisibilityOff,
                            contentDescription = "Toggle password"
                        )
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(15.dp),
                visualTransformation = if (cnfpasswordVisible.value)
                    VisualTransformation.None
                else
                    PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth(),
                colors = TextFieldDefaults.outlinedTextFieldColors(
                    errorBorderColor = if (errormessage.value.isNotEmpty())Color.Red else Color.Gray,
                    unfocusedBorderColor = if (errormessage.value.isNotEmpty()) Color.Red else Color(0xFF126A8B),
                    focusedBorderColor = if (errormessage.value.isNotEmpty()) Color.Red else Color(0xFF126A8B),
                )
            )

            if (errormessage.value.isNotEmpty())
            {
                Spacer(modifier = Modifier.height(12.dp))
                Text(text = errormessage.value,
                    color = Color.Red,
                    fontFamily = FontFamily(Font(R.font.raleway_rold)),
                    fontSize = 11.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 8.dp)
                )
            }
            Spacer(modifier = Modifier.height(30.dp))
            Button(
                onClick = {
                    if (password.value.toString()!=cnfpassword.value.toString())
                    {
                        errormessage.value="Password and confirm password is not match"
                        shouldShake.value=true
                        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
                        vibrator.vibrate(
                            VibrationEffect.createOneShot(300, VibrationEffect.DEFAULT_AMPLITUDE)
                        )
                    }
                    else if(password.value.length<8 && cnfpassword.value.length<8 )
                    {
                        errormessage.value="Must be minimum 8 characters "
                        shouldShake.value=true
                        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
                        vibrator.vibrate(
                            VibrationEffect.createOneShot(300, VibrationEffect.DEFAULT_AMPLITUDE)
                        )
                    }
                    else{
                        errormessage.value=""
                        shouldShake.value=false
                        Toast.makeText(context,"Password change successful",Toast.LENGTH_LONG).show()
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF126A8B)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(55.dp)
                    .padding(horizontal = 10.dp)
                , shape = RoundedCornerShape(12.dp)
            ) {
                Text(text = "Confirm", color = Color.White, fontSize = 16.sp)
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