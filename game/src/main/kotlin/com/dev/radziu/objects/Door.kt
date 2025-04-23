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

class Door(name: String, scene: GameScene) : GameObject(name, scene) {
    private var player: Player? = null
    private var speakModule = SpeakModule(this)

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

        speakModule.displayDefault(i18n.T("unique.pressFToReturn"), 100)
        if (inputManager.onPress(input.action) && getDistanceTo(player!!) <= 100) {
            val sceneCity = sceneManager.getSceneByName(CITY_SCENE)
            sceneCity?.enable()
            sceneCity?.mainCamera?.enable()
            gameManager.currentScene = CITY_SCENE

            assignedGameScene.disable()
        }
    }

    fun save(fileName: String, prefix: String) {}
    fun load(fileName: String, prefix: String) {}
}