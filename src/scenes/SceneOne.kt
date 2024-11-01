package scenes

import lib.managers.KEY
import lib.managers.inputManager
import lib.types.GameScene
import lib.managers.sceneManager
import lib.types.GameSound
import objects.objectFive.ObjectFive
import java.awt.Color

const val SCENE_ONE = "Scene One"

@Suppress("unused")
class SceneOne: GameScene(SCENE_ONE) {
    var musicLoop: GameSound? = null

    override fun onInit() {
        setBackgroundColor(Color.BLACK)
        musicLoop = soundManger.createSound("loop", path("/sounds/ambient.wav"))
        enable()
        mainCamera?.enable()

        var start = ObjectFive("start", this)
        start.x = 250.0
        start.y = 250.0

        start.enable()
        addObject(start)
    }

    override fun onEnable() {
        musicLoop?.fadeIn(4000, 0.1f, 0.7f){ volume -> musicLoop?.loop(volume)}
    }

    override fun onDisable() {
        musicLoop?.fadeOut(1000)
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