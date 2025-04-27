package main.kotlin.com.dev.radziu.services

import com.dev.radziu.managers.eventManager
import main.kotlin.com.dev.radziu.custom.PlayerGainedLevel
import main.kotlin.com.dev.radziu.custom.SkillTree
import main.kotlin.com.dev.radziu.utils.config

var playerStats = PlayerStats()

class PlayerStats {
    var level = config.initLevel
    var neededExp = config.expToLevelUp
    var currentExp = 0

    var skillTree = SkillTree(this)

    var maxEnergy = config.initEnergy
    var energy: Float = config.initEnergy

    var isHungry = true
    var selfStudy = false
    var schoolStudy = false
    var work = false

    fun useEnergy(amount: Float) {
        if (amount <= energy) {
            energy -= amount
        } else {
            throw error("Not enough energy to spend")
        }
    }

    fun refillEnergy(amount: Float) {
        energy += amount
        if (energy > maxEnergy) {
            energy = maxEnergy
        }
    }

    fun fullRefillEnergy() {
        energy = maxEnergy
    }

    fun addExp(amount: Int) {
        currentExp += amount

        while (currentExp >= neededExp) {
            currentExp -= neededExp
            neededExp += neededExp / config.incrementExpToLevelUpDivider

            soundMixer.playLvlUpSound()
            level += 1
            skillTree.skillPoints += 1
            eventManager.emit(PlayerGainedLevel(level))
        }
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "playerStats.isHungry", isHungry.toString())
        saveManager.saveData(fileName, "playerStats.selfStudy", selfStudy.toString())
        saveManager.saveData(fileName, "playerStats.schoolStudy", schoolStudy.toString())
        saveManager.saveData(fileName, "playerStats.work", work.toString())

        saveManager.saveData(fileName, "playerStats.level", level.toString())
        saveManager.saveData(fileName, "playerStats.neededExp", neededExp.toString())
        saveManager.saveData(fileName, "playerStats.currentExp", currentExp.toString())
        saveManager.saveData(fileName, "playerStats.maxEnergy", maxEnergy.toString())
        saveManager.saveData(fileName, "playerStats.energy", energy.toString())
        saveManager.saveData(fileName, "skillTree.skillPoints", skillTree.skillPoints.toString())
        saveManager.saveData(fileName, "skillTree.baseEnergy", skillTree.baseEnergy.toString())
        saveManager.saveData(fileName, "skillTree.workTimeHours", skillTree.workTimeHours.toString())
        saveManager.saveData(fileName, "skillTree.workTimeMinutes", skillTree.workTimeMinutes.toString())
        saveManager.saveData(fileName, "skillTree.workExp", skillTree.workExp.toString())
        saveManager.saveData(fileName, "skillTree.workCash", skillTree.workCash.toString())
        saveManager.saveData(fileName, "skillTree.energyLvl", skillTree.energyLvl.toString())
        saveManager.saveData(fileName, "skillTree.learningLvl", skillTree.learningLvl.toString())
        saveManager.saveData(fileName, "skillTree.programmingLvl", skillTree.programmingLvl.toString())
        saveManager.saveData(fileName, "skillTree.graphicsLvl", skillTree.graphicsLvl.toString())
        saveManager.saveData(fileName, "skillTree.socialSkillsLvl", skillTree.socialSkillsLvl.toString())
        saveManager.saveData(fileName, "skillTree.workLvl", skillTree.workLvl.toString())
    }

    fun load(fileName: String) {
        isHungry = saveManager.loadData(fileName, "playerStats.isHungry") == "true"
        selfStudy = saveManager.loadData(fileName, "playerStats.selfStudy") == "true"
        schoolStudy = saveManager.loadData(fileName, "playerStats.schoolStudy") == "true"
        work = saveManager.loadData(fileName, "playerStats.work") == "true"

        level = saveManager.loadData(fileName, "playerStats.level")?.toInt() ?: 1
        neededExp = saveManager.loadData(fileName, "playerStats.neededExp")?.toInt() ?: 200
        currentExp = saveManager.loadData(fileName, "playerStats.currentExp")?.toInt() ?: 0
        maxEnergy = saveManager.loadData(fileName, "playerStats.maxEnergy")?.toFloat() ?: 100f
        energy = saveManager.loadData(fileName, "playerStats.energy")?.toFloat() ?: 100f
        skillTree.skillPoints = saveManager.loadData(fileName, "skillTree.skillPoints")?.toInt() ?: 0
        skillTree.baseEnergy = saveManager.loadData(fileName, "skillTree.baseEnergy")?.toFloat() ?: 100f
        skillTree.workTimeHours = saveManager.loadData(fileName, "skillTree.workTimeHours")?.toInt() ?: 6
        skillTree.workTimeMinutes = saveManager.loadData(fileName, "skillTree.workTimeMinutes")?.toInt() ?: 0
        skillTree.workExp = saveManager.loadData(fileName, "skillTree.workExp")?.toInt() ?: 0
        skillTree.workCash = saveManager.loadData(fileName, "skillTree.workCash")?.toFloat() ?: 60f
        skillTree.energyLvl = saveManager.loadData(fileName, "skillTree.energyLvl")?.toInt() ?: 0
        skillTree.learningLvl = saveManager.loadData(fileName, "skillTree.learningLvl")?.toInt() ?: 0
        skillTree.programmingLvl = saveManager.loadData(fileName, "skillTree.programmingLvl")?.toInt() ?: 0
        skillTree.graphicsLvl = saveManager.loadData(fileName, "skillTree.graphicsLvl")?.toInt() ?: 0
        skillTree.socialSkillsLvl = saveManager.loadData(fileName, "skillTree.socialSkillsLvl")?.toInt() ?: 0
        skillTree.workLvl = saveManager.loadData(fileName, "skillTree.workLvl")?.toInt() ?: 0
    }
}