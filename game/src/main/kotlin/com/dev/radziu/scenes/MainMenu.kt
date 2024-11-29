package main.kotlin.com.dev.radziu.scenes

import com.dev.radziu.game
import com.dev.radziu.graphics.gameCanvas
import com.dev.radziu.managers.KEY
import com.dev.radziu.managers.inputManager
import com.dev.radziu.managers.sceneManager
import com.dev.radziu.types.GameScene
import main.kotlin.com.dev.radziu.services.timeManager
import main.kotlin.com.dev.radziu.ui.MainMenuButton
import java.awt.Color
import java.awt.Cursor

const val MAIN_MENU_SCENE = "main_menu_scene"

@Suppress("unused")
class MainMenu : GameScene(MAIN_MENU_SCENE) {
    private var musicLoop =  soundManger.createSound("loop", "/scenes/sounds/ambient.wav")

    override fun onInit() {
        backgroundColor = Color.BLACK
        backgroundImage = "/scenes/backgrounds/mainMenu.png"

        mainCamera.enable()
        enable()

        val space = 20
        val height = 100
        val width = 600
        var yOffset = mainCamera.getBottomPosition() - 40
        var xOffset = mainCamera.getLeftPosition() + 40

        val exit =  createObject("exit", MainMenuButton::class)
        exit.setData("Exit", height, width) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
                gameCanvas.setNewCursor(Cursor.getDefaultCursor())
                game.exit()
            }
        }
        exit.setAtTopRightCorner(xOffset, yOffset)
        yOffset -= height + space

        val settings =  createObject("settings", MainMenuButton::class)
        settings.setData("Settings", height, width) {}
        settings.setAtTopRightCorner(xOffset, yOffset)
        yOffset -= height + space

        val load =  createObject("load", MainMenuButton::class)
        load.setData("Load", height, width) {}
        load.setAtTopRightCorner(xOffset, yOffset)
        yOffset -= height + space

        val play =  createObject("play", MainMenuButton::class)
        play.setData("Start", height, width) {
            if (inputManager.onMousePress(KEY._MOUSE_BUTTON_1)) {
                val sceneCheck = sceneManager.getSceneByName(CITY_SCENE) ?: return@setData
                sceneManager.reloadScene(sceneCheck.id)

                val secondScene = sceneManager.getSceneByName(CITY_SCENE) ?: return@setData
                secondScene.enable()
                secondScene.mainCamera.enable()

                timeManager.hour = 6
                timeManager.year = 2024
                timeManager.month = 7

                mainCamera.disable()
                disable()
                gameCanvas.setNewCursor(Cursor.getDefaultCursor())
            }
        }
        play.setAtTopRightCorner(xOffset, yOffset)
    }

    override fun onEnable() {
        musicLoop.fadeIn(4000, 0.1f, 0.7f) { volume -> musicLoop.loop(volume) }
    }

    override fun onDisable() {
        musicLoop.fadeOut(1000)
    }
}