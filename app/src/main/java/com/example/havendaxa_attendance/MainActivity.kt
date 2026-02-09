package com.example.havendaxa_attendance

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.havendaxa_attendance.Navigation.AppNavigation
import com.example.havendaxa_attendance.Navigation.MainScreen
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager
import com.example.havendaxa_attendance.ui.theme.Havendaxa_AttendanceTheme

class MainActivity : ComponentActivity() {
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val sharedPreferences=PreferenceManager(this)
            if (sharedPreferences.getBoolean("isLogin")) {
                MainScreen()
            }
            else{
                AppNavigation()

            }
        }
    }
}
    @Composable
    fun Greeting(name: String, modifier: Modifier = Modifier) {
        Text(
            text = "Hello $name!",
            modifier = modifier
        )
    }

    @Preview(showBackground = true)
    @Composable
    fun GreetingPreview() {
        Havendaxa_AttendanceTheme {
            Greeting("Android")
        }
    }
