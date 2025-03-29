package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.scenes.DORMITORY_SCENE
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager

class Dormitory(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var isSpeechBubbleActive = false
    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleDormitory",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
    )

    init {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/Dormitory/sprites/sprite.png",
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
            speechBubble.text.text = i18n.T("unique.enterBursa")
            speechBubble.enable()
            isSpeechBubbleActive = true
        } else if (isSpeechBubbleActive &&  getDistanceTo(player!!) > 250) {
            speechBubble.disable()
            isSpeechBubbleActive = false
        }

        if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) <= 250) {
            val sceneBursa = sceneManager.getSceneByName(DORMITORY_SCENE)
            sceneBursa?.enable()
            sceneBursa?.mainCamera?.enable()
            gameManager.currentScene = DORMITORY_SCENE
            assignedGameScene.disable()
        }
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {
        return
    }
}