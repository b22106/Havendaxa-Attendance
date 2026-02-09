package com.example.havendaxa_attendance.ui.Screen

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.havendaxa_attendance.R

//@Preview(showBackground = true, name ="Login Screen Preview" )
@Composable
fun LoginScreen(onNavigateToHome: () -> Unit,onNavigateToSignIn:()->Unit) {
    val context = LocalContext.current

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        // 🔹 Background Image (top half)
        Image(
            painter = painterResource(id = R.drawable.splash_at),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.7f)

            , // Only top 50%
            contentScale = ContentScale.Fit
            )

        // 🔹 Whole layout content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 32.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // 🔸 Logo (over background)
            Spacer(modifier = Modifier.height(30.dp)) // Adjust this spacing as needed
            Image(
                painter = painterResource(id = R.drawable.havendaxa),
                contentDescription = "Logo",
                modifier = Modifier
                    .height(130.dp)
            )

            // 🔸 Center Buttons
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Button(
                    onClick = {onNavigateToHome() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF126A8B))
                ) {
                    Text(text = "Login", fontSize = 16.sp, color = Color.White)
                }

                Spacer(modifier = Modifier.height(16.dp))

                Button(
                    onClick = {
                   onNavigateToSignIn() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF126A8B))
                ) {
                    Text(text = "Sign Up", fontSize = 16.sp, color = Color.White)
                }
            }

            // 🔸 Bottom URL
            Text(
                text = "www.havendaxa.com",
                fontSize = 14.sp,
                color = Color(0xFF126A8B),
                modifier = Modifier
                    .padding(bottom = 24.dp)
                    .clickable {
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.havendaxa.com"))
                        context.startActivity(intent)
                    }
            )
        }

    }
}

