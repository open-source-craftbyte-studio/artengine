package main.kotlin.com.dev.radziu.services

import kotlin.concurrent.fixedRateTimer

var timeManager: TimeManager = TimeManager()

class TimeManager {
    private var timer: java.util.Timer? = null

    var hour: Int = 0
    var minute: Int = 0
    var day: Int = 1
    var month: Int = 1
    var year: Int = 2024

    private val daysInMonth = listOf(31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31)
    private val daysOfWeek = listOf(
        i18n.t("days.0"),
        i18n.t("days.1"),
        i18n.t("days.2"),
        i18n.t("days.3"),
        i18n.t("days.4"),
        i18n.t("days.5"),
        i18n.t("days.6"),
    )

    fun getTime(): String {
        return String.format("%02d:%02d", hour, minute)
    }

    fun getDate(): String {
        return String.format("%04d-%02d-%02d", year, month, day)
    }

    fun startTimeLoop() {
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
            advanceDate()
        }

        hour = newHours
        minute = newMinutes
    }

    fun skipTime(skipHour: Int, skipMinutes: Int) {
        var newHour = skipHour + hour
        var newMinutes = skipMinutes + minute

        newHour += newMinutes / 60
        newMinutes %= 60

        hour = advanceDays(newHour)
        minute = newMinutes
    }

    fun advanceDays(hoursToAdvance: Int): Int {
        var currentHours = hoursToAdvance

        while (currentHours >= 24) {
            advanceDate()
            currentHours -= 24
        }

        return currentHours
    }

    fun advanceDate() {
        val maxDays = if (isLeapYear(year) && month == 2) 29 else daysInMonth[month - 1]

        day++
        if (day > maxDays) {
            day = 1
            month++
        }
        if (month > 12) {
            month = 1
            year++
        }
    }

    private fun isLeapYear(year: Int): Boolean {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)
    }

    fun getDayOfWeek(): String {
        val referenceYear = 2024
        val referenceMonth = 1
        val referenceDay = 1

        val daysSinceReference = calculateDaysSince(referenceYear, referenceMonth, referenceDay, year, month, day)
        return daysOfWeek[daysSinceReference % 7]
    }

    fun getDayOfWeekInt(): Int {
        // 2024-01-01 is a Monday
        val referenceYear = 2024
        val referenceMonth = 1
        val referenceDay = 1

        val daysSinceReference = calculateDaysSince(referenceYear, referenceMonth, referenceDay, year, month, day)
        return daysSinceReference % 7
    }

    fun calculateDaysSince(
        refYear: Int,
        refMonth: Int,
        refDay: Int,
        curYear: Int,
        curMonth: Int,
        curDay: Int
    ): Int {
        var totalDays = 0

        for (y in refYear until curYear) {
            totalDays += if (isLeapYear(y)) 366 else 365
        }

        for (y in curYear until refYear) {
            totalDays -= if (isLeapYear(y)) 366 else 365
        }

        totalDays += (1 until curMonth).sumOf { month ->
            if (month == 2 && isLeapYear(curYear)) 29 else daysInMonth[month - 1]
        }

        totalDays -= (1 until refMonth).sumOf { month ->
            if (month == 2 && isLeapYear(refYear)) 29 else daysInMonth[month - 1]
        }

        totalDays += curDay - refDay

        return totalDays
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "timeManger.hour", "$hour")
        saveManager.saveData(fileName, "timeManger.minute", "$minute")
        saveManager.saveData(fileName, "timeManger.day", "$day")
        saveManager.saveData(fileName, "timeManger.month", "$month")
        saveManager.saveData(fileName, "timeManger.year", "$year")
    }

    fun load(fileName: String) {
        hour = saveManager.loadData(fileName, "timeManger.hour")?.toInt() ?: 0
        minute = saveManager.loadData(fileName, "timeManger.minute")?.toInt() ?: 0
        day = saveManager.loadData(fileName, "timeManger.day")?.toInt() ?: 1
        month = saveManager.loadData(fileName, "timeManger.month")?.toInt() ?: 1
        year = saveManager.loadData(fileName, "timeManger.year")?.toInt() ?: 2024
    }
}