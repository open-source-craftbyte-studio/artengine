package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import com.dev.radziu.types.GameSound
import com.dev.radziu.types.`object`.TextOverflowStyle
import main.kotlin.com.dev.radziu.objects.ObjectFive
import main.kotlin.com.dev.radziu.objects.ObjectSix
import main.kotlin.com.dev.radziu.objects.TextBox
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

        val textBox1 = createObject("textBox1", TextBox::class)
        textBox1.setAtCenterOfPoint(
            center.first,
            center.second - 100,
        )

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