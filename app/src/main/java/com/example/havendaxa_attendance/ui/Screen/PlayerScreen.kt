package com.example.havendaxa_attendance.ui.Screen

import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.SentimentSatisfied
import androidx.compose.material.icons.filled.TextSnippet
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.havendaxa_attendance.ViewModel.RecordingViewModel
import com.example.havendaxa_attendance.audio.AudioPlayer

@Composable
fun PlayerScreen(leadId: String) {
    val viewModel: RecordingViewModel = viewModel()
    val recording by viewModel.recording.observeAsState()
    val scrollState = rememberScrollState()
    LaunchedEffect(Unit) {
        viewModel.fetchRecording(leadId)
    }
    Surface(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
            .padding(16.dp)
    ) {
        if (recording == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize()
                    .verticalScroll(scrollState),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Mic,
                                contentDescription = "Audio",
                                tint = Color(0xFF1E88E5)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Audio Recording", fontSize = 18.sp, color = Color(0xFF1E88E5))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        AudioPlayer(recording!!.audioUrl)
                    }
                }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.TextSnippet,
                                contentDescription = "Text",
                                tint = Color(0xFF43A047)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Transcribed Text", fontSize = 18.sp, color = Color(0xFF43A047))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(recording!!.text, fontSize = 16.sp, color = Color.Black)
                    }
                }
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    elevation = CardDefaults.cardElevation(8.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.SentimentSatisfied,
                                contentDescription = "Sentiment",
                                tint = Color(0xFFFFA000)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Sentiment Analysis", fontSize = 18.sp, color = Color(0xFFFFA000))
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            "Result: ${recording!!.sentiment.type}",
                            fontSize = 16.sp,
                            color = Color.Black
                        )

                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            "Reason: ${recording!!.sentiment.message}",
                            fontSize = 14.sp,
                            color = Color.Gray
                        )
                    }
                }
            }
        }
    }
}

