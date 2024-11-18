package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.scenes.BURSA_SCENE

class Bursa(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleBursa",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
    )

    init {
        sprite.set(
            "/objects/Bursa/sprites/bursa.png",
            467,
            433,
            1,
        )
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (getDistanceTo(player!!) <= 250 && !isSpeechBubbleActive) {
            speechBubble.setAtTopOfPoint(x + 300, y)
            speechBubble.text.text = "Press F to enter bursa"
            speechBubble.enable()
            isSpeechBubbleActive = true
        } else if (isSpeechBubbleActive &&  getDistanceTo(player!!) > 250) {
            speechBubble.disable()
            isSpeechBubbleActive = false
        }

        if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) <= 250) {
            val sceneBursa = sceneManager.getSceneByName(BURSA_SCENE)
            sceneBursa?.enable()
            sceneBursa?.mainCamera?.enable()

            assignedGameScene.disable()
        }
    }
}