package com.example.havendaxa_attendance.ui.Screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.paint
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.test.espresso.core.internal.deps.dagger.internal.ComponentDefinitionType
import com.example.havendaxa_attendance.R


@Preview(showBackground = true)
@Composable
fun SalarySleepLetter() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text(
            text = "Salary Slip February 2025",
            style = MaterialTheme.typography.titleLarge,
            fontWeight = FontWeight.Bold,
            color = Color.Black,
            fontFamily = FontFamily(Font(R.font.raleway_rold)),
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Main container with image background
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 400.dp)
        ) {
            // Background Image
            Image(
                painter = painterResource(id = R.drawable.png_back), // Your drawable
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize()
            )

            // Foreground content
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Top Right Logo
                Box(
                    modifier = Modifier.fillMaxWidth(),
                    contentAlignment = Alignment.TopEnd
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.havendaxa),
                        contentDescription = "Logo",
                        modifier = Modifier.size(80.dp),
                       contentScale = ContentScale.Fit

                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                InfoRow(label = "Employee Id", value = "kunal@havendaxa001")
                InfoRow(label = "Employee Name", value = "kunal kumar")
                InfoRow(label = "Designation", value = "Graphic Designer")
                InfoRow(label = "Department", value = "Information Technology")
                InfoRow(label = "Date of Joining", value = "20th May 2023")
                InfoRow(label = "UAN", value = "-")
                InfoRow(label = "PF No.", value = "-")
                InfoRow(label = "ESI No.", value = "-")
                InfoRow(label = "Bank", value = "IDFC First Bank")
                InfoRow(label = "Account No.", value = "12345678901253")

                Spacer(modifier = Modifier.height(16.dp))

                InfoRow(label = "Gross Wages", value = "₹15000")
                InfoRow(label = "Working Days", value = "30")
                InfoRow(label = "Leaves", value = "0")
                InfoRow(label = "Paid Leaves", value = "0")

                Spacer(modifier = Modifier.height(24.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp), // or any height to center vertically
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Earnings",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.Black
                    )
                }

            }

        }
        Spacer(modifier = Modifier.height(20.dp))
        SalarySlipPageTwo()
    }
}
@Composable
fun SalarySlipPageTwo() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 400.dp)
    ) {
        // Background Image
        Image(
            painter = painterResource(id = R.drawable.png_back), // Your drawable
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = Modifier.matchParentSize()
        )

        // Foreground Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Logo Top Right
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.TopEnd
            ) {
                Image(
                    painter = painterResource(id = R.drawable.havendaxa),
                    contentDescription = "Logo",
                    modifier = Modifier.size(60.dp)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Earnings Section
            Column {
                InfoRow(label = "Basic", value = "₹7500")
                InfoRow(label = "HRA", value = "₹3000")
                InfoRow(label = "Conveyance Allowance", value = "₹1600")
                InfoRow(label = "Medical Allowance", value = "₹1250")
                InfoRow(label = "Other Allowance", value = "₹1650")

                Spacer(modifier = Modifier.height(8.dp))

                InfoRow(
                    label = "Total Earnings",
                    value = "₹15000/-",
                    bold = true
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Deductions Section
            Text(
                text = "Deductions",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column {
                InfoRow(label = "EPF", value = "₹900")
                InfoRow(label = "ESI", value = "₹113")
                InfoRow(label = "Professional Tax", value = "₹0")

                Spacer(modifier = Modifier.height(8.dp))

                InfoRow(
                    label = "Total Deductions",
                    value = "₹1013/-",
                    bold = true
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "Net Salary : ₹13,988/-",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Sign & Stamp",
                style = MaterialTheme.typography.bodySmall,
                color = Color.Black,
                modifier = Modifier.align(Alignment.End)
            )
        }
    }
}

@Composable
fun InfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Black,
            fontFamily = FontFamily(Font(R.font.raleway_rold)),
            modifier = Modifier.weight(1f)
        )
        Text(
            text = ":",
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Black,
            modifier = Modifier.padding(horizontal = 8.dp)
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.Black,
            modifier = Modifier.weight(1f)
        )
    }
}
@Composable
fun InfoRow(label: String, value: String, bold: Boolean = false) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            fontFamily = FontFamily(Font(R.font.raleway_rold)),
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            color = Color.Black
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            color = Color.Black
        )
    }
}
