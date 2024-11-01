package scenes

import lib.managers.KEY
import lib.managers.inputManager
import lib.managers.sceneManager
import lib.types.GameScene
import lib.types.GameSound
import objects.objOne.ObjOne
import objects.objThree.ObjThree
import objects.objTwo.ObjTwo
import objects.objectFour.ObjectFour
import java.awt.Color

const val SCENE_TWO = "Scene Two"

@Suppress("unused")
class SceneTwo: GameScene(SCENE_TWO) {
    var musicLoop: GameSound? = null

    override fun onInit() {
        setBackgroundColor(Color.BLACK)
        setBackgroundImage(path("/backgrounds/bg.jpg"))
        musicLoop = soundManger.createSound("loop", path("/sounds/loop.wav"))

        val obj = ObjectFour("human", this)
        obj.x = 250.0
        obj.y = 400.0
        obj.physics.enabled = true
        obj.physics.static = false
        obj.physics.bounciness = 0.0
        obj.physics.mass = 1.0
        obj.enable()
        addObject(obj)

        val obj1 = ObjOne("reaper", this)
        obj1.x = 450.0
        obj1.y = 400.0
        obj1.physics.enabled = false
        obj1.physics.static = false
        obj1.physics.bounciness = 0.0
        obj1.physics.mass = 1.0
        obj1.enable()
        addObject(obj1)

        val obj2 = ObjTwo("wall", this)
        obj2.x = 50.0
        obj2.y = 500.0
        obj2.physics.mass = 1.0
        obj2.physics.enabled = true
        obj2.physics.static = true
        obj2.physics.bounciness = 0.4
        obj2.enable()
        addObject(obj2)

        val obj3 = ObjThree("box", this)
        obj3.x = 650.0
        obj3.y = 250.0
        obj3.physics.enabled = true
        obj3.physics.static = false
        obj3.physics.bounciness = 0.0
        obj3.physics.mass = 0.4
        obj3.enable()
        addObject(obj3)

        val obj4 = ObjTwo("wall3", this)
        obj4.x = 450.0
        obj4.y = 500.0
        obj4.physics.enabled = true
        obj4.physics.static = true
        obj4.physics.bounciness = 0.4
        obj4.physics.mass = 1.0
        obj4.enable()
        addObject(obj4)
    }

    override fun onEnable() {
        musicLoop?.fadeIn(4000, 0.1f, 0.7f){ volume -> musicLoop?.loop(volume)}
    }

    override fun onDisable() {
        musicLoop?.fadeOut(1000)
    }

    override fun update() {
        if (inputManager.onPress(KEY._1)) {
            val sceneOne = sceneManager.getSceneByName(SCENE_ONE)
            sceneOne?.enable()
            sceneOne?.mainCamera?.enable()

            disable()
        }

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