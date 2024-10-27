package scenes

import lib.types.GameScene
import lib.managers.sceneManager
import objects.ObjOne
import java.awt.Color

const val SCENE_ONE = "Scene One"

@Suppress("unused")
class SceneOne: GameScene(SCENE_ONE, true, true) {
    override fun onInit() {
        val obj = ObjOne("o1", 0.0, 0.0, 10, 10, Color.RED)
        obj.enable()
        addObject(obj)

        val secondScene = sceneManager.getSceneByName(SCENE_TWO)
        secondScene?.enable()
        secondScene?.mainCamera?.enable()

        disable()
        mainCamera?.disable()
    }
}