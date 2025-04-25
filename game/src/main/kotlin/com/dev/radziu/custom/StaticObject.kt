package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.utils.config
import main.kotlin.com.dev.radziu.utils.utils

class StaticObject(name: String, scene: GameScene) : GameObject(name, scene) {
    private val speakModule = SpeakModule(this)
    var isVendingMachine = false
    var isFridge = false

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.1
        physics.mass = 0.3
        physics.gravity = 0.0
        physics.friction = 0.2
    }

    fun loadSprite(path: String, xSize: Int, ySize: Int, zIndex: Int = 0) {
        sprite.set(
            path,
            xSize,
            ySize,
            zIndex,
        )
    }

    override fun update() {
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
        if (isVendingMachine) {
            speakModule.displayDefault(i18n.t("unique.buy_monster"), 80)
            if (utils.isInDistance(this, PLAYER_OBJECT, 80.0) && inputManager.onPress(input.action)) {
                if (playerEquipment.cash >= (config.monsterPrice * 1.3f)) {
                    playerEquipment.spendCash(config.monsterPrice * 1.3f)
                    playerEquipment.addMonster(1)
                } else {
                    val player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
                    player.spawnSpeechBubble(i18n.t("unique.brokiee"))
                }
            }
        }

        if (isFridge && playerStats.isHungry) {
            speakModule.displayDefault(i18n.t("unique.buy_food"))
            if (utils.isInDistance(this, PLAYER_OBJECT, 200.0) && inputManager.onPress(input.action)) {
                if (config.breakfastPrice <= playerEquipment.cash) {
                    playerEquipment.spendCash(config.breakfastPrice)
                    playerStats.isHungry = false
                    speakModule.stopSpeak()
                } else {
                    val player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
                    player.spawnSpeechBubble(i18n.t("unique.brokiee"))
                }
            }
        }
    }
}