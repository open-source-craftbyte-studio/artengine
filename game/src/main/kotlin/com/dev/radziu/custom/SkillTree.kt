package main.kotlin.com.dev.radziu.custom

import main.kotlin.com.dev.radziu.services.PlayerStats

class SkillTree(private val stats: PlayerStats) {
    var skillPoints = 50

    var baseEnergy = 100f
    var workTimeHours = 6
    var workTimeMinutes = 0
    var workExp = 0
    var workCash = 60f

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

            stats.maxEnergy = baseEnergy + (energyLvl * 20)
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

    fun levelUpSocialSkills() {
        if (skillPoints >= 1) {
            skillPoints--
            socialSkillsLvl++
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

            workCash += 10 * workLvl
            workExp += 10 * workLvl

            val totalMinutes = workTimeHours * 60 + workTimeMinutes
            val reducedMinutes = (totalMinutes * 0.99).toInt()
            workTimeHours = reducedMinutes / 60
            workTimeMinutes = reducedMinutes % 60
        } else {
            throw error("Not enough skill points")
        }
    }
}