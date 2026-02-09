package com.example.havendaxa_attendance.ui.Screen

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.InsertChart
import androidx.compose.material.icons.filled.MeetingRoom
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.vector.ImageVector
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

//@Preview(showBackground = true)
@Composable
fun SalesDashBoard(navController: NavController) {
    var folder = listOf(
        salesContainer("Dash Board", Icons.Default.Dashboard),
        salesContainer("Create Sales Inquiry", Icons.Default.InsertChart),
        salesContainer("Sales Inquiry List", Icons.Default.InsertChart),
        salesContainer("Schedule Meeting", Icons.Default.MeetingRoom),
        //salesContainer("Setting", Icons.Default.Settings),
//        salesContainer("Dash Board", Icons.Default.Dashboard)
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(180.dp)
            .background(Color(0xFF01567C))
            .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))

    ) {

    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
    )
    {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Sales",
                color = Color.White,
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.raleway_rold))
            )
            Surface(
                shape = CircleShape,
                color = Color.LightGray,
                modifier = Modifier
                    .size(36.dp)

            ) {
                Icon(
                    painter = painterResource(R.drawable.havendaxa),
                    contentDescription = "profile",
                    modifier = Modifier.padding(8.dp)
                )
            }

        }
        Spacer(modifier = Modifier.height(60.dp))

        Surface(
            shape = RoundedCornerShape(24.dp),
            shadowElevation = 10.dp,
            modifier = Modifier.size(420.dp)


        ) {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.padding(20.dp),

                verticalArrangement = Arrangement.spacedBy(20.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                items(folder) { kunal ->
                    FolderItemm(kunal, navController)
                }
            }

        }
    }
}

@Composable
fun FolderItemm(folder: salesContainer, navController: NavController) {
    val context = LocalContext.current

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .clickable {

                when (folder.name) {
                    "Dash Board" -> {
                        navController.navigate("dashboard")
                    }
                    "Create Sales Inquiry" -> {
                        val removesharep = PreferenceManager(context)
                        removesharep.apply {
                            remove("e_name")
                            remove("e_email")
                            remove("e_phone")
                            remove("e_city")
                            remove("e_id")
                            remove("e_call_status")
                            remove("e_followup_time")
                            remove("e_followup_date")

                        }
                        navController.navigate("AddEnquiry")
                    }

                    "Sales Inquiry List" -> {
                        navController.navigate("ViewEnquiry/Interested")
                    }

                    "Schedule Meeting" -> {


                    }

                }
            }
            .padding(10.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier.size(140.dp),
            shadowElevation = 10.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp),
                verticalArrangement = Arrangement.SpaceBetween,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Icon at the top
                Image(
                    imageVector = folder.icon,
                    contentDescription = "Folder Icon",
                    modifier = Modifier.size(80.dp),
                    colorFilter = ColorFilter.tint(Color(0xFF01567C))

                )

                // Text at the bottom
                Text(
                    text = folder.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Normal,
                    color = Color(0xFF01567C),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

data class salesContainer(
    val name: String,
    var icon: ImageVector
)