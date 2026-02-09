package com.example.havendaxa_attendance.ui.Screen
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.SharePrefrence.PreferenceManager


data class YearFolder(
    val year: String,
    val enabled: Boolean
)

@Preview(showBackground = true)
@Composable
fun SalarySlipFolder(navController: NavController) {
    val context = LocalContext.current
    var sharedPreferences = PreferenceManager(context)
    val folders = listOf(
        YearFolder("Year 2024", true),
        YearFolder("Year 2025", true),
        YearFolder("Year 2026", false),
        // You can add more years dynamically
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        // Top Bar
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Salary Slip",
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                color = Color.Black,
                fontFamily = FontFamily(Font(R.font.raleway_rold))
            )
            Surface(
                shape = CircleShape,
                color = Color.LightGray,
                modifier = Modifier.size(36.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.havendaxa),
                    contentDescription = "Profile",
                    tint = Color.Black,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Card with Folders
        // Card with Folders
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = Color.White,
            shadowElevation = 8.dp, // You can adjust this to make the shadow more or less prominent
            modifier = Modifier.fillMaxSize()
        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.padding(24.dp),
                verticalArrangement = Arrangement.spacedBy(32.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                items(folders) { folder ->
                    FolderItem(folder, sharedPreferences, navController)
                }
            }
        }


    }
}
@Composable
fun FolderItem(
    folder: YearFolder,
    sharedPreferences: PreferenceManager,
    navController: NavController
) {
    val folderColor = if (folder.enabled) Color(0xFF64B5F6) else Color(0xFFBBDEFB)
     var  context= LocalContext.current
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable {
                Toast.makeText(context,"clicked",Toast.LENGTH_SHORT).show()
                navController.navigate("salary sleep pdf/${folder.year.replace("Year","").trim()}")
                // Handle folder click

            }
    ) {
//        Surface(
//            shape = RoundedCornerShape(8.dp),
//            color = folderColor,
//            modifier = Modifier.size(80.dp)
//        ) {
            Image(
                painter = painterResource(id = R.drawable.folder),
                contentDescription = "Folder Icon",
                modifier = Modifier.padding(16.dp)
            )
//        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = folder.year,
            fontSize = 14.sp,
            fontWeight = if (folder.enabled) FontWeight.Normal else FontWeight.Light,
            color = if (folder.enabled) Color.Black else Color.Gray,
            textAlign = TextAlign.Center
        )
    }
}
