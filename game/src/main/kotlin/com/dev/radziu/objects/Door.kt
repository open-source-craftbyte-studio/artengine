package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.scenes.CITY_SCENE
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.soundMixer

class Door(name: String, scene: GameScene) : GameObject(name, scene) {
    private val speakModule = SpeakModule(this)
    private var player: Player? = null
    var displayText = i18n.t("unique.pressFToEnter");
    var directionScene: String = CITY_SCENE

    init {
        sprite.set(
            "/objects/Door/sprites/door.png",
            52,
            92,
            1,
        )

        physics.enabled = true
        physics.static = true
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
        speakModule.displayDefault(displayText, 30, 0.0, 50.0)

        if (
            getDistanceTo(player!!, 0.0, 50.0) <= 30
            && inputManager.onPress(input.action)
        ) {
            soundMixer.playDoorSound()
            assignedGameScene.disable()
            assignedGameScene.mainCamera.disable()
            Thread {
                val scene = sceneManager.getSceneByName(directionScene)
                scene?.enable()
                scene?.mainCamera?.enable()
                gameManager.currentScene = directionScene
            }.start()
        }
    }
}