package com.example.havendaxa_attendance.Navigation
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.havendaxa_attendance.ui.Screen.AddEnquirey
import com.example.havendaxa_attendance.ui.Screen.AdvanceAmount
import com.example.havendaxa_attendance.ui.Screen.ApplyLeave
import com.example.havendaxa_attendance.ui.Screen.Attendance
import com.example.havendaxa_attendance.ui.Screen.AttendanceHomeScreen
import com.example.havendaxa_attendance.ui.Screen.BottomNavigationBar
import com.example.havendaxa_attendance.ui.Screen.ChangePassword
import com.example.havendaxa_attendance.ui.Screen.CheckOut
import com.example.havendaxa_attendance.ui.Screen.Checkin
import com.example.havendaxa_attendance.ui.Screen.ExpenseAmount
import com.example.havendaxa_attendance.ui.Screen.ExpensesMainScreen
import com.example.havendaxa_attendance.ui.Screen.Leave
import com.example.havendaxa_attendance.ui.Screen.LoginField
import com.example.havendaxa_attendance.ui.Screen.Operation
import com.example.havendaxa_attendance.ui.Screen.PlayerScreen
import com.example.havendaxa_attendance.ui.Screen.RecordingListScreen
import com.example.havendaxa_attendance.ui.Screen.SalarySleepLetter
import com.example.havendaxa_attendance.ui.Screen.SalarySlipFolder
import com.example.havendaxa_attendance.ui.Screen.SalarySlipPdf
import com.example.havendaxa_attendance.ui.Screen.SalesDashboardPreview
import com.example.havendaxa_attendance.ui.Screen.ScheduleMeetingScreen
import com.example.havendaxa_attendance.ui.Screen.SettingPage
import com.example.havendaxa_attendance.ui.Screen.TakeBreak
import com.example.havendaxa_attendance.ui.Screen.TransferScreen
import com.example.havendaxa_attendance.ui.Screen.UpdateInquiryForm
import com.example.havendaxa_attendance.ui.Screen.ViewEnquiey

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun MainScreen()
 {

    val navController = rememberNavController()
    val context = LocalContext.current
    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController)
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("Home") {
                AttendanceHomeScreen(
                    navController = navController
                )
            }
            composable("Attendance") {
                Attendance()
            }
            composable("Leave") {
                Leave()
            }
            composable("Salary Slip") {
//                SalalrySleep()
                SalarySlipFolder(navController)
//                SalarySleep(modifier = Modifier.padding(innerPadding))
            }
            composable("Sales") {
//                SalalrySleep()
                // SalesDashBoard(navController)
                SalesDashboardPreview(navController)

//                SalarySleep(modifier = Modifier.padding(innerPadding))
            }
            composable("check in") {
                Checkin(navController = navController)
            }
            composable("break time") {
                TakeBreak()
            }
            composable("check out") {
                CheckOut()
            }
            composable("Apply Leave") {
                ApplyLeave()
            }
            composable("salary sleep pdf/{year}") { backStackEntry ->
                val year = backStackEntry.arguments?.getString("year")
                SalarySlipPdf(year, navController)

            }
            composable("salary slip letter") {
                SalarySleepLetter()
            }
            composable("dashboard") {
//                SalesDashbordSC(navController)
                SalesDashboardPreview(navController)
            }
            composable("ViewEnquiry/{status}") { backStackEntry ->
                val status = backStackEntry.arguments?.getString("status")
                ViewEnquiey(navController, status)
//                AddEnquirey()
//                UpdateInquiryForm()
            }
            composable("EditEnquiry") {
                UpdateInquiryForm()
            }
            composable("AddEnquiry") {
                AddEnquirey(navController)
            }
            composable("Setting") {
                SettingPage(navController)
            }
            composable("change password") {
                ChangePassword()
            }
            composable("Login Out") {
                LoginField(navController)

            }
            composable("Schedule Meeting") {
                ScheduleMeetingScreen()
            }
            composable("Expenses") {
                ExpensesMainScreen(navController)
            }

            composable("Advance Amount") {
                AdvanceAmount(navController)
            }
            composable("Expense Amount") {
                ExpenseAmount(navController)
            }
            composable("Transfer Amount") {
                TransferScreen(navController)
            }
            composable("Operation") {
                Operation(navController)
            }
//            composable("recordings") {
//                RecordingListScreen()
//            }
            composable("recordings/{leadId}") { backStackEntry ->
                val leadId = backStackEntry.arguments?.getString("leadId") ?: ""
                RecordingListScreen(leadId,navController)
            }
//            composable("player/{leadId}") { backStackEntry ->
//                val leadId = backStackEntry.arguments?.getString("leadId") ?: ""
//                PlayerScreen(leadId, Uri.decode(url))
//            }
            composable("player/{leadId}") { backStackEntry ->
                val leadId = backStackEntry.arguments?.getString("leadId") ?: ""
                PlayerScreen(leadId)
            }
        }

    }
}


