package main.kotlin.com.dev.radziu.ui.HUD

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import com.dev.radziu.types.`object`.HorizontalAlignment
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager

class Resource(name: String, scene: GameScene) : GameObject(name, scene) {
    var energyDisplay: TextHUD? = null
    var moneyDisplay: TextHUD? = null
    var monsterDisplay: TextHUD? = null

    init {
        sprite.set(
            "/ui/Clock/sprites/sprite.png",
            318,
            100,
            400,
        )

        energyDisplay = assignedGameScene.createObject("energyDisplay", TextHUD::class)
        energyDisplay?.set("${i18n.T("ui.energy")} ${playerStats.energy}", HorizontalAlignment.LEFT ,240)
        moneyDisplay = assignedGameScene.createObject("moneyDisplay", TextHUD::class)
        moneyDisplay?.set("${i18n.T("ui.money")} ${playerEquipment.cash}", HorizontalAlignment.LEFT, 240 )
        monsterDisplay = assignedGameScene.createObject("monsterDisplay", TextHUD::class)
        monsterDisplay?.set("${i18n.T("ui.monster")} ${playerEquipment.monsters}", HorizontalAlignment.LEFT,240)
    }

    override fun update() {
        moneyDisplay?.textUpdate("${i18n.T("ui.money")} ${playerEquipment.cash}")
        energyDisplay?.textUpdate("${i18n.T("ui.energy")} ${playerStats.energy}/${playerStats.maxEnergy}")
        monsterDisplay?.textUpdate("${i18n.T("ui.monster")} ${playerEquipment.monsters}")
    }

    fun updatePos() {
        setAtTopRightCorner(
            assignedGameScene.mainCamera.getLeftPosition() + 20,
            assignedGameScene.mainCamera.getBottomPosition() - 20,
        )

        val centerX = x + width / 2
        val centerY = y + height / 2

        moneyDisplay?.setAtCenterOfPoint(
            centerX,
            centerY - 12,
        )

        energyDisplay?.setAtCenterOfPoint(
            centerX,
            centerY + 8,
        )

        monsterDisplay?.setAtCenterOfPoint(
            centerX,
            centerY + 28,
        )
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}

