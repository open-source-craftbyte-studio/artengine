package main.kotlin.com.dev.radziu.services

var playerEquipment = PlayerEquipment()

class PlayerEquipment {
    var cash: Float = 100f

    private var monsterPower: Float = 10f
    var monsters: Int = 0

    var isCardPicked = false
    var isBookPicked = false
    var isDesignBoardPicked = false

    fun addCash(amount: Float) {
        cash += amount
    }

    fun spendCash(amount: Float) {
        if (amount <= cash) {
            soundMixer.playPaySound()
            cash -= amount
        } else {
            throw error("Not enough cash to spend")
        }
    }

    fun drinkMonster() {
        if (monsters > 0) {
            monsters--
            playerStats.refillEnergy(monsterPower)
            playerStats.addExp(200)
            soundMixer.playDrinkSound()
        } else {
            throw error("Not enough monsters to drink")
        }
    }

    fun addMonster(amount: Int) {
        monsters += amount
    }

    fun save(fileName: String) {
        saveManager.saveData(fileName, "playerEquipment.cash", cash.toString())
        saveManager.saveData(fileName, "playerEquipment.monsterPower", monsterPower.toString())
        saveManager.saveData(fileName, "playerEquipment.monsters", monsters.toString())
        saveManager.saveData(fileName, "playerEquipment.isCardPicked", isCardPicked.toString())
        saveManager.saveData(fileName, "playerEquipment.isBookPicked", isBookPicked.toString())
        saveManager.saveData(fileName, "playerEquipment.isDesignBoardPicked", isDesignBoardPicked.toString())

    }

    fun load(fileName: String) {
        cash = saveManager.loadData(fileName, "playerEquipment.cash")?.toFloat() ?: 100f
        monsterPower = saveManager.loadData(fileName, "playerEquipment.monsterPower")?.toFloat() ?: 10f
        monsters = saveManager.loadData(fileName, "playerEquipment.monsters")?.toInt() ?: 0
        isCardPicked = saveManager.loadData(fileName, "playerEquipment.isCardPicked") == "true"
        isBookPicked = saveManager.loadData(fileName, "playerEquipment.isBookPicked") == "true"
        isDesignBoardPicked = saveManager.loadData(fileName, "playerEquipment.isDesignBoardPicked") == "true"
    }
}