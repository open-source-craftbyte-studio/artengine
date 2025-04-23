package main.kotlin.com.dev.radziu.custom

import main.kotlin.com.dev.radziu.services.PlayerStats
import main.kotlin.com.dev.radziu.utils.config

class SkillTree(private val stats: PlayerStats) {
    var skillPoints = config.initSkillPoints

    var baseEnergy = config.initEnergy
    var workTimeHours = config.initWorkTime
    var workTimeMinutes = config.initWorkMinutes
    var workCash = config.initWorkCash
    var workExp = config.initWorkExp

    var energyLvl = 0
    var learningLvl = 0
    var programmingLvl = 0
    var graphicsLvl = 0
    var gameDesignLvl = 0
    var socialSkillsLvl = 0
    var workLvl = 0

    fun levelUpEnergy() {
        if (skillPoints >= 1) {
            skillPoints--
            energyLvl++

            stats.maxEnergy = baseEnergy + (energyLvl * config.incrementEnergyMultiplayer)
        } else {
            throw error("Not enough skill points")
        }
    }

    fun levelUpLearning() {
        if (skillPoints >= 1) {
            skillPoints--
            learningLvl++
        } else {
            throw error("Not enough skill points")
        }
    }

    fun levelUpProgramming() {
        if (skillPoints >= 1) {
            skillPoints--
            programmingLvl++
        } else {
            throw error("Not enough skill points")
        }
    }

    fun levelUpGraphics() {
        if (skillPoints >= 1) {
            skillPoints--
            graphicsLvl++
        } else {
            throw error("Not enough skill points")
        }
    }

    fun levelUpGameDesign() {
        if (skillPoints >= 1) {
            skillPoints--
            gameDesignLvl++
        } else {
            throw error("Not enough skill points")
        }
    }

    fun levelUpWork() {
        if (skillPoints >= 1) {
            skillPoints--
            workLvl++

            workCash += config.initWorkCashMultiplayer * workLvl
            workExp += config.initWorkExpMultiplayer * workLvl

            val minutesInHour = 60
            val totalMinutes = workTimeHours * minutesInHour + workTimeMinutes
            val reducedMinutes = (totalMinutes * config.initWorkTimeMultiplayer).toInt()
            workTimeHours = reducedMinutes / minutesInHour
            workTimeMinutes = reducedMinutes % minutesInHour
        } else {
            throw error("Not enough skill points")
        }
    }
}