package scenes

import lib.managers.KEY
import lib.managers.inputManager
import lib.types.GameScene
import objects.objOne.ObjOne
import objects.objThree.ObjThree
import objects.objTwo.ObjTwo
import objects.objectFour.ObjectFour
import java.awt.Color

const val SCENE_TWO = "Scene Two"

@Suppress("unused")
class SceneTwo: GameScene(SCENE_TWO) {
    override fun onInit() {
        setBackgroundColor(Color.BLACK)
        setBackgroundImage(path("/backgrounds/bg.jpg"))

        val obj = ObjectFour("reaper")
        obj.x = 250.0
        obj.y = 400.0
        obj.physics.enabled = true
        obj.physics.static = false
        obj.physics.bounciness = 0.0
        obj.physics.mass = 1.0
        obj.enable()
        addObject(obj)

        val obj2 = ObjTwo("wall")
        obj2.x = 50.0
        obj2.y = 500.0
        obj2.physics.mass = 1.0
        obj2.physics.enabled = true
        obj2.physics.static = true
        obj2.physics.bounciness = 0.4
        obj2.enable()
        addObject(obj2)

        val obj3 = ObjThree("box")
        obj3.x = 650.0
        obj3.y = 250.0
        obj3.physics.enabled = true
        obj3.physics.static = false
        obj3.physics.bounciness = 0.0
        obj3.physics.mass = 0.4
        obj3.enable()
        addObject(obj3)

        val obj4 = ObjTwo("wall3")
        obj4.x = 450.0
        obj4.y = 500.0
        obj4.physics.enabled = true
        obj4.physics.static = true
        obj4.physics.bounciness = 0.4
        obj4.physics.mass = 1.0
        obj4.enable()
        addObject(obj4)

//        val obj5 = ObjectFour("yes")
//        obj5.x = 450.0
//        obj5.y = 300.0
//        obj5.physics.enabled = false
//        obj5.physics.static = false
//        obj5.enable()
//        addObject(obj5)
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