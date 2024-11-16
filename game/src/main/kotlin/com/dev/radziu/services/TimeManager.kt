package main.kotlin.com.dev.radziu.services

import kotlin.concurrent.fixedRateTimer

var timeManager: TimeManager = TimeManager()

class TimeManager {
    private var hour: Int = 0
    private var minute: Int = 0
    private var timer: java.util.Timer? = null

    fun getTime(): String {
        return String.format("%02d:%02d", hour, minute)
    }

    fun startTimeLoop(currentTime :Float) {
        hour = currentTime.toInt()
        minute = ((currentTime - hour) * 100).toInt()

        if (timer != null) return

        timer = fixedRateTimer("TimeLoop", initialDelay = 0, period = 1000) {
            updateTime()
        }
    }

    fun stopTimeLoop() {
        timer?.cancel()
        timer = null
    }

    private fun updateTime() {
        var newMinutes = minute + 1
        var newHours = hour

        if (newMinutes >= 60) {
            newMinutes = 0
            newHours += 1
        }

        if (newHours >= 24) {
            newHours = 0
        }

        hour = newHours
        minute = newMinutes
    }
}