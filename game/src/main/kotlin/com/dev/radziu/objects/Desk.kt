package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.learningManager
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.TRANSITION_BOARD_OBJECT
import main.kotlin.com.dev.radziu.ui.TransitionBoard

class Desk(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var transitionBoard: TransitionBoard? = null

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/desk.png",
            100,
            96,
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
            if (inputManager.onPress(KEY._1)) {
                handleLearning(1)
            } else if (inputManager.onPress(KEY._2)) {
                handleLearning(2)
            } else if (inputManager.onPress(KEY._3)) {
                handleLearning(3)
            }
        }
    }

    fun handleLearning(type: Int) {
        player?.freezeLoop = true
        try {
            playerStats.useEnergy(35f)
            transitionBoard?.enable()
            transitionBoard?.fadeInTransition(i18n.T("unique.learning")) {
                Thread.sleep(2000)

                if (type == 1) {
                    learningManager.learGraphic()
                } else if (type == 2) {
                    learningManager.learProgramming()
                } else if (type == 3) {
                    learningManager.learDesign()
                }

                var hours = 2
                var minutes = 30

                var totalMinutes = (hours * 60) + minutes - playerStats.skillTree.learningLvl
                var newHours = totalMinutes / 60
                var newMinutes = totalMinutes % 60

                timeManager.skipTime(newHours, newMinutes)
                transitionBoard?.fadeOutTransition {
                    player?.freezeLoop = false
                    transitionBoard?.disable()
                }
            }
        } catch (e: Exception) {
            player?.spawnSpeechBubble(i18n.T("unique.tired"))
            player?.freezeLoop = false
        }
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}