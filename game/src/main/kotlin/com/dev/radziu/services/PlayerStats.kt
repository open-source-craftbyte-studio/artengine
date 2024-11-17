package main.kotlin.com.dev.radziu.services

var playerStats: PlayerStats = PlayerStats()

class PlayerStats {
    var level = 1
    var neededExp = 200
    var currentExp = 0

    private var maxEnergy = 100f
    var energy: Float = 100f
        private set

    var cash: Float = 100f
        private set

    var monsterPower: Float = 10f
    var monsters: Int = 0
        private set

    fun refillEnergy(amount: Float) {
        energy += amount
        if (energy > maxEnergy) {
            energy = maxEnergy
        }
    }

    fun useEnergy(amount: Float) {
        if (amount <= energy) {
            energy -= amount
        } else {
            throw error("Not enough energy to spend")
        }
    }

    fun fullRefillEnergy() {
        energy = maxEnergy
    }

    fun addCash(amount: Float) {
        cash += amount
    }
    
    fun spendCash(amount: Float) {
        if (amount <= cash) {
            cash -= amount
        } else {
            throw error("Not enough cash to spend")
        }
    }

    fun drinkMonster() {
        if (monsters > 0) {
            monsters--
            refillEnergy(monsterPower)
        } else {
            throw error("Not enough monsters to drink")
        }
    }

    fun addMonster(amount: Int) {
        monsters += amount
    }
}