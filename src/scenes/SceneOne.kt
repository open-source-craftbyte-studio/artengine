package scenes

import lib.types.GameScene
import lib.managers.sceneManager

const val SCENE_ONE = "Scene One"

@Suppress("unused")
class SceneOne: GameScene(SCENE_ONE, true, true) {
    override fun onInit() {
        val secondScene = sceneManager.getSceneByName(SCENE_TWO)
        secondScene?.enable()
        secondScene?.mainCamera?.enable()

        disable()
        mainCamera?.disable()
    }
}