package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.services.playerStats
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.TransitionBoard

class ZabkaEmployee(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var transitionBoard: TransitionBoard? = null
    var freezeLoop = false

    private  var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleZabkaEmployee",
        TextBox::class,
        0.0,
        0.0,
        false,
    )

    override fun onInit() {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0
        physics.gravity = 0.0
        physics.friction = 0.3

        sprite.set(
            "/objects/ZabkaEmployee/sprites/sprite.png",
            60,
            100,
            4,
        )
    }

    override fun onEnable() {
        speechBubble.setAtTopOfPoint(x + 20, y)
    }

    override fun update() {
        if (freezeLoop) return
        if (player == null) {
            player = assignedGameScene.getGameObject("player") as Player
            return
        }

        if (transitionBoard == null) {
            transitionBoard = assignedGameScene.getGameObject("transitionBoard") as TransitionBoard
            return
        }

        val thisCenterX = this.x + this.width / 2
        val thisCenterY = this.y + this.height / 2
        val playerCenterX = player!!.x + player!!.width / 2
        val playerCenterY = player!!.y + player!!.height / 2

        val dx = playerCenterX - thisCenterX
        val dy = playerCenterY - thisCenterY
        val distance = kotlin.math.sqrt(dx * dx + dy * dy)

        if (distance <= 200) {
            speechBubble.text.text = "Jaki monsterek wariacie?"
            speechBubble.enable()
            isSpeechBubbleActive = true

            handleWork()
            handleShopping()
        } else if (isSpeechBubbleActive) {
            speechBubble.disable()
            isSpeechBubbleActive = false
        }
    }

    fun handleWork() {
        if (!inputManager.onPress(KEY._P) || playerStats.energy < 20) return
        freezeLoop = true
        player?.freezeLoop = true
        transitionBoard!!.enable()
        transitionBoard!!.fadeInTransition("Working...") {}

        Thread {
            try {
                Thread.sleep(2000)
                playerStats.energy -= 20f
                playerStats.money += 60f
                timeManager.hour += 6
                transitionBoard!!.fadeOutTransition {
                    player!!.freezeLoop = false
                    freezeLoop = false
                    transitionBoard!!.disable()
                }
            } catch (e: InterruptedException) {
                e.printStackTrace()
            }
        }.start()
    }

    fun handleShopping() {
        if (!inputManager.onPress(KEY._K) || playerStats.money < 20) return
        playerStats.monsters += 1
        playerStats.money -= 20f
    }
}