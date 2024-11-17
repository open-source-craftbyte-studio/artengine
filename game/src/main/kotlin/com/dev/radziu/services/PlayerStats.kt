package main.kotlin.com.dev.radziu.services

import com.dev.radziu.managers.eventManager
import main.kotlin.com.dev.radziu.custom.PlayerGainedLevel
import main.kotlin.com.dev.radziu.custom.SkillTree

val playerStats: PlayerStats = PlayerStats()

class PlayerStats {
    var level = 1
    var neededExp = 200
    var currentExp = 0

    var skillTree = SkillTree(this)

    var maxEnergy = 100f
    var energy: Float = 100f
        private set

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
        if (currentExp >= neededExp) {
            currentExp -= neededExp
            neededExp = neededExp + (neededExp / 3)

            level += 1
            skillTree.skillPoints += 1
            eventManager.emit(PlayerGainedLevel(level))
        }
    }
}