package com.example.havendaxa_attendance.Navigation

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.havendaxa_attendance.ui.Screen.AttendanceHomeScreen
import com.example.havendaxa_attendance.ui.Screen.ChangePassword
import com.example.havendaxa_attendance.ui.Screen.Checkin
import com.example.havendaxa_attendance.ui.Screen.ConfirmationCode
import com.example.havendaxa_attendance.ui.Screen.ForgotPassword
import com.example.havendaxa_attendance.ui.Screen.LoginField
import com.example.havendaxa_attendance.ui.Screen.LoginScreen
import com.example.havendaxa_attendance.ui.Screen.SalarySleepLetter
import com.example.havendaxa_attendance.ui.Screen.SignIn
import com.example.havendaxa_attendance.ui.Screen.ViewEnquiey

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onNavigateToHome = {
                    navController.navigate("home") {
                    }
                },
                onNavigateToSignIn = {
                    navController.navigate("signin")
                }

            )

        }
        composable("home") {
            LoginField(navController = navController) // your home content
        }

        composable("signin") {
            SignIn(navController = navController)
            // create this screen below
        }
        composable("forget") {
            ForgotPassword(navController = navController)
        }
        composable("confirm") {
            ConfirmationCode(navController = navController)
        }
        composable("changepassword") {
            ChangePassword()
        }
        composable("home_screen")
        {
            MainScreen()
        }
//        composable("check in"){
//            Checkin()
//        }
    }
}


