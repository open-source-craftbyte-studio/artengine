package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.controlManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.playerEquipment
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.soundMixer
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.config
import main.kotlin.com.dev.radziu.utils.utils

class Bed(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        val size = utils.scaleToHeight(1.3f, 445, 401)
        sprite.set(
            "/objects/Bed/sprites/sprite.png",
            size.first,
            size.second,
            4,
        )
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (controlManager.isBusy(assignedGameScene)) return

        if (inputManager.onPress(input.action) && utils.isInDistance(this, PLAYER_OBJECT, 200.0)) {
            soundMixer.playSleepSound()
            (assignedGameScene.getGameObject(HUD_NAME) as HUD).startTransition(i18n.t("unique.sleeping")) {
                if (config.breakfastPrice <= playerEquipment.cash) {
                    playerStats.isHungry = false
                    playerEquipment.spendCash(config.breakfastPrice)
                } else {
                    playerStats.isHungry = true
                    player?.spawnSpeechBubble(i18n.t("unique.sleep_brokiee"))
                }

                timeManager.advanceDate()
                playerStats.fullRefillEnergy()
                timeManager.hour = config.sleepTillHour
                timeManager.minute = config.sleepTillMinute
            }
        }
    }
}