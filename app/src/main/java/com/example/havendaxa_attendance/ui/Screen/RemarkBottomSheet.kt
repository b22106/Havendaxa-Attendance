package com.example.havendaxa_attendance.ui.Screen

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.havendaxa_attendance.R
import com.example.havendaxa_attendance.UiState.AddRemarksUiState
import com.example.havendaxa_attendance.UiState.RemarkUiState
import com.example.havendaxa_attendance.ViewModel.AddRemarksViewModel
import com.example.havendaxa_attendance.ViewModel.RemarkDataViewModel
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.launch

@Preview(showBackground = true)
@Composable
fun RemarkBottomSheet(
    remarksList: List<Remark>,
    onSubmit: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var newRemark by remember { mutableStateOf("") }

    Column(
        modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Update Remarks",
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f, false)
        ) {
            itemsIndexed(remarksList) { index, remark ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(text = "${index + 1}.", modifier = Modifier.width(32.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = remark.comment)
                        Text(
                            text = "${remark.date} - ${remark.time}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.Gray
                        )
                    }
                }
                Divider()
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = newRemark,
            onValueChange = { newRemark = it },
            label = { Text("Lead Remarks / Comments") },
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                if (newRemark.isNotBlank()) onSubmit(newRemark)
                newRemark = ""
            },
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Text("Submit")
        }
    }
}
data class Remark(
    val comment: String,
    val date: String,
    val time: String
)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RemarkBottomSheetHost(
    show: MutableState<Boolean>,
    remarkList: List<Remark>,
    onSubmit: (Remark) -> Unit,
    id: String
) {
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = true
    )
    val scope = rememberCoroutineScope()

    if (show.value) {
        ModalBottomSheet(
            onDismissRequest = { show.value = false },
            sheetState = sheetState,
            modifier = Modifier.imePadding()
                , containerColor = Color.White
        ) {
            RemarkBottomSheetContent(
                remarksList = remarkList,
                onSubmit = { remark ->
//                    onSubmit(remark)
//                    scope.launch {
//                        sheetState.hide()
//                    }.invokeOnCompletion {
//                        show.value = false
//                    }
                },
                id,scope,
                sheetState,
                show
            )
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
 fun RemarkBottomSheetContent(
    remarksList: List<Remark>,
    onSubmit: (Remark) -> Unit,
    id: String,
    scope: CoroutineScope,
    sheetState: SheetState,
    show: MutableState<Boolean>,
) {
    var input by remember { mutableStateOf("") }
    var isStart by remember{ mutableStateOf(false) }
    val keyboard = LocalSoftwareKeyboardController.current
    val viewmodel:AddRemarksViewModel= viewModel()
    val state by viewmodel.remarksState.collectAsState()
    val context= LocalContext.current
    Log.d("id>>>>", "RemarkBottomSheetContent: $id")
    val viewModell:RemarkDataViewModel= viewModel()
    val state1 by viewModell.uiState.collectAsState()

    LaunchedEffect (Unit){
        viewModell.fetchRemarks(id)
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentHeight()  // this ensures it only takes needed height
            .padding(16.dp)
    ) {
        Text("Lead Remarks", style = MaterialTheme.typography.titleLarge)
        when (state1) {
            is RemarkUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .background(Color.Transparent),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = Color(0xFF01567C)
                    )
                }
            }
            is RemarkUiState.Success -> {
                val data = (state1 as RemarkUiState.Success).data
                // Show your remarks in LazyColumn
                if (data.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 350.dp)  // limit height to avoid going full screen
                    ) {
                        items(data) { data ->
                            Column(modifier = Modifier.padding(vertical = 6.dp)) {
                                data.comment?.let { Text(text = it, fontFamily = FontFamily(Font(R.font.raleway_extrabold))) }
                                Row(horizontalArrangement = Arrangement.SpaceBetween) {
                                    data.entrydate?.let { Text(it, fontSize = 12.sp, color = Color.Gray, fontFamily = FontFamily(Font(R.font.raleway_rold))) }
                                    Spacer(modifier = Modifier.width(5.dp))
                                    data.entrytime?.let { Text(it, fontSize = 12.sp, color = Color.Gray,fontFamily = FontFamily(Font(R.font.raleway_rold))) }
                                }
                                Divider(modifier = Modifier.padding(vertical = 6.dp))
                            }
                        }
                    }
                }

            }
            is RemarkUiState.Error -> {
                Text("Error: ${(state as RemarkUiState.Error).message}")
            }
            RemarkUiState.Idle -> { /* Initial state, optional */ }
        }

        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            placeholder = { Text("Add remark...") },
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp), // adjust height as needed
            maxLines = 5,
            singleLine = false,
            keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Done)
        )

        Spacer(modifier = Modifier.height(18.dp))

        Button(
            onClick = {
                if (input.isNotBlank()) {
                    viewmodel.addRemarks(leadId =id, remarks = input )
                    isStart=true
                    onSubmit(Remark(input, "Today", "Now"))
                    input = ""
                    keyboard?.hide()

                }
            },
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .fillMaxWidth(0.7f)
                .width(44.dp),
            colors = ButtonDefaults.buttonColors(Color(0xFF005B7F))
        ) {
            Text("Submit")
        }
        Spacer(modifier = Modifier.height(18.dp))
    }

    if (isStart) {
        when (state) {
            is AddRemarksUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(100.dp)
                        .background(Color.Transparent),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = Color(0xFF01567C)
                    )
                }
            }

            is AddRemarksUiState.Success -> {
                val response = (state as AddRemarksUiState.Success).response
                Log.d("Success>>>>>>>>>>>>: ","${response.status}")
                LaunchedEffect(Unit) {
                    Toast.makeText(context, "Remark Added Successfully", Toast.LENGTH_LONG).show()
                    isStart = false
                    scope.launch {
                        sheetState.hide()
                        show.value = false
                    }
                }
            }

            is AddRemarksUiState.Error -> {
                val message = (state as AddRemarksUiState.Error).message
                Log.d("Error>>>>>>>>>>:", "$message")
                LaunchedEffect(Unit) {
                    Toast.makeText(context, "Error to Add Remark", Toast.LENGTH_LONG).show()
                    isStart = false
                    scope.launch {
                        sheetState.hide()
                        show.value = false
                    }
                }
            }

            AddRemarksUiState.Idle -> isStart = false
        }
    }

}




