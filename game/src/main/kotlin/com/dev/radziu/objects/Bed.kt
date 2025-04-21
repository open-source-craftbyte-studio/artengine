package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.saveManager
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.TRANSITION_BOARD_OBJECT
import main.kotlin.com.dev.radziu.ui.TransitionBoard
import main.kotlin.com.dev.radziu.utils.utils

class Bed(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var transitionBoard: TransitionBoard? = null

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

    override fun onEnable() {
        x = 700.0
        y = 400.0
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (transitionBoard == null) {
            transitionBoard = assignedGameScene.getGameObject(TRANSITION_BOARD_OBJECT) as TransitionBoard
            return
        }

        if (!player!!.freezeLoop && getDistanceTo(player!!) <= 200) {
            handleSleep()
        }
    }

    private fun handleSleep() {
        if (!inputManager.onPress(KEY._F)) return
        player?.freezeLoop = true
        transitionBoard?.enable()
        transitionBoard?.fadeInTransition(i18n.T("unique.sleeping")) {
            Thread.sleep(2000)

            timeManager.advanceDate()
            playerStats.fullRefillEnergy()
            timeManager.hour = 7
            timeManager.minute = 0

            transitionBoard?.fadeOutTransition {
                player?.freezeLoop = false
                transitionBoard?.disable()
            }
        }
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}