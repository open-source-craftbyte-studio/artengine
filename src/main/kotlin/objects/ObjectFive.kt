package main.kotlin.objects

import main.kotlin.lib.managers.KEY
import main.kotlin.lib.managers.inputManager
import main.kotlin.lib.managers.sceneManager
import main.kotlin.lib.types.GameScene
import main.kotlin.lib.types.`object`.GameObject
import main.kotlin.scenes.SCENE_TWO

class ObjectFive(name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        onMouseLeave()
    }

    override fun onMouseOver() {
        if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
            val sceneCheck = sceneManager.getSceneByName(SCENE_TWO) ?: return
            sceneManager.reloadScene(sceneCheck.id)

            val secondScene = sceneManager.getSceneByName(SCENE_TWO) ?: return
            secondScene.enable()
            secondScene.mainCamera.enable()

            assignedGameScene.mainCamera.disable()
            assignedGameScene.disable()
        }
    }

    override fun onMouseEnter() {
        sprite.set(
            "/objects/objectFive/sprites/start-hover.png",
            300,
            80,
            4,
        )
    }

    override fun onMouseLeave() {
        sprite.set(
            "/objects/objectFive/sprites/start.png",
            300,
            80,
            4,
        )
    }
}