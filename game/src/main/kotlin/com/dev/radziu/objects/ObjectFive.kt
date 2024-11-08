package main.kotlin.com.dev.radziu.objects

import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import com.dev.radziu.types.`object`.GameObject
import main.kotlin.com.dev.radziu.scenes.SCENE_TWO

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