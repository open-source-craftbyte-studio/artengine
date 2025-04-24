package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.scenes.CITY_SCENE
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.soundMixer
import main.kotlin.com.dev.radziu.utils.utils

class Door(name: String, scene: GameScene) : GameObject(name, scene) {
    private val speakModule = SpeakModule(this)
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
        speakModule.speechBubble.setAtTopOfPoint(x + 20, y)
        speakModule.displayDefault(i18n.t("unique.pressFToEnter"), 30, 0.0, 50.0)

        if (
            utils.isInDistance(this, PLAYER_OBJECT, 30.0, 0.0, 50.0)
            && inputManager.onPress(input.action)
        ) {
            soundMixer.playDoorSound()
            val scene = sceneManager.getSceneByName(directionScene)
            scene?.enable()
            scene?.mainCamera?.enable()
            gameManager.currentScene = directionScene
            assignedGameScene.disable()
        }
    }
}