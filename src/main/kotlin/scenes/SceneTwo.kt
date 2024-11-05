package main.kotlin.scenes

import main.kotlin.lib.graphics.gameWindow
import main.kotlin.lib.managers.KEY
import main.kotlin.lib.managers.inputManager
import main.kotlin.lib.managers.sceneManager
import main.kotlin.lib.types.GameScene
import main.kotlin.lib.types.GameSound
import main.kotlin.lib.types.`object`.GameObject
import main.kotlin.objects.ObjectFour
import main.kotlin.objects.ObjectOne
import main.kotlin.objects.ObjectThree
import main.kotlin.objects.ObjectTwo

const val SCENE_TWO = "Scene Two"

@Suppress("unused")
class SceneTwo: GameScene(SCENE_TWO) {
    private var musicLoop: GameSound? = null
    private var player: GameObject? = null

    override fun onInit() {
        backgroundImage = "/scenes/backgrounds/bg.jpg"
        musicLoop = soundManger.createSound("loop", "/scenes/sounds/loop.wav")

        val center = mainCamera.getCenterPoint()

        player = createObject("human", ObjectFour::class)
        val enemy = createObject("reaper", ObjectOne::class)
        val wall0 = createObject("wall0", ObjectTwo::class)
        val wall1 = createObject("wall1", ObjectTwo::class)
        val box = createObject("box", ObjectThree::class)

        player?.setAtCenterOfPoint(center.first - 200, center.second + 300)
        player?.physics?.enabled = true
        player?.physics?.static = false
        player?.physics?.bounciness = 0.0
        player?.physics?.mass = 1.0

        enemy.setAtCenterOfPoint(center.first + 170, center.second + 280)

        wall0.setAtCenterOfPoint(center.first - 200, center.second + 340)
        wall0.physics.mass = 1.0
        wall0.physics.enabled = true
        wall0.physics.static = true
        wall0.physics.bounciness = 0.4

        wall1.setAtCenterOfPoint(center.first + 200, center.second + 340)
        wall1.physics.enabled = true
        wall1.physics.static = true
        wall1.physics.bounciness = 0.4
        wall1.physics.mass = 1.0

        box.setAtCenterOfPoint(center.first + 250, center.second + 300)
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

        if (player != null) {
            mainCamera.x = player?.x?.toInt()?.minus((gameWindow.windowWidth / 2)) ?: 0
            mainCamera.y = player?.y?.toInt()?.minus((gameWindow.windowHeight / 2)) ?: 0
        }
    }
}