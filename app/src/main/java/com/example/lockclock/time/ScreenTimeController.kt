package com.example.lockclock.time

import java.time.LocalTime
import java.time.format.DateTimeFormatter

class ScreenTimeController {
    fun currentTimeText(showSeconds: Boolean): String {
        val pattern = if (showSeconds) "HH:mm:ss" else "HH:mm"
        return LocalTime.now().format(DateTimeFormatter.ofPattern(pattern))
    }
}
