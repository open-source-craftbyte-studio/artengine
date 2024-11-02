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

const val SCENE_TWO = "Scene Two"

@Suppress("unused")
class SceneTwo: GameScene(SCENE_TWO) {
    private var musicLoop: GameSound? = null

    override fun onInit() {
        backgroundImage = path("/backgrounds/bg.jpg")
        musicLoop = soundManger.createSound("loop", path("/sounds/loop.wav"))

        val player = createObject("human", ObjectFour::class, 250.0, 400.0)
        player.physics.enabled = true
        player.physics.static = false
        player.physics.bounciness = 0.0
        player.physics.mass = 1.0

        val enemy = createObject("reaper", ObjOne::class, 450.0, 400.0)
        enemy.physics.enabled = false
        enemy.physics.static = false
        enemy.physics.bounciness = 0.0
        enemy.physics.mass = 1.0

        val wall0 = createObject("wall0", ObjTwo::class, 50.0, 500.0)
        wall0.physics.mass = 1.0
        wall0.physics.enabled = true
        wall0.physics.static = true
        wall0.physics.bounciness = 0.4

        val wall1 = createObject("wall1", ObjTwo::class, 450.0, 500.0)
        wall1.physics.enabled = true
        wall1.physics.static = true
        wall1.physics.bounciness = 0.4
        wall1.physics.mass = 1.0

        val box = createObject("box", ObjThree::class, 650.0, 250.0)
        box.physics.enabled = true
        box.physics.static = false
        box.physics.bounciness = 0.0
        box.physics.mass = 0.4
    }

    override fun onEnable() {
        musicLoop?.fadeIn(4000, 0.1f, 0.7f){ volume -> musicLoop?.loop(volume)}
    }

    override fun onDisable() {
        musicLoop?.fadeOut(1000)
    }

    override fun update() {
        if (inputManager.onPress(KEY._ESCAPE)) {
            val sceneOne = sceneManager.getSceneByName(SCENE_ONE)
            sceneOne?.enable()
            sceneOne?.mainCamera?.enable()

            disable()
        }

        val movement = 1
        if (inputManager.isPressed(KEY._UP)) {
            mainCamera.y -= movement
        }
        if (inputManager.isPressed(KEY._DOWN)) {
            mainCamera.y += movement
        }
        if (inputManager.isPressed(KEY._RIGHT)) {
            mainCamera.x += movement
        }
        if (inputManager.isPressed(KEY._LEFT)) {
            mainCamera.x -= movement
        }
    }
}