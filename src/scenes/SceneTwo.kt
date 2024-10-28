package scenes

import lib.managers.KEY
import lib.managers.inputManager
import lib.types.GameScene
import objects.objOne.ObjOne
import objects.objTwo.ObjTwo
import java.awt.Color

const val SCENE_TWO = "Scene Two"

@Suppress("unused")
class SceneTwo: GameScene(SCENE_TWO) {
    override fun onInit() {
        val obj = ObjOne("reaper")
        obj.x = 350.0
        obj.y = 400.0
        obj.enable()
        addObject(obj)

        val obj2 = ObjTwo("wall")
        obj2.x = 250.0
        obj2.y = 500.0
        obj2.enable()
        addObject(obj2)

        setBackgroundColor(Color.RED)
        setBackgroundImage(path("/background/bg.jpg"))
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