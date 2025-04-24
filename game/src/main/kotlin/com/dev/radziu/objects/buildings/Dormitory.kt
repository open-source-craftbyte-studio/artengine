package main.kotlin.com.dev.radziu.objects.buildings

import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.scenes.DORMITORY_SCENE
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.soundMixer
import main.kotlin.com.dev.radziu.utils.utils

class Dormitory(name: String, scene: GameScene) : GameObject(name, scene) {
    private val speakModule = SpeakModule(this)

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
        speakModule.speechBubble.setAtTopOfPoint(x + 300, y)
        speakModule.displayDefault(i18n.t("unique.enterBursa"), 250)

        if (inputManager.onPress(input.action) && utils.isInDistance(this, PLAYER_OBJECT, 250.0)) {
            soundMixer.playDoorSound()
            val sceneBursa = sceneManager.getSceneByName(DORMITORY_SCENE)
            sceneBursa?.enable()
            sceneBursa?.mainCamera?.enable()
            gameManager.currentScene = DORMITORY_SCENE
            assignedGameScene.disable()
        }
    }
}