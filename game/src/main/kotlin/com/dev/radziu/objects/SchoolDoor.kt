package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.scenes.CITY_SCENE
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.saveManager

class SchoolDoor(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var isSpeechBubbleActive = false

    var directionScene: String? = null

    private val speechBubble = assignedGameScene.createObject(
        "speechBubbleSchoolDoor",
        SpeechBubble::class,
        0.0,
        0.0,
        false,
    )

    init {
        sprite.set(
            "/objects/Door/sprites/door.png",
            52,
            92,
            1,
        )
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        if (getDistanceTo(player!!) <= 100 && !isSpeechBubbleActive) {
            speechBubble.setAtTopOfPoint(x + 20, y)
            speechBubble.text.text = i18n.T("unique.pressFToEnter")
            speechBubble.enable()
            isSpeechBubbleActive = true
        } else if (isSpeechBubbleActive &&  getDistanceTo(player!!) > 100) {
            speechBubble.disable()
            isSpeechBubbleActive = false
        }

        if (inputManager.onPress(KEY._F) && getDistanceTo(player!!) <= 100) {
            if (directionScene == null) return

            val scene = sceneManager.getSceneByName(directionScene!!)
            scene?.enable()
            scene?.mainCamera?.enable()
            gameManager.currentScene = directionScene!!

            assignedGameScene.disable()
        }
    }

    fun save(fileName: String, prefix: String) {
        saveManager.saveData(fileName, "${prefix}.game_objects.${name}.test", "test")
    }

    fun load(fileName: String, prefix: String) {}
}