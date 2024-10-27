package scenes

import lib.managers.KEY
import lib.managers.inputManager
import lib.types.GameScene
import objects.ObjOne
import objects.ObjTwo
import java.awt.Color

const val SCENE_TWO = "Scene Two"

@Suppress("unused")
class SceneTwo: GameScene(SCENE_TWO) {
    override fun onInit() {
        val obj = ObjOne("o3", 10.0, 10.0, 10, 10, Color.BLUE)
        obj.enable()
        addObject(obj)

        val obj2 = ObjTwo("o4", 20.0, 20.0, 10, 10, Color.PINK)
        obj2.enable()
        addObject(obj2)
    }

    override fun update() {
        val movement = 1

        if (inputManager.isPressed(KEY._UP)) {
            mainCamera!!.y -= movement
        }
        if (inputManager.isPressed(KEY._DOWN)) {
            mainCamera!!.y += movement
        }
        if (inputManager.isPressed(KEY._RIGHT)) {
            mainCamera!!.x += movement
        }
        if (inputManager.isPressed(KEY._LEFT)) {
            mainCamera!!.x -= movement
        }
    }
}