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
        setBackgroundColor(Color.BLACK)
        setBackgroundImage(path("/backgrounds/bg.jpg"))

        val obj = ObjOne("reaper")
        obj.x = 350.0
        obj.y = 400.0
        obj.physics.enabled = true
        obj.physics.static = false
        obj.enable()
        addObject(obj)

        val obj2 = ObjTwo("wall")
        obj2.x = 250.0
        obj2.y = 500.0
        obj2.physics.mass = 1.0
        obj2.physics.enabled = true
        obj2.physics.static = true
        obj2.physics.bounciness = 0.3
        obj2.enable()
        addObject(obj2)

        val obj3 = ObjTwo("wall2")
        obj3.x = 250.0
        obj3.y = 250.0
        obj3.physics.enabled = true
        obj3.physics.static = false
        obj3.physics.bounciness = 0.3
        obj3.enable()
        addObject(obj3)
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