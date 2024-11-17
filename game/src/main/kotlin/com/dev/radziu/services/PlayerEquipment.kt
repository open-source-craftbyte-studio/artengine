package main.kotlin.com.dev.radziu.services

val playerEquipment = PlayerEquipment()

class PlayerEquipment {
    var cash: Float = 100f
        private set

    var monsterPower: Float = 10f
    var monsters: Int = 0
        private set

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
            playerStats.refillEnergy(monsterPower)
        } else {
            throw error("Not enough monsters to drink")
        }
    }

    fun addMonster(amount: Int) {
        monsters += amount
    }
}