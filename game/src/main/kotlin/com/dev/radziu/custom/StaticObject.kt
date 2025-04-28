package main.kotlin.com.dev.radziu.custom

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.controlManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.utils.config
import main.kotlin.com.dev.radziu.utils.utils

class StaticObject(name: String, scene: GameScene) : GameObject(name, scene) {
    private val speakModule = SpeakModule(this)
    var isVendingMachine = false
    var isFridge = false
    var isWhiteBoard = false
    var whiteBoardType = 1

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


        if (isWhiteBoard && timeManager.getDayOfWeekInt() < 5 && timeManager.hour in 8..16 && !controlManager.isBusy(assignedGameScene)) {
            speakModule.displayDefault(i18n.t("unique.lecture"))
            if (utils.isInDistance(this, PLAYER_OBJECT, 200.0) && inputManager.onPress(input.action)) {
                val player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
                if (playerStats.schoolStudy) {
                    player.spawnSpeechBubble(i18n.t("unique.already_lecture"))
                    return
                }
                if (playerStats.energy < config.energyToLearn) {
                    player.spawnSpeechBubble(i18n.t("unique.tired_lecture"))
                    return
                }
                if (playerStats.isHungry) {
                    player.spawnSpeechBubble(i18n.t("unique.hungry_lecture"))
                    return
                }

                when (whiteBoardType) {
                    1 -> playerStats.skillTree.graphicsLvl++
                    2 -> playerStats.skillTree.programmingLvl++
                    3 -> playerStats.skillTree.gameDesignLvl++
                }

                playerStats.schoolStudy = true
                learningManager.startLearning(assignedGameScene, whiteBoardType)
            }
        }
    }
}