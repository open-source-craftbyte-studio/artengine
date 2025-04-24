package main.kotlin.com.dev.radziu.objects.buildings

import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.custom.SpeakModule
import main.kotlin.com.dev.radziu.objects.peoples.PLAYER_OBJECT
import main.kotlin.com.dev.radziu.objects.peoples.Player
import main.kotlin.com.dev.radziu.scenes.SCHOOL_SCENE
import main.kotlin.com.dev.radziu.services.gameManager
import main.kotlin.com.dev.radziu.services.i18n
import main.kotlin.com.dev.radziu.services.input
import main.kotlin.com.dev.radziu.services.soundMixer

class School(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var speakModule = SpeakModule(this)

    init {
        physics.enabled = true
        physics.static = true
        physics.bounciness = 0.0
        physics.mass = 1.0

        sprite.set(
            "/objects/School/sprites/school.png",
            486,
            319,
            1,
        )
    }

    override fun onEnable() {
        speakModule.speechBubble.setAtTopOfPoint(x + 300, y)
    }

    override fun update() {
        if (player == null) {
            player = assignedGameScene.getGameObject(PLAYER_OBJECT) as Player
            return
        }

        speakModule.displayDefault(i18n.T("unique.enterSchool"), 250)
        if (inputManager.onPress(input.action) && getDistanceTo(player!!) <= 250) {
            soundMixer.playDoorSound()
            val sceneSchool = sceneManager.getSceneByName(SCHOOL_SCENE)
            sceneSchool?.enable()
            sceneSchool?.mainCamera?.enable()
            gameManager.currentScene = SCHOOL_SCENE
            assignedGameScene.disable()
        }
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}