package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject

class ZabkaEmployee(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: GameObject? = null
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
        if (player == null) {
            player = assignedGameScene.getGameObject("player")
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
        } else if (isSpeechBubbleActive) {
            speechBubble.disable()
            isSpeechBubbleActive = false
        }
    }
}