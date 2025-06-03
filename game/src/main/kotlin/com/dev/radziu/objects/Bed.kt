package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.services.controlManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.soundMixer
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.hud.HUD
import main.kotlin.com.dev.radziu.ui.hud.HUD_NAME
import main.kotlin.com.dev.radziu.utils.config
import main.kotlin.com.dev.radziu.utils.utils

class Bed(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var speakModule = SpeakModule(this)
    private var hud: HUD? = null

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

        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
        speakModule.displayDefault(i18n.t("unique.sleep"))

        if (hud == null) {
            hud = assignedGameScene.getGameObject(HUD_NAME) as HUD
            return
        }

        if (controlManager.isBusy(assignedGameScene)) return

        if (inputManager.onPress(input.action) && getDistanceTo(player!!) <= 200) {
            soundMixer.playSleepSound()
            hud!!.startTransition(i18n.t("unique.sleeping")) {
                playerStats.isHungry = true
                playerStats.selfStudy = false
                playerStats.schoolStudy = false
                playerStats.work = false

                timeManager.advanceDate()
                playerStats.fullRefillEnergy()
                timeManager.hour = config.sleepTillHour
                timeManager.minute = config.sleepTillMinute
            }
        }
    }
}