package com.example.lockclock.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lockclock.time.ScreenTimeController
import kotlinx.coroutines.delay

@Composable
fun ClockScreen(
    isScreenOn: Boolean,
    controller: ScreenTimeController = remember { ScreenTimeController() }
) {
    var showSeconds by remember { mutableStateOf(true) }
    var timeText by remember { mutableStateOf(controller.currentTimeText(true)) }

    LaunchedEffect(isScreenOn, showSeconds) {
        while (isScreenOn) {
            timeText = controller.currentTimeText(showSeconds)
            delay(if (showSeconds) 1000L else 15000L)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = timeText,
            color = Color.White,
            fontSize = 64.sp,
            style = MaterialTheme.typography.displayLarge
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(onClick = { showSeconds = !showSeconds }) {
            Text(if (showSeconds) "إخفاء الثواني" else "إظهار الثواني")
        }
    }
}
