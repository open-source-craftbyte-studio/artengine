package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.ui.Start
import main.kotlin.com.dev.radziu.ui.Exit
import java.awt.Color

const val MAIN_MENU_SCENE = "main_menu_scene"

@Suppress("unused")
class MainMenu : GameScene(MAIN_MENU_SCENE) {
    private var musicLoop =  soundManger.createSound("loop", "/scenes/sounds/ambient.wav")

    override fun onInit() {
        backgroundColor = Color.BLACK

        mainCamera.enable()
        enable()

        val center = mainCamera.getCenterPoint()

        val start = createObject("start", Start::class)
        start.setAtCenterOfPoint(
            center.first,
            center.second - 35,
        )

        val exit = createObject("exit", Exit::class)
        exit.setAtCenterOfPoint(
            center.first,
            center.second + 35,
        )
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
    }
}