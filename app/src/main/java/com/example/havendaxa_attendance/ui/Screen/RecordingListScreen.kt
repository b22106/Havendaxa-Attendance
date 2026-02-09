package com.example.havendaxa_attendance.ui.Screen

import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.havendaxa_attendance.ViewModel.RecordingListViewModel

@Composable
fun RecordingListScreen(leadId: String, navController: NavController) {
    val viewModel: RecordingListViewModel = viewModel()
    val recordings by viewModel.recordings.collectAsState()

    LaunchedEffect(leadId) {
        viewModel.getRecordings(leadId) // ✅ Lead ID
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        if (recordings.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("No recordings found")
            }
        } else {
            LazyColumn(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(recordings) { rec ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 10.dp, horizontal = 6.dp),
                        elevation = CardDefaults.cardElevation(8.dp),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(
                                    Brush.verticalGradient(
                                        colors = listOf(
                                            MaterialTheme.colorScheme.surface,
                                            MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.3f)
                                        )
                                    )
                                )
                                .padding(16.dp)
                        ) {

                            // 🔹 Header (Lead Id)
                            Text(
                                text = "📂 Lead #${rec.leadid}",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            )

                            Spacer(Modifier.height(12.dp))

                            // 🔹 Caller Info
                            InfoRo("👤 Caller", "${rec.caller_name} (${rec.caller_number})")
                            InfoRo("📞 To", "${rec.destination_name} (${rec.destination_number})")
                            InfoRo("📅 Date", "${rec.entrydate}  ⏰ ${rec.entrytime}")
                            InfoRo("⏱ Duration", "${rec.talkDuration} sec")
                            InfoRo("🆔 Employee ID", rec.empid)

                            Spacer(Modifier.height(16.dp))

                            // 🔹 Recording Button
                            if (rec.recording.isNotEmpty()) {
                                Button(
                                    onClick = {
                                        navController.navigate(
                                            "player/${leadId}"
                                        )
                                    },
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary
                                    )
                                ) {
                                    Text("▶ Play Recording", fontWeight = FontWeight.Bold)
                                }
                            } else {
                                Text(
                                    "❌ No Recording Available",
                                    color = MaterialTheme.colorScheme.error,
                                    modifier = Modifier.fillMaxWidth(),
                                    textAlign = TextAlign.Center,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = FontWeight.SemiBold
                                    )
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun InfoRo(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium.copy(
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.secondary
            ),
            modifier = Modifier.width(110.dp) // fixed width for labels
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}