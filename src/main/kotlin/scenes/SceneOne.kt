package main.kotlin.scenes

import main.kotlin.lib.types.GameScene
import main.kotlin.lib.types.GameSound
import main.kotlin.objects.ObjectFive
import main.kotlin.objects.ObjectSix
import java.awt.Color

const val SCENE_ONE = "Scene One"

@Suppress("unused")
class SceneOne: GameScene(SCENE_ONE) {
    private var musicLoop: GameSound? = null

    override fun onInit() {
        backgroundColor = Color.BLACK
        musicLoop = soundManger.createSound("loop", "/scenes/sounds/ambient.wav")

        mainCamera.enable()
        enable()

        val center = mainCamera.getCenterPoint()
        val start = createObject("start", ObjectFive::class)
        start.setAtCenterOfPoint(
            center.first,
            center.second - 35,
        )

        val exit = createObject("exit", ObjectSix::class)
        exit.setAtCenterOfPoint(
            center.first,
            center.second + 35,
        )
    }

    override fun onEnable() {
        musicLoop?.fadeIn(4000, 0.1f, 0.7f){ volume -> musicLoop?.loop(volume)}
    }

    override fun onDisable() {
        musicLoop?.fadeOut(1000)
    }
}