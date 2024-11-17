package main.kotlin.com.dev.radziu.custom

import main.kotlin.com.dev.radziu.services.PlayerStats

class SkillTree(val stats: PlayerStats) {
    var skillPoints = 0

    var energyCapacity = 0
    var baseEnergy = 100f

    fun levelUpEnergyCapacity() {
        if (skillPoints >= 1) {
            skillPoints--
            energyCapacity++

            stats.maxEnergy = baseEnergy + (energyCapacity * 20)
        } else {
            throw error("Not enough skill points")
        }
    }
}