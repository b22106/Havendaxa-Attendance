package com.example.havendaxa_attendance.ui.Screen

import android.content.Intent
import android.icu.lang.UCharacter.VerticalOrientation
import android.net.Uri
import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.havendaxa_attendance.R

//@Preview(showBackground = true, name = "SingIn Screen")
@Composable
fun SignIn (navController: NavController) {
    val name = remember { mutableStateOf("") }
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }

    var isNameError = remember { mutableStateOf(false) }
    var emailError = remember { mutableStateOf(false) }
    var passworError = remember { mutableStateOf(false) }
    val passwordVisible = remember { mutableStateOf(false) }
    val context= LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.SpaceBetween
    )
    {
       Column {
        Spacer(modifier = Modifier.height(55.dp))
        Text(
            text = "Create New Account",
            fontSize = 21.sp,
            fontFamily = FontFamily(Font(R.font.raleway_rold))
        )
        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Enter your details to create account",
            fontSize = 14.sp,
            fontFamily = FontFamily(Font(R.font.raleway_semibold)),
            color = Color.Gray
        )
           Spacer(modifier = Modifier.height(25.dp))

           OutlinedTextField(
               value = name.value,
               onValueChange = {
                   name.value = it
                   isNameError.value = false
               },
               label = {Text(text="Name",
                   )},
               trailingIcon = {

               }
               , singleLine = true,
               modifier = Modifier.fillMaxWidth(),
               shape = RoundedCornerShape(15.dp)
           )
           Spacer(modifier = Modifier.height(15.dp))

           OutlinedTextField(
               value = email.value,
               onValueChange = {
                   email.value = it
                   emailError.value = false
               },
               label = {Text(text="Email address",
                   )},
               trailingIcon = {
                   if (email.value.isNotBlank()) {
                       Icon(
                           imageVector = Icons.Default.Check,
                           contentDescription = "Valid",
                           tint = Color.Green
                       )
                   }
               }
               , singleLine = true,
               modifier = Modifier.fillMaxWidth(),
               shape = RoundedCornerShape(15.dp)
           )
           Spacer(modifier = Modifier.height(15.dp))

           OutlinedTextField(
               value = password.value,
               onValueChange = {
                   password.value = it
                   passworError.value = false
               },
               label = {Text(text="Password",
                   )},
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
               }
               , singleLine = true,
               modifier = Modifier.fillMaxWidth(),
               shape = RoundedCornerShape(15.dp)
           )
            Spacer(modifier = Modifier.height(30.dp))
           Button(
               onClick = {
               if (email.value.isNotEmpty() && validationemail(
                       email,
                       password
                   ) && Patterns.EMAIL_ADDRESS.matcher(email.value.toString()).matches()
               )
                   emailError.value = false
               else {
                   emailError.value = true
                   Toast.makeText(context, "Enter valid email", Toast.LENGTH_LONG).show()
               }
              },
               modifier = Modifier
               .fillMaxWidth()
               .height(60.dp),
               shape = RoundedCornerShape(12.dp),
               colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF126A8B), contentColor = Color.White)
           )
           {
               Text(text = "Sign Up", fontSize = 16.sp)
           }
           Spacer(modifier = Modifier.height(13.dp))
         Row (modifier = Modifier
             .fillMaxWidth(),
             horizontalArrangement = Arrangement.Center){
             Text(text ="Already have account?",
                  fontSize = 14.sp,
                 fontFamily = FontFamily(Font(R.font.raleway_semibold)),
                 color = Color.Black,
                 )
              Spacer(modifier = Modifier.width(9.dp))
             Text(text="Login Now",
                 color = Color.Green,
                 fontFamily = FontFamily(Font(R.font.raleway_rold)),
                 modifier = Modifier.clickable{
                     navController.navigate("home"){
                         popUpTo("signin") { inclusive = true }
                     }
                 }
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