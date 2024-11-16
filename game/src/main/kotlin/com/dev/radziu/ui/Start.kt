package main.kotlin.com.dev.radziu.ui

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.scenes.CITY_SCENE
import main.kotlin.com.dev.radziu.services.timeManager

class Start(name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        onMouseLeave()
    }

    override fun onMouseOver() {
        if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
            val sceneCheck = sceneManager.getSceneByName(CITY_SCENE) ?: return
            sceneManager.reloadScene(sceneCheck.id)

            val secondScene = sceneManager.getSceneByName(CITY_SCENE) ?: return
            secondScene.enable()
            secondScene.mainCamera.enable()

            timeManager.hour = 6
            timeManager.year = 2024
            timeManager.month = 7

            assignedGameScene.mainCamera.disable()
            assignedGameScene.disable()
        }
    }

    override fun onMouseEnter() {
        sprite.set(
            "/ui/Start/sprites/start-hover.png",
            300,
            80,
            4,
        )
    }

    override fun onMouseLeave() {
        sprite.set(
            "/ui/Start/sprites/start.png",
            300,
            80,
            4,
        )
    }
}