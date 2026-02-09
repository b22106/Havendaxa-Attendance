package com.example.havendaxa_attendance.ui.Screen

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.repeatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.havendaxa_attendance.R
import kotlinx.coroutines.delay
import kotlin.math.roundToInt

@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true, name = "Confirmation code")
@Composable
fun ConfirmationCode(navController: NavController) {
    var code1 by remember { mutableStateOf("") }
    var code2 by remember { mutableStateOf("") }
    var code3 by remember { mutableStateOf("") }
    var code4 by remember { mutableStateOf("") }
    var timer by remember { mutableStateOf(40) }

    val focus1 = remember { FocusRequester() }
    val focus2 = remember { FocusRequester() }
    val focus3 = remember { FocusRequester() }
    val focus4 = remember { FocusRequester() }
    var errorMessage by remember { mutableStateOf("") }
    var shouldShake by remember { mutableStateOf(false) }

    var context= LocalContext.current

    // Countdown Timer
    LaunchedEffect(key1 = timer) {
        if (timer > 0) {
            delay(1000)
            timer--
        }
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween

    ) {
        Column( horizontalAlignment = Alignment.CenterHorizontally){

        Text(
            text = "Confirmation Code",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF126A8B),
            fontFamily = FontFamily(Font(R.font.raleway_rold)),
            modifier = Modifier.padding(top = 40.dp, bottom = 24.dp)
        )
         Spacer(modifier = Modifier.height(30.dp))
        Text(
            text = "Confirm Your Code",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth().padding(start = 14.dp)
            ,
            fontFamily = FontFamily(Font(R.font.raleway_rold))
        )
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = "Enter the verification code sent to\nbittu@havendaxa.com",
            fontSize = 14.sp,
            color = Color.Gray,
            modifier = Modifier.fillMaxWidth()
                .padding(start = 14.dp)

        )

        Spacer(modifier = Modifier.height(24.dp))

            Row(
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                OtpTextField(
                    value = code1,
                    onValueChange = { code1 = it
                                    errorMessage=""},
                    focusRequester = focus1,
                    nextFocusRequester = focus2,
                    error=errorMessage
                )
                OtpTextField(
                    value = code2,
                    onValueChange = { code2 = it
                        errorMessage=""
                                    },
                    focusRequester = focus2,
                    nextFocusRequester = focus3,
                    previousFocusRequester = focus1,
                    error=errorMessage

                )
                OtpTextField(
                    value = code3,
                    onValueChange = { code3 = it
                        errorMessage="" },
                    focusRequester = focus3,
                    nextFocusRequester = focus4,
                    previousFocusRequester = focus2,
                    error=errorMessage
                )
                OtpTextField(
                    value = code4,
                    onValueChange = { code4 = it
                        errorMessage=""},
                    focusRequester = focus4,
                    previousFocusRequester = focus3,
                    error=errorMessage
                )
            }
            if (errorMessage.isNotEmpty()) {
                Text(
                    text = errorMessage,
                    color = Color.Red,
                    fontSize = 15.sp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp, start = 10.dp)
                )

            }

            Spacer(modifier = Modifier.height(32.dp))

        Button(
            onClick = {
                if (code1.isNotEmpty()&& code2.isNotEmpty() && code3.isNotEmpty() && code4.isNotEmpty())
                {
                    navController.navigate("changepassword")
                    errorMessage=""
                    shouldShake=false

                }
                else{
                    errorMessage="incorrect OTP"
                    shouldShake=true
                    val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
                    vibrator.vibrate(
                        VibrationEffect.createOneShot(300, VibrationEffect.DEFAULT_AMPLITUDE)
                    )
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF126A8B)),
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp).padding(horizontal = 10.dp)
            , shape = RoundedCornerShape(12.dp)
        ) {
            Text(text = "Confirm", color = Color.White, fontSize = 16.sp)
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            buildAnnotatedString {
                append("Resending Code in ")
                withStyle(style = SpanStyle(color = Color(0xFF126A8B))) {
                    append("$timer secs. ")
                }
                withStyle(style = SpanStyle(fontWeight = FontWeight.Bold)) {
                    append("Resend Now")
                }
            },
            fontSize = 14.sp
        )


        }

        Text(
            text = "www.havendaxa.com",
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .padding(bottom = 26.dp)
                .clickable {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.havendaxa.com"))
                    context.startActivity(intent)
                },
            color = Color(0xFF126A8B),
            fontSize = 14.sp,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OtpTextField(
    value: String,
    onValueChange: (String) -> Unit,
    focusRequester: FocusRequester,
    nextFocusRequester: FocusRequester? = null,
    previousFocusRequester: FocusRequester? = null,
    error:String
) {
    TextField(
        value = value,
        onValueChange = {
            if (it.length <= 1) {
                onValueChange(it)

                // Auto move to next field if digit is entered
                if (it.length == 1) {
                    nextFocusRequester?.requestFocus()
                } else if (it.isEmpty()) {
                    previousFocusRequester?.requestFocus()
                }
            }

        },
        modifier = Modifier
            .width(60.dp)
            .height(60.dp)
            .focusRequester(focusRequester)
            .clip(RoundedCornerShape(8.dp))
            .border(1.dp, if (error.isNotEmpty())Color.Red else Color.Gray, RoundedCornerShape(8.dp)),
        singleLine = true,
        textStyle = LocalTextStyle.current.copy(
            textAlign = TextAlign.Center,
            fontSize = 24.sp,
            color = Color(0xFF126A8B),
            fontFamily = FontFamily(Font(R.font.raleway_extrabold))
        ),
        colors = TextFieldDefaults.textFieldColors(
            containerColor = Color.White,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent
        ),
        keyboardOptions = KeyboardOptions.Default.copy(keyboardType = KeyboardType.Number),

    )
}
@Composable
fun Modifier.shake(shouldShake: Boolean): Modifier {
    val offsetX = remember { Animatable(0f) }

    LaunchedEffect(shouldShake) {
        if (shouldShake) {
            offsetX.animateTo(
                targetValue = 0f,
                animationSpec = repeatable(
                    iterations = 3,
                    animation = tween(durationMillis = 50, easing = LinearEasing),
                    repeatMode = RepeatMode.Reverse
                ),
                initialVelocity = 2000f
            )
        }
    }

    return this.offset { IntOffset(offsetX.value.roundToInt(), 0) }
}
