package objects.objectFive

import lib.managers.KEY
import lib.managers.inputManager
import lib.managers.sceneManager
import lib.types.GameScene
import lib.types.`object`.GameObject
import scenes.SCENE_TWO

class ObjectFive(name: String, scene: GameScene): GameObject(name, scene) {
    override fun onInit() {
        sprite.set(
            path("/sprites/start.png"),
            300,
            80,
            4,
        )
    }

    override fun onMouseOver() {
        if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
            assignedGameScene.mainCamera?.disable()
            assignedGameScene.disable()

            val secondScene = sceneManager.getSceneByName(SCENE_TWO)
            secondScene?.enable()
            secondScene?.mainCamera?.enable()
        }
    }

    override fun onMouseEnter() {
        sprite.set(
            path("/sprites/start-hover.png"),
            300,
            80,
            4,
        )
    }

    override fun onMouseLeave() {
        sprite.set(
            path("/sprites/start.png"),
            300,
            80,
            4,
        )
    }
}